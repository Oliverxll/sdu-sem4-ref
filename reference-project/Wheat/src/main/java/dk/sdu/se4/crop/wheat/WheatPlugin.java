package dk.sdu.se4.crop.wheat;

import dk.sdu.se4.common.crop.data.CropEntity;
import dk.sdu.se4.common.crop.services.ICropPluginService;
import dk.sdu.se4.common.data.GameData;
import javafx.scene.Node;

/**
 * Wheat crop plugin - provides shop UI for purchasing and planting wheat.
 */
public class WheatPlugin implements ICropPluginService {

    private static final int COST = 5;

    @Override
    public Node getShopUIRepresentation(GameData gameData) {
        return new WheatUI(gameData, this);
    }

    @Override
    public int getCost() {
        return COST;
    }

    @Override
    public String getName() {
        return "Wheat";
    }

    @Override
    public CropEntity createCrop() {
        return new WheatEntity();
    }
}
