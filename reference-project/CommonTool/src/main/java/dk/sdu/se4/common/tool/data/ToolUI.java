package dk.sdu.se4.common.tool.data;

import java.net.URL;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class ToolUI extends Region {
    private ImageView icon;
    private Circle background;

    public ToolUI() {
        // Create circular background
        background = new Circle();
        background.setFill(Color.LIGHTGRAY);
        getChildren().add(background);

        // Create icon ImageView
        icon = new ImageView();
        icon.setPreserveRatio(true);
        icon.setSmooth(true);
        icon.setMouseTransparent(true);
        getChildren().add(icon);

        // Keep it square by binding width to height
        heightProperty().addListener((obs, oldVal, newVal) -> {
            double h = newVal.doubleValue();
            if (h > 0) {
                setPrefWidth(h);
                setMinWidth(h);
                setMaxWidth(h);
            }
        });
    }

    @Override
    protected void layoutChildren() {
        double w = getWidth();
        double h = getHeight();
        double radius = Math.min(w, h) / 2;

        // Position and size the background circle
        background.setCenterX(w / 2);
        background.setCenterY(h / 2);
        background.setRadius(radius);

        // Size and center the icon
        double iconSize = radius * 1.6; // 80% of diameter
        icon.setFitWidth(iconSize);
        icon.setFitHeight(iconSize);

        // Get actual rendered bounds and center
        double iconW = icon.getBoundsInLocal().getWidth();
        double iconH = icon.getBoundsInLocal().getHeight();
        icon.setLayoutX((w - iconW) / 2);
        icon.setLayoutY((h - iconH) / 2);
    }

    @Override
    protected double computeMinWidth(double height) {
        return 0;
    }

    @Override
    protected double computeMinHeight(double width) {
        return 0;
    }

    @Override
    protected double computePrefWidth(double height) {
        return height > 0 ? height : 50;
    }

    @Override
    protected double computePrefHeight(double width) {
        return width > 0 ? width : 50;
    }

    @Override
    protected double computeMaxWidth(double height) {
        return Double.MAX_VALUE;
    }

    @Override
    protected double computeMaxHeight(double width) {
        return Double.MAX_VALUE;
    }

    public void setIcon(Image image) {
        icon.setImage(image);
    }

    public void setBackgroundColor(Color color) {
        background.setFill(color);
    }

    protected Image getImage(String path, Class<?> clazz){
        URL imageUrl = clazz.getResource(path);
        if (imageUrl != null) {
            Image image = new Image(imageUrl.toString());
            image.progressProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue.doubleValue() == 1.0) {
                    System.out.println("Image loaded: " + image.getUrl());
                }
            });
            return image;
        }
        return null;
    }
}
