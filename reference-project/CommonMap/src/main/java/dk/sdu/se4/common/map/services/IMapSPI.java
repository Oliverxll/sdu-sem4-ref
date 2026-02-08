package dk.sdu.se4.common.map.services;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import javafx.scene.Node;

/**
 * Service Provider Interface for the game map.
 * Loaded before IGamePluginService to ensure the map exists
 * before other plugins start.
 */
public interface IMapSPI {

    /**
     * Loads the map and initializes any map-related state.
     * Called once during game startup before game plugins.
     * 
     * @param gameData The game data
     * @param world The game world
     */
    void loadMap(GameData gameData, World world);

    /**
     * Returns the map's root node for adding to the scene graph.
     * 
     * @return The map node (typically loaded from FXML)
     */
    Node getMapNode();
}
