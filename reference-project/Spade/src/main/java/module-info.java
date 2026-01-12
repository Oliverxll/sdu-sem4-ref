import dk.sdu.se4.common.tool.services.IToolPluginService;
import dk.sdu.se4.tool.spade.SpadePlugin;

module Spade {
    requires javafx.graphics;
    requires Common;
    requires CommonTool;

    provides IToolPluginService with SpadePlugin;
}
