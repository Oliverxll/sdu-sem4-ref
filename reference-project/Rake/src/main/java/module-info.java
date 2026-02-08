import dk.sdu.se4.common.services.IEntityProcessingService;
import dk.sdu.se4.common.services.IGamePluginService;
import dk.sdu.se4.common.tool.services.IToolPluginService;
import dk.sdu.se4.rake.RakeControlSystem;
import dk.sdu.se4.rake.RakePlugin;

module Rake {
    requires javafx.graphics;
    requires Common;
    requires CommonTool;

    provides IToolPluginService with RakePlugin;
    provides IGamePluginService with RakePlugin;
    provides IEntityProcessingService with RakeControlSystem;
}
