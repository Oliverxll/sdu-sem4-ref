package dk.sdu.se4.wateringcan;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.services.IAction;
import dk.sdu.se4.common.services.IGamePluginService;
import dk.sdu.se4.common.tool.services.IToolPluginService;
import javafx.scene.Node;

public class WateringCanPlugin implements IToolPluginService, IGamePluginService, IAction {

    private WateringCanEntity wateringCanEntity;

    @Override
    public Node getUIRepresentation(GameData gameData) {
        return new WateringCanUI(gameData, this);
    }

    @Override
    public void start(GameData gameData, World world) {
        wateringCanEntity = new WateringCanEntity();
        world.addEntity(wateringCanEntity);
    }

    @Override
    public void stop(GameData gameData, World world) {
        if (wateringCanEntity != null) {
            world.removeEntity(wateringCanEntity);
        }
    }

    @Override
    public String getName() {
        return "Watering Can";
    }
}
