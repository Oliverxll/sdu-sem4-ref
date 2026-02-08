package dk.sdu.se4.crop.wheat;

import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.services.IEntityProcessingService;

/**
 * Control system for wheat growth.
 * Updates growth timer for all watered wheat crops.
 */
public class WheatControlSystem implements IEntityProcessingService {

    @Override
    public void process(GameData gameData, World world) {
        float deltaTime = (float) gameData.getTime().getDeltaTime();

        for (Entity entity : world.getEntities(WheatEntity.class)) {
            WheatEntity wheat = (WheatEntity) entity;
            wheat.grow(deltaTime);
        }
    }
}
