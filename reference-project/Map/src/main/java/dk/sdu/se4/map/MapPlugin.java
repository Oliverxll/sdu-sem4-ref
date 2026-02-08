package dk.sdu.se4.map;

import java.io.IOException;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.map.services.IMapSPI;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;

/**
 * Map plugin that loads the game map from FXML.
 * Provides plot marker positions for other modules to use.
 */
public class MapPlugin implements IMapSPI {

    private Node mapNode;

    @Override
    public void loadMap(GameData gameData, World world) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/map.fxml"));
            mapNode = loader.load();
        } catch (IOException e) {
            System.err.println("Failed to load map.fxml: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public Node getMapNode() {
        return mapNode;
    }
}
