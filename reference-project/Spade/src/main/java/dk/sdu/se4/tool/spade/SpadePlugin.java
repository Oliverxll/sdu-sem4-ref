package dk.sdu.se4.tool.spade;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.services.IAction;
import dk.sdu.se4.common.services.IGamePluginService;
import dk.sdu.se4.common.tool.services.IToolPluginService;
import javafx.scene.Node;

public class SpadePlugin implements IToolPluginService, IGamePluginService, IAction {

    private SpadeEntity spadeEntity;

    @Override
    public Node getUIRepresentation(GameData gameData) {
        return new SpadeUI(gameData, this);
    }

    @Override
    public void start(GameData gameData, World world) {
        spadeEntity = new SpadeEntity();
        world.addEntity(spadeEntity);
    }

    @Override
    public void stop(GameData gameData, World world) {
        if (spadeEntity != null) {
            world.removeEntity(spadeEntity);
        }
    }

    @Override
    public String getName() {
        return "Spade";
    }
}
