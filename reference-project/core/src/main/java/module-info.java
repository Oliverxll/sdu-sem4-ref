module Core {
    requires Common;
    requires CommonTool;
    requires CommonCrop;
    requires CommonMap;
    requires javafx.graphics;
    requires javafx.controls;

    uses dk.sdu.se4.common.map.services.IMapSPI;
    uses dk.sdu.se4.common.services.IGamePluginService;
    uses dk.sdu.se4.common.services.IEntityProcessingService;
    uses dk.sdu.se4.common.services.IPostEntityProcessingService;
    uses dk.sdu.se4.common.tool.services.IToolPluginService;
    uses dk.sdu.se4.common.crop.services.ICropPluginService;

    opens dk.sdu.se4.core to javafx.graphics;
}