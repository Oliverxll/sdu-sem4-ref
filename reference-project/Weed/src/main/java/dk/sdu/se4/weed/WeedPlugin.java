package dk.sdu.se4.weed;

import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.farmplot.data.IFarmPlot;
import dk.sdu.se4.common.services.IGamePluginService;

/**
 * Plugin for the weed system.
 * Handles cleanup of all weed entities on stop.
 */
public class WeedPlugin implements IGamePluginService {

    @Override
    public void start(GameData gameData, World world) {
        // Weed seeding is handled by WeedControlSystem via deferred seeding
        // to avoid ServiceLoader load-order issues with FarmPlotPlugin
        System.out.println("WeedPlugin started (seeding deferred to first process cycle)");
    }

    @Override
    public void stop(GameData gameData, World world) {
        // Remove all weed entities and clear references on plots
        for (Entity entity : world.getEntities()) {
            if (entity instanceof IFarmPlot plot && plot.getWeed() != null) {
                world.removeEntity(plot.getWeed());
                plot.setWeed(null);
            }
        }
    }
}
