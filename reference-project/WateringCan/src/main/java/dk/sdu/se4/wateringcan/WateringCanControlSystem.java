package dk.sdu.se4.wateringcan;

import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.services.IEntityProcessingService;

/**
 * Processes WateringCan entities each frame.
 * When WateringCan is the active action, the entity follows the mouse cursor.
 */
public class WateringCanControlSystem implements IEntityProcessingService {

    @Override
    public void process(GameData gameData, World world) {
        for (Entity entity : world.getEntities(WateringCanEntity.class)) {
            WateringCanEntity wateringCan = (WateringCanEntity) entity;
            
            // Only follow mouse when WateringCan is the active action
            if (gameData.getActiveAction() instanceof WateringCanPlugin) {
                wateringCan.setX(gameData.getInput().getMouseX());
                wateringCan.setY(gameData.getInput().getMouseY());
            } else {
                // Move off-screen when not active
                wateringCan.setX(-100);
                wateringCan.setY(-100);
            }
        }
    }
}
