package dk.sdu.se4.weed;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.farmplot.data.IFarmPlot;
import dk.sdu.se4.common.farmplot.data.PlotState;
import dk.sdu.se4.common.services.IEntityProcessingService;
import dk.sdu.se4.common.weed.data.WeedEntity;

/**
 * System that manages weed spreading and crop damage.
 * Discovers plots via instanceof IFarmPlot (no dependency on FarmPlot concretization).
 * Weeds spread to adjacent plots over time and kill crops after prolonged exposure.
 */
public class WeedControlSystem implements IEntityProcessingService {

    private static final float SPREAD_INTERVAL = 3.0f;
    private static final float SPREAD_CHANCE = 0.3f;
    private static final float WEED_KILL_TIME = 8.0f;
    private static final int INITIAL_WEED_COUNT = 2;

    private static final Random random = new Random();
    private static float spreadTimer = 0f;
    private static boolean seeded = false;

    @Override
    public void process(GameData gameData, World world) {
        float deltaTime = (float) gameData.getTime().getDeltaTime();
        spreadTimer += deltaTime;

        // Discover all plots through the IFarmPlot interface
        List<IFarmPlot> plots = new ArrayList<>();
        for (Entity entity : world.getEntities()) {
            if (entity instanceof IFarmPlot plot) {
                plots.add(plot);
            }
        }

        // Deferred seeding: seed weeds on first process call when plots are available
        if (!seeded && !plots.isEmpty()) {
            seeded = true;
            seedInitialWeeds(plots, world);
        }

        // Spread weeds periodically
        if (spreadTimer >= SPREAD_INTERVAL) {
            spreadTimer = 0f;
            spreadWeeds(plots, world);

            // Respawn: if all weeds have been removed, spawn a new one on a random plot
            if (seeded && hasNoWeeds(plots)) {
                spawnRandomWeed(plots, world);
            }
        }

        // Update weed exposure and crop damage
        for (IFarmPlot plot : plots) {
            WeedEntity weed = plot.getWeed();
            if (weed != null && plot.getCrop() != null) {
                // Accumulate exposure time
                weed.addExposureTime(deltaTime);

                // Calculate damage progress (0 to 1+)
                float damageProgress = weed.getExposureTime() / WEED_KILL_TIME;
                plot.getCrop().setWeedDamage(damageProgress);

                // Kill crop when threshold exceeded
                if (weed.getExposureTime() >= WEED_KILL_TIME) {
                    System.out.println("Crop killed by weeds!");
                    world.removeEntity(plot.getCrop());
                    plot.setCrop(null);
                    plot.setState(PlotState.TILLED);
                    weed.resetExposureTime();
                }
            } else if (plot.getWeed() == null && plot.getCrop() != null && plot.getCrop().getWeedDamage() > 0) {
                // Weed removed but crop had damage — reset
                plot.getCrop().setWeedDamage(0);
            }
        }
    }

    /**
     * Seeds initial weeds on random plots at game start.
     */
    private void seedInitialWeeds(List<IFarmPlot> plots, World world) {
        int count = Math.min(INITIAL_WEED_COUNT, plots.size());
        List<IFarmPlot> available = new ArrayList<>(plots);

        for (int i = 0; i < count; i++) {
            int index = random.nextInt(available.size());
            IFarmPlot plot = available.remove(index);

            if (plot.getWeed() == null && plot instanceof Entity plotEntity) {
                WeedEntity weed = new BasicWeedEntity();
                weed.setX(plotEntity.getX());
                weed.setY(plotEntity.getY());
                plot.setWeed(weed);
                world.addEntity(weed);
                System.out.println("Seeded initial weed at row=" + plot.getRow() + ", col=" + plot.getCol());
            }
        }
    }

    /**
     * Attempts to spread weeds from weedy plots to adjacent non-weedy plots.
     */
    private void spreadWeeds(List<IFarmPlot> plots, World world) {
        List<IFarmPlot> toInfect = new ArrayList<>();

        for (IFarmPlot plot : plots) {
            if (plot.getWeed() != null) {
                for (IFarmPlot neighbor : getAdjacentPlots(plot, plots)) {
                    if (neighbor.getWeed() == null && random.nextFloat() < SPREAD_CHANCE) {
                        toInfect.add(neighbor);
                    }
                }
            }
        }

        // Apply infections
        for (IFarmPlot plot : toInfect) {
            if (plot.getWeed() == null && plot instanceof Entity plotEntity) {
                WeedEntity weed = new BasicWeedEntity();
                weed.setX(plotEntity.getX());
                weed.setY(plotEntity.getY());
                plot.setWeed(weed);
                world.addEntity(weed);
                System.out.println("Weeds spread to row=" + plot.getRow() + ", col=" + plot.getCol());
            }
        }
    }

    /**
     * Returns plots adjacent to the given plot (up, down, left, right)
     * using grid coordinates from the IFarmPlot interface.
     */
    private List<IFarmPlot> getAdjacentPlots(IFarmPlot plot, List<IFarmPlot> allPlots) {
        List<IFarmPlot> neighbors = new ArrayList<>();
        int row = plot.getRow();
        int col = plot.getCol();

        for (IFarmPlot other : allPlots) {
            if (other == plot) continue;

            int otherRow = other.getRow();
            int otherCol = other.getCol();

            // Check if adjacent (Manhattan distance of 1)
            boolean isAdjacent =
                (otherRow == row && Math.abs(otherCol - col) == 1) ||
                (otherCol == col && Math.abs(otherRow - row) == 1);

            if (isAdjacent) {
                neighbors.add(other);
            }
        }

        return neighbors;
    }

    /**
     * Checks if no plots currently have weeds.
     */
    private boolean hasNoWeeds(List<IFarmPlot> plots) {
        for (IFarmPlot plot : plots) {
            if (plot.getWeed() != null) {
                return false;
            }
        }
        return true;
    }

    /**
     * Spawns a single weed on a random weed-free plot.
     */
    private void spawnRandomWeed(List<IFarmPlot> plots, World world) {
        List<IFarmPlot> weedFree = new ArrayList<>();
        for (IFarmPlot plot : plots) {
            if (plot.getWeed() == null) {
                weedFree.add(plot);
            }
        }
        if (!weedFree.isEmpty()) {
            IFarmPlot plot = weedFree.get(random.nextInt(weedFree.size()));
            if (plot instanceof Entity plotEntity) {
                WeedEntity weed = new BasicWeedEntity();
                weed.setX(plotEntity.getX());
                weed.setY(plotEntity.getY());
                plot.setWeed(weed);
                world.addEntity(weed);
                System.out.println("Respawned weed at row=" + plot.getRow() + ", col=" + plot.getCol());
            }
        }
    }
}
