package dk.sdu.se4.common.data;

import java.io.Serializable;
import java.util.UUID;

// import javafx.scene.paint.Color;

public class Entity implements Serializable {

    private final UUID ID = UUID.randomUUID();
    
    private double x;
    private double y;
    private double rotation;
            

    public String getID() {
        return ID.toString();
    }
       

    public void setX(double x) {
        this.x =x;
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
}