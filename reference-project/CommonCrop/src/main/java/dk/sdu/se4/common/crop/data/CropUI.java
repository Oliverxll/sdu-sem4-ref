package dk.sdu.se4.common.crop.data;

import java.net.URL;

import dk.sdu.se4.common.crop.services.ICropPluginService;
import dk.sdu.se4.common.data.GameData;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Base UI class for crop items in the shop.
 * Similar to ToolUI but with cost display and purchase mechanics.
 */
public class CropUI extends VBox {
    private ImageView icon;
    private Circle background;
    private Label costLabel;
    private ICropPluginService cropPlugin;
    private GameData gameData;
    private int cost;

    // Container for the icon and background
    private javafx.scene.layout.StackPane iconContainer;

    /**
     * Creates a CropUI with hover and selection effects.
     * @param gameData The game data for registering listeners and money
     * @param cropPlugin The crop plugin this UI represents
     */
    public CropUI(GameData gameData, ICropPluginService cropPlugin) {
        this.cropPlugin = cropPlugin;
        this.gameData = gameData;
        this.cost = cropPlugin.getCost();

        setAlignment(Pos.CENTER);
        setSpacing(5);

        // Create icon container (StackPane to layer background and icon)
        iconContainer = new javafx.scene.layout.StackPane();
        iconContainer.setPrefSize(50, 50);
        iconContainer.setMinSize(50, 50);
        iconContainer.setMaxSize(50, 50);

        // Create circular background
        background = new Circle(25);
        background.setFill(Color.LIGHTGRAY);

        // Create icon ImageView
        icon = new ImageView();
        icon.setPreserveRatio(true);
        icon.setSmooth(true);
        icon.setFitWidth(40);
        icon.setFitHeight(40);
        icon.setMouseTransparent(true);

        iconContainer.getChildren().addAll(background, icon);

        // Cost label
        costLabel = new Label("$" + cost);
        costLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        costLabel.setTextFill(Color.DARKGREEN);

        getChildren().addAll(iconContainer, costLabel);

        // Hover effect: scale up 5%
        setOnMouseEntered(event -> {
            setScaleX(1.05);
            setScaleY(1.05);
        });
        setOnMouseExited(event -> {
            setScaleX(1.0);
            setScaleY(1.0);
        });

        // Click to select this crop for planting
        setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY) {
                gameData.setActiveAction(cropPlugin);
                System.out.println("Selected: " + cropPlugin.getName() + " ($" + cost + " per plant)");
            }
        });

        // Listen for active action changes to update selection appearance
        gameData.addActiveActionListener(newAction -> {
            if (newAction == cropPlugin) {
                // This crop is selected - 50% transparency
                setOpacity(0.5);
            } else {
                // Not selected - full opacity
                setOpacity(1.0);
            }
        });
    }

    public void setIcon(Image image) {
        icon.setImage(image);
    }

    public void setBackgroundColor(Color color) {
        background.setFill(color);
    }

    protected ICropPluginService getCropPlugin() {
        return cropPlugin;
    }

    protected Image getImage(String path, Class<?> clazz) {
        URL imageUrl = clazz.getResource(path);
        if (imageUrl != null) {
            return new Image(imageUrl.toString());
        }
        return null;
    }
}
