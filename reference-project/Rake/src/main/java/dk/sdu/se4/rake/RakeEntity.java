package dk.sdu.se4.rake;

import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.ICollidable;

/**
 * Entity representing the Rake tool in the game world.
 */
public class RakeEntity extends Entity implements ICollidable {
    
    public RakeEntity() {
        setRadius(25f);
        setIcon(getImage("/icon.png", RakeEntity.class));
    }
}
