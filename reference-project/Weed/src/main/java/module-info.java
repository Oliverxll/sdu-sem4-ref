module Weed {
    requires Common;
    requires CommonWeed;
    requires CommonFarmPlot;

    exports dk.sdu.se4.weed;

    provides dk.sdu.se4.common.services.IGamePluginService with dk.sdu.se4.weed.WeedPlugin;
    provides dk.sdu.se4.common.services.IEntityProcessingService with dk.sdu.se4.weed.WeedControlSystem;
}
