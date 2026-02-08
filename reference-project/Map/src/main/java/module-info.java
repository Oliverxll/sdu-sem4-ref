module Map {
    requires javafx.fxml;
    requires javafx.controls;
    requires CommonMap;

    opens dk.sdu.se4.map to javafx.fxml;

    provides dk.sdu.se4.common.map.services.IMapSPI with dk.sdu.se4.map.MapPlugin;
}