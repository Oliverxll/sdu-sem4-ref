package dk.sdu.se4.tool.spade;

import dk.sdu.se4.common.tool.services.IToolPluginService;
import javafx.scene.Node;

/**
 * Hello world!
 */
public class SpadePlugin implements IToolPluginService {




    @Override
    public Node getUIRepresentation() {
        System.out.println("Hello from " + SpadePlugin.class.getSimpleName());
        return new SpadeUI();
    }
}
