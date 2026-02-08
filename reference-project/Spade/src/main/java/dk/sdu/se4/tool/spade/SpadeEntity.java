package dk.sdu.se4.tool.spade;

import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.ICollidable;

/**
 * Entity representing the Spade tool in the game world.
 */
public class SpadeEntity extends Entity implements ICollidable {
    
    public SpadeEntity() {
        setRadius(25f);
        setIcon(getImage("/icon.png", SpadeEntity.class));
    }
}
