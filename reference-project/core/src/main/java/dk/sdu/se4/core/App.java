package dk.sdu.se4.core;

import java.util.Collection;
import java.util.ServiceLoader;
import static java.util.stream.Collectors.toList;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.services.IEntityProcessingService;
import dk.sdu.se4.common.services.IGamePluginService;
import dk.sdu.se4.common.tool.services.IToolPluginService;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application {

    private final GameData gameData = new GameData();
    private final World world = new World();
    private final StackPane rootContainer = new StackPane();
    private final Pane gameLayer = new Pane();
    private final AnchorPane uiLayer = new AnchorPane();

    private HBox toolBar;

    public static void main(String[] args) {
        launch(App.class);
    }

    @Override
    public void start(Stage window) throws Exception {
        // Set up layered structure: game elements at bottom, UI on top
        rootContainer.getChildren().addAll(gameLayer, uiLayer);
        gameLayer.setPrefSize(gameData.getDisplayWidth(), gameData.getDisplayHeight());
        uiLayer.setPrefSize(gameData.getDisplayWidth(), gameData.getDisplayHeight());

        toolBar = new HBox(10);
        toolBar.setAlignment(Pos.CENTER);
        toolBar.setFillHeight(true);
        toolBar.setStyle("-fx-background-color: rgba(255, 0, 0, 0.1);"); // Background debug
        toolBar.setPrefHeight(gameData.getDisplayHeight() * 0.1);

        for (IToolPluginService toolPlugin : getToolPluginService()) {
            toolBar.getChildren().add(toolPlugin.getUIRepresentation());
        }

        AnchorPane.setBottomAnchor(toolBar, gameData.getDisplayHeight() * 0.05); // Only take up 5% of vertical space.
        AnchorPane.setLeftAnchor(toolBar, gameData.getDisplayWidth() / 2.0); // Center
        uiLayer.getChildren().add(toolBar);

        Scene scene = new Scene(rootContainer);

        for (IGamePluginService gamePlugin : getPluginServices()) {
            System.out.println("Starting Plugin: " + gamePlugin.getClass().getSimpleName());
            gamePlugin.start(gameData, world);
        }

        window.setTitle("SDU - Intelligent Software Systems Reference Game");
        window.setResizable(false);
        window.setScene(scene);
        window.show();
    }

    private void render() {
        new AnimationTimer() {
            @Override
            public void handle(long now) {
                update();
                draw();
                gameData.getKeys().update();
            }
        }.start();
    }

    public void update() {
        gameData.getTime().update();

        for (IEntityProcessingService entityProcessorService : getEntityProcessingServices()) {
            entityProcessorService.process(gameData, world);
        }

    }

    private void draw() {
        // UI layer is automatically on top due to StackPane layering
    }

    private Collection<? extends IGamePluginService> getPluginServices() {
        return ServiceLoader.load(IGamePluginService.class).stream().map(ServiceLoader.Provider::get).collect(toList());
    }

    private Collection<? extends IEntityProcessingService> getEntityProcessingServices() {
        return ServiceLoader.load(IEntityProcessingService.class).stream().map(ServiceLoader.Provider::get).collect(toList());
    }
    
    private Collection<? extends IToolPluginService> getToolPluginService() {
        return ServiceLoader.load(IToolPluginService.class).stream().map(ServiceLoader.Provider::get).collect(toList());
    }
}
