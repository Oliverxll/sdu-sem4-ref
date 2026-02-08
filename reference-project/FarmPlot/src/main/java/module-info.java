module FarmPlot {
    requires javafx.controls;
    requires Common;
    requires CommonFarmPlot;

    exports dk.sdu.se4.farmplot;

    provides dk.sdu.se4.common.services.IGamePluginService with dk.sdu.se4.farmplot.FarmPlotPlugin;
    provides dk.sdu.se4.common.services.IEntityProcessingService 
        with dk.sdu.se4.farmplot.FarmPlotControlSystem;
}
