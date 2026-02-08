package dk.sdu.se4.tool.spade;

import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.services.IEntityProcessingService;

/**
 * Processes Spade entities each frame.
 * When Spade is the active action, the entity follows the mouse cursor.
 */
public class SpadeControlSystem implements IEntityProcessingService {

    @Override
    public void process(GameData gameData, World world) {
        for (Entity entity : world.getEntities(SpadeEntity.class)) {
            SpadeEntity spade = (SpadeEntity) entity;
            
            // Only follow mouse when Spade is the active action
            if (gameData.getActiveAction() instanceof SpadePlugin) {
                spade.setX(gameData.getInput().getMouseX());
                spade.setY(gameData.getInput().getMouseY());
            } else {
                // Move off-screen when not active
                spade.setX(-100);
                spade.setY(-100);
            }
        }
    }
}
