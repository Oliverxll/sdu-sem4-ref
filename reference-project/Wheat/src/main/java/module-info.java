module Wheat {
    requires javafx.controls;
    requires Common;
    requires CommonCrop;

    provides dk.sdu.se4.common.crop.services.ICropPluginService with dk.sdu.se4.crop.wheat.WheatPlugin;
    provides dk.sdu.se4.common.services.IEntityProcessingService with dk.sdu.se4.crop.wheat.WheatControlSystem;
}
