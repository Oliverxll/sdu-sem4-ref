package dk.sdu.se4.wateringcan;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.services.IAction;
import dk.sdu.se4.common.tool.data.ToolUI;

public class WateringCanUI extends ToolUI {
    
    public WateringCanUI(GameData gameData, IAction action) {
        super(gameData, action);
        setIcon(getImage("/icon.png", WateringCanUI.class));
    }
}
