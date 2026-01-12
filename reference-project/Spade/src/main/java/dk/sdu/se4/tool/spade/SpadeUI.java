package dk.sdu.se4.tool.spade;

import dk.sdu.se4.common.tool.data.ToolUI;
import javafx.scene.image.Image;

public class SpadeUI extends ToolUI {
    
    public SpadeUI() {
        super();

        setIcon(getImage("/icon.png", SpadeUI.class));
    }
}