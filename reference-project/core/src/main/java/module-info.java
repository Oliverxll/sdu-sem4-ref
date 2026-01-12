module Core {
    requires Common;
    requires CommonTool;
    requires javafx.graphics;
    requires javafx.controls;

    uses dk.sdu.se4.common.services.IGamePluginService;
    uses dk.sdu.se4.common.services.IEntityProcessingService;
    uses dk.sdu.se4.common.tool.services.IToolPluginService;

    opens dk.sdu.se4.core to javafx.graphics;
}