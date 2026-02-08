package dk.sdu.se4.common.data;

import java.net.URL;
import java.util.UUID;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Entity {

    private final UUID ID = UUID.randomUUID();
    
    private double x;
    private double y;
    private double rotation;
    private float radius = 10f;
    private int zOrder = 0;
    private double renderAnchorY = 0.5;
    private ImageView imageView;
            

    public String getID() {
        return ID.toString();
    }
       

    public void setX(double x) {
        this.x = x;
    }

    public double getX() {
        return x;
    }

    
    public void setY(double y) {
        this.y = y;
    }

    public double getY() {
        return y;
    }

    public void setRotation(double rotation) {
        this.rotation = rotation;
    }

    public double getRotation() {
        return rotation;
    }

    public void setRadius(float radius) {
        this.radius = radius;
    }

    public float getRadius() {
        return radius;
    }

    public int getZOrder() {
        return zOrder;
    }

    public void setZOrder(int zOrder) {
        this.zOrder = zOrder;
    }

    public double getRenderAnchorY() {
        return renderAnchorY;
    }

    public void setRenderAnchorY(double renderAnchorY) {
        this.renderAnchorY = renderAnchorY;
    }

    public ImageView getImageView() {
        return imageView;
    }

    /**
     * Loads an image from the classpath of the specified class.
     * Subclasses call this with their own class for resource lookup.
     */
    protected Image getImage(String path, Class<?> clazz) {
        URL imageUrl = clazz.getResource(path);
        if (imageUrl != null) {
            return new Image(imageUrl.toString());
        }
        System.err.println("Could not load image: " + path + " for " + clazz.getSimpleName());
        return null;
    }

    /**
     * Sets the icon for this entity.
     * Reuses the existing ImageView if one exists, to preserve scene graph references.
     * Uses radius * 4 for width and height.
     */
    protected void setIcon(Image image) {
        if (image != null) {
            if (this.imageView == null) {
                this.imageView = new ImageView(image);
                this.imageView.setPreserveRatio(true);
                this.imageView.setMouseTransparent(true);
                this.imageView.setFitWidth(radius * 2);
                this.imageView.setFitHeight(radius * 2);
            } else {
                this.imageView.setImage(image);
                this.imageView.setFitWidth(radius * 2);
                this.imageView.setFitHeight(radius * 2);
            }
        }
    }
}