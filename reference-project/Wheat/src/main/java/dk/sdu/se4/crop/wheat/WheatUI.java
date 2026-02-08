package dk.sdu.se4.crop.wheat;

import dk.sdu.se4.common.crop.data.CropUI;
import dk.sdu.se4.common.crop.services.ICropPluginService;
import dk.sdu.se4.common.data.GameData;

/**
 * UI representation for the wheat crop in the shop.
 */
public class WheatUI extends CropUI {

    public WheatUI(GameData gameData, ICropPluginService cropPlugin) {
        super(gameData, cropPlugin);
        setIcon(getImage("/icon.png", WheatUI.class));
    }
}
