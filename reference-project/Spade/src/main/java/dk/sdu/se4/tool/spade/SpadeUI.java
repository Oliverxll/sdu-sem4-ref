package dk.sdu.se4.tool.spade;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.services.IAction;
import dk.sdu.se4.common.tool.data.ToolUI;

public class SpadeUI extends ToolUI {
    
    public SpadeUI(GameData gameData, IAction action) {
        super(gameData, action);
        setIcon(getImage("/icon.png", SpadeUI.class));
    }
}