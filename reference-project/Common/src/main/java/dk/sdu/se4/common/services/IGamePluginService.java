package dk.sdu.se4.common.services;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;

public interface IGamePluginService {

    /**
     * 
     */
    default void start(GameData gd, World w) {
       // Default implementation does nothing
    }

    /**
     * 
     */
    default void stop(GameData gd, World w) {
        // Default implementation does nothing
    }
}