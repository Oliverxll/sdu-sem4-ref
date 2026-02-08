package dk.sdu.se4.collision;

import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.ICollidable;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.services.IPostEntityProcessingService;

/**
 * Collision detection service that checks for collisions between entities
 * that implement the ICollidable marker interface.
 * 
 * Uses radius-based distance collision detection.
 */
public class CollisionDetector implements IPostEntityProcessingService {

    public CollisionDetector() {
    }

    @Override
    public void process(GameData gameData, World world) {
        // Get all entities and filter for collidables
        for (Entity entity1 : world.getEntities()) {
            // Only check entities that opt into collision
            if (!(entity1 instanceof ICollidable)) {
                continue;
            }
            
            for (Entity entity2 : world.getEntities()) {
                // Skip same entity
                if (entity1.getID().equals(entity2.getID())) {
                    continue;
                }
                
                // Only check entities that opt into collision
                if (!(entity2 instanceof ICollidable)) {
                    continue;
                }
                
                // Check for collision
                if (collides(entity1, entity2)) {
                    handleCollision(entity1, entity2, gameData, world);
                }
            }
        }
    }

    /**
     * Checks if two entities are colliding using radius-based distance detection.
     * 
     * @param entity1 First entity
     * @param entity2 Second entity
     * @return true if the entities are colliding
     */
    public boolean collides(Entity entity1, Entity entity2) {
        float dx = (float) entity1.getX() - (float) entity2.getX();
        float dy = (float) entity1.getY() - (float) entity2.getY();
        float distance = (float) Math.sqrt(dx * dx + dy * dy);
        return distance < (entity1.getRadius() + entity2.getRadius());
    }

    /**
     * Handles a collision between two entities.
     * Override this method in subclasses for specific collision behavior,
     * or use instanceof checks to filter by entity type.
     * 
     * @param entity1 First entity in collision
     * @param entity2 Second entity in collision
     * @param gameData Game state data
     * @param world The game world
     */
    protected void handleCollision(Entity entity1, Entity entity2, GameData gameData, World world) {
        // Default: just log the collision
        // Subclasses or future implementations can use instanceof checks here
        // Example:
        // if (entity1 instanceof ToolEntity && entity2 instanceof CropEntity) {
        //     // Handle tool-crop interaction
        // }
    }
}
