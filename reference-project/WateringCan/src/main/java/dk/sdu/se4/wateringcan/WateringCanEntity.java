package dk.sdu.se4.wateringcan;

import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.ICollidable;

/**
 * Entity representing the Watering Can tool in the game world.
 */
public class WateringCanEntity extends Entity implements ICollidable {
    
    public WateringCanEntity() {
        setRadius(25f);
        setIcon(getImage("/icon.png", WateringCanEntity.class));
    }
}
