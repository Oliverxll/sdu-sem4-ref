package dk.sdu.se4.rake;

import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.services.IEntityProcessingService;

/**
 * Processes Rake entities each frame.
 * When Rake is the active action, the entity follows the mouse cursor.
 */
public class RakeControlSystem implements IEntityProcessingService {

    @Override
    public void process(GameData gameData, World world) {
        for (Entity entity : world.getEntities(RakeEntity.class)) {
            RakeEntity rake = (RakeEntity) entity;
            
            // Only follow mouse when Rake is the active action
            if (gameData.getActiveAction() instanceof RakePlugin) {
                rake.setX(gameData.getInput().getMouseX());
                rake.setY(gameData.getInput().getMouseY());
            } else {
                // Move off-screen when not active
                rake.setX(-100);
                rake.setY(-100);
            }
        }
    }
}
