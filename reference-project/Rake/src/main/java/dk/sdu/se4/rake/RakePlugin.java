package dk.sdu.se4.rake;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.services.IAction;
import dk.sdu.se4.common.services.IGamePluginService;
import dk.sdu.se4.common.tool.services.IToolPluginService;
import javafx.scene.Node;

public class RakePlugin implements IToolPluginService, IGamePluginService, IAction {

    private RakeEntity rakeEntity;

    @Override
    public Node getUIRepresentation(GameData gameData) {
        return new RakeUI(gameData, this);
    }

    @Override
    public void start(GameData gameData, World world) {
        rakeEntity = new RakeEntity();
        world.addEntity(rakeEntity);
    }

    @Override
    public void stop(GameData gameData, World world) {
        if (rakeEntity != null) {
            world.removeEntity(rakeEntity);
        }
    }

    @Override
    public String getName() {
        return "Rake";
    }
}
