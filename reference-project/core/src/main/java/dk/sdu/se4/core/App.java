package dk.sdu.se4.core;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import static java.util.stream.Collectors.toList;

import dk.sdu.se4.common.crop.services.ICropPluginService;
import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.map.services.IMapSPI;
import dk.sdu.se4.common.services.IEntityProcessingService;
import dk.sdu.se4.common.services.IGamePluginService;
import dk.sdu.se4.common.services.IPostEntityProcessingService;
import dk.sdu.se4.common.tool.services.IToolPluginService;
import javafx.animation.AnimationTimer;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class App extends Application {

    private final GameData gameData = new GameData();
    private final World world = new World();
    
    private final StackPane rootContainer = new StackPane();
    private final Pane gameLayer = new Pane();
    private final AnchorPane uiLayer = new AnchorPane();

    // Track which entity ImageViews have been added to the scene graph
    private final Set<Entity> entitiesInScene = new HashSet<>();

    private HBox toolBar;
    private final List<IToolPluginService> toolPlugins = new ArrayList<>();
    
    // Shop UI components
    private VBox shopPanel;
    private FlowPane shopContent;
    private Label moneyLabel;
    private boolean shopOpen = false;
    private TranslateTransition shopSlideIn;
    private TranslateTransition shopSlideOut;

    public static void main(String[] args) {
        launch(App.class);
    }

    @Override
    public void start(Stage window) throws Exception {
        // Set up layered structure: game elements at bottom, UI on top
        rootContainer.getChildren().addAll(gameLayer, uiLayer);
        gameLayer.setPrefSize(gameData.getDisplayWidth(), gameData.getDisplayHeight());
        uiLayer.setPrefSize(gameData.getDisplayWidth(), gameData.getDisplayHeight());
        uiLayer.setMouseTransparent(false);
        uiLayer.setPickOnBounds(false); // Allow mouse events to pass through to gameLayer

        toolBar = new HBox(10);
        toolBar.setAlignment(Pos.CENTER_LEFT);
        toolBar.setFillHeight(true);
        // toolBar.setStyle("-fx-background-color: rgba(255, 0, 0, 0.0);"); // Background debug
        toolBar.setPrefHeight(gameData.getDisplayHeight() * 0.1);

        toolPlugins.addAll(getToolPluginService());
        for (IToolPluginService toolPlugin : toolPlugins) {
            toolBar.getChildren().add(toolPlugin.getUIRepresentation(gameData));
        }

        AnchorPane.setBottomAnchor(toolBar, gameData.getDisplayHeight() * 0.05); // Only take up 5% of vertical space.
        AnchorPane.setLeftAnchor(toolBar, gameData.getDisplayWidth() * 0.02);
        uiLayer.getChildren().add(toolBar);

        // Initialize money to $20
        gameData.setMoney(20);

        // Money HUD (top-left)
        moneyLabel = new Label("$" + gameData.getMoney());
        moneyLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        moneyLabel.setTextFill(Color.GOLD);
        moneyLabel.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5); -fx-padding: 10px; -fx-background-radius: 5px;");
        AnchorPane.setTopAnchor(moneyLabel, 10.0);
        AnchorPane.setLeftAnchor(moneyLabel, 10.0);
        uiLayer.getChildren().add(moneyLabel);

        // Shop panel
        createShopPanel();
        AnchorPane.setTopAnchor(shopPanel, 0.0);
        AnchorPane.setRightAnchor(shopPanel, 0.0);
        AnchorPane.setBottomAnchor(shopPanel, 0.0);
        uiLayer.getChildren().add(shopPanel);

        Scene scene = new Scene(rootContainer);

        // Wire mouse movement to GameInput
        scene.setOnMouseMoved(event -> {
            gameData.getInput().setMouseX(event.getX());
            gameData.getInput().setMouseY(event.getY());
        });

        // Also track mouse during drag
        scene.setOnMouseDragged(event -> {
            gameData.getInput().setMouseX(event.getX());
            gameData.getInput().setMouseY(event.getY());
        });

        // Right-click to cancel active action
        scene.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.SECONDARY) {
                gameData.getInput().setRightClickPressed(true);
            }
        });

        // Left-click press/release tracking
        scene.setOnMousePressed(event -> {
            if (event.getButton() == MouseButton.PRIMARY) {
                gameData.getInput().setLeftClickDown(true);
                gameData.getInput().setLeftClickPressed(true);
            }
        });

        scene.setOnMouseReleased(event -> {
            if (event.getButton() == MouseButton.PRIMARY) {
                gameData.getInput().setLeftClickDown(false);
            }
        });

        // Wire keyboard input to GameInput
        scene.setOnKeyPressed(event -> {
            gameData.getInput().setKeyPressed(event.getCode().ordinal());
        });

        // Load map before game plugins
        for (IMapSPI mapService : getMapServices()) {
            System.out.println("Loading Map: " + mapService.getClass().getSimpleName());
            mapService.loadMap(gameData, world);
            if (mapService.getMapNode() != null) {
                gameData.setMapNode(mapService.getMapNode());
                gameLayer.getChildren().add(0, mapService.getMapNode());
                mapService.getMapNode().setViewOrder(1000);
            }
        }

        for (IGamePluginService gamePlugin : getPluginServices()) {
            System.out.println("Starting Plugin: " + gamePlugin.getClass().getSimpleName());
            gamePlugin.start(gameData, world);
        }

        window.setTitle("SDU - Intelligent Software Systems Reference Game");
        window.setResizable(false);
        window.setScene(scene);
        window.show();
        render();
    }

    private void render() {
        new AnimationTimer() {
            @Override
            public void handle(long now) {
                update();
                draw();
                gameData.getInput().update();
                
                // Update money display
                moneyLabel.setText("$" + gameData.getMoney());
            }
        }.start();
    }

    public void update() {
        gameData.getTime().update();

        // Handle right-click cancellation
        if (gameData.getInput().isRightClickPressed()) {
            gameData.setActiveAction(null);
            System.out.println("Action cancelled via right-click");
        }

        // Handle keyboard tool selection (1-9 keys)
        int key = gameData.getInput().getKeyPressed();
        if (key == KeyCode.ESCAPE.ordinal()) {
            gameData.setActiveAction(null);
        } else if (key >= KeyCode.DIGIT1.ordinal() && key <= KeyCode.DIGIT9.ordinal()) {
            selectToolByIndex(key - KeyCode.DIGIT1.ordinal());
        } else if (key >= KeyCode.NUMPAD1.ordinal() && key <= KeyCode.NUMPAD9.ordinal()) {
            selectToolByIndex(key - KeyCode.NUMPAD1.ordinal());
        }

        for (IEntityProcessingService entityProcessorService : getEntityProcessingServices()) {
            entityProcessorService.process(gameData, world);
        }

        for (IPostEntityProcessingService postEntityProcessorService : getPostEntityProcessingServices()) {
            postEntityProcessorService.process(gameData, world);
        }
    }

    private void draw() {
        // Remove ImageViews for entities no longer in the world
        entitiesInScene.removeIf(entity -> {
            if (!world.getEntities().contains(entity)) {
                ImageView view = entity.getImageView();
                if (view != null) {
                    gameLayer.getChildren().remove(view);
                }
                return true;
            }
            return false;
        });

        // Update or add ImageViews for each entity
        for (Entity entity : world.getEntities()) {
            ImageView view = entity.getImageView();
            
            // Add to scene if not already added
            if (view != null && !entitiesInScene.contains(entity)) {
                gameLayer.getChildren().add(view);
                entitiesInScene.add(entity);
            }
            
            // Update position (anchored on entity x/y)
            if (view != null) {
                view.setTranslateX(entity.getX() - view.getFitWidth() / 2);
                view.setTranslateY(entity.getY() - view.getFitHeight() * entity.getRenderAnchorY());
                view.setRotate(entity.getRotation());
                view.setViewOrder(entity.getZOrder());
            }
        }
    }

    private Collection<? extends IGamePluginService> getPluginServices() {
        return ServiceLoader.load(IGamePluginService.class).stream().map(ServiceLoader.Provider::get).collect(toList());
    }

    private Collection<? extends IEntityProcessingService> getEntityProcessingServices() {
        return ServiceLoader.load(IEntityProcessingService.class).stream().map(ServiceLoader.Provider::get).collect(toList());
    }

    private Collection<? extends IPostEntityProcessingService> getPostEntityProcessingServices() {
        return ServiceLoader.load(IPostEntityProcessingService.class).stream().map(ServiceLoader.Provider::get).collect(toList());
    }
    
    private Collection<? extends IToolPluginService> getToolPluginService() {
        return ServiceLoader.load(IToolPluginService.class).stream().map(ServiceLoader.Provider::get).collect(toList());
    }

    private Collection<? extends IMapSPI> getMapServices() {
        return ServiceLoader.load(IMapSPI.class).stream().map(ServiceLoader.Provider::get).collect(toList());
    }

    private Collection<? extends ICropPluginService> getCropPluginServices() {
        return ServiceLoader.load(ICropPluginService.class).stream().map(ServiceLoader.Provider::get).collect(toList());
    }

    private void selectToolByIndex(int index) {
        if (index >= 0 && index < toolPlugins.size()) {
            IToolPluginService tool = toolPlugins.get(index);
            if (tool instanceof dk.sdu.se4.common.services.IAction action) {
                gameData.setActiveAction(action);
            }
        }
    }

    private void createShopPanel() {
        shopPanel = new VBox(10);
        shopPanel.setPrefWidth(200);
        shopPanel.setMinWidth(200);
        shopPanel.setMaxWidth(200);
        shopPanel.setStyle("-fx-background-color: rgba(139, 90, 43, 0.95); -fx-padding: 10px;");
        shopPanel.setAlignment(Pos.TOP_CENTER);

        // Header
        Label header = new Label("Seed Shop");
        header.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        header.setTextFill(Color.WHITE);

        // FlowPane inside ScrollPane for crops
        shopContent = new FlowPane();
        shopContent.setHgap(10);
        shopContent.setVgap(10);
        shopContent.setPadding(new Insets(10));
        shopContent.setPrefWrapLength(180); // Wrap width

        ScrollPane scrollPane = new ScrollPane(shopContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        // Load crop plugins into shop
        for (ICropPluginService cropPlugin : getCropPluginServices()) {
            shopContent.getChildren().add(cropPlugin.getShopUIRepresentation(gameData));
        }

        shopPanel.getChildren().addAll(header, scrollPane);
    }
}
