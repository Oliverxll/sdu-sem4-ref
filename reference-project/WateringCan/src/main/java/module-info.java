import dk.sdu.se4.common.services.IEntityProcessingService;
import dk.sdu.se4.common.services.IGamePluginService;
import dk.sdu.se4.common.tool.services.IToolPluginService;
import dk.sdu.se4.wateringcan.WateringCanControlSystem;
import dk.sdu.se4.wateringcan.WateringCanPlugin;

module WateringCan {
    requires javafx.graphics;
    requires Common;
    requires CommonTool;

    provides IToolPluginService with WateringCanPlugin;
    provides IGamePluginService with WateringCanPlugin;
    provides IEntityProcessingService with WateringCanControlSystem;
}
