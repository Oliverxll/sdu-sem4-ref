package dk.sdu.se4.farmplot;

import dk.sdu.se4.common.crop.data.CropEntity;
import dk.sdu.se4.common.crop.services.ICropPluginService;
import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.farmplot.data.PlotState;
import dk.sdu.se4.common.services.IAction;
import dk.sdu.se4.common.services.IEntityProcessingService;

/**
 * Control system for farm plot interactions.
 * Handles tool/crop interactions and per-frame watering sync.
 */
public class FarmPlotControlSystem implements IEntityProcessingService {

    @Override
    public void process(GameData gameData, World world) {
        double mouseX = gameData.getInput().getMouseX();
        double mouseY = gameData.getInput().getMouseY();
        IAction activeAction = gameData.getActiveAction();

        // Per-frame watering sync: push plot state to crop
        for (Entity entity : world.getEntities(FarmPlotEntity.class)) {
            FarmPlotEntity plot = (FarmPlotEntity) entity;
            if (plot.getCrop() != null) {
                plot.getCrop().setWatered(plot.getState() == PlotState.WATERED);
            }
        }

        // Find plot under mouse
        FarmPlotEntity hoveredPlot = findPlotAtPosition(mouseX, mouseY, world);

        // Handle click interactions
        if (gameData.getInput().isLeftClickDown() && activeAction != null && hoveredPlot != null) {
            handleInteraction(activeAction, hoveredPlot, gameData, world);
        }
    }

    private FarmPlotEntity findPlotAtPosition(double x, double y, World world) {
        FarmPlotEntity closest = null;
        double closestDistance = Double.MAX_VALUE;

        for (Entity entity : world.getEntities(FarmPlotEntity.class)) {
            FarmPlotEntity plot = (FarmPlotEntity) entity;
            double dx = x - plot.getX();
            double dy = y - plot.getY();
            double distance = Math.sqrt(dx * dx + dy * dy);

            if (distance < plot.getRadius() && distance < closestDistance) {
                closest = plot;
                closestDistance = distance;
            }
        }
        return closest;
    }

    private void handleInteraction(IAction action, FarmPlotEntity plot, GameData gameData, World world) {
        String actionName = action.getName();
        PlotState currentState = plot.getState();

        switch (actionName) {
            case "Rake":
                // Rake only removes weeds — no state change, no other side effects
                if (plot.getWeed() != null) {
                    world.removeEntity(plot.getWeed());
                    plot.setWeed(null);
                    System.out.println("Removed weed from plot " + plot.getSlotId());
                }
                break;

            case "Watering Can":
                if (currentState == PlotState.TILLED && plot.getCrop() != null) {
                    plot.setState(PlotState.WATERED);
                    System.out.println("Plot " + plot.getSlotId() + " watered!");
                }
                break;

            case "Spade":
                if (plot.getCrop() != null && plot.getCrop().isFullyGrown()) {
                    // Harvest
                    int value = plot.getCrop().getHarvestValue();
                    gameData.addMoney(value);
                    System.out.println("Harvested crop for $" + value + "! Total: $" + gameData.getMoney());
                    
                    // Remove crop and reset plot to tilled
                    world.removeEntity(plot.getCrop());
                    plot.setCrop(null);
                    plot.setState(PlotState.TILLED);
                }
                break;

            default:
                // Check if action is a crop type (for planting)
                if (currentState == PlotState.TILLED && plot.getCrop() == null && action instanceof ICropPluginService cropPlugin) {
                    if (gameData.getMoney() < cropPlugin.getCost()) {
                        System.out.println("Not enough money to plant! Need $" + cropPlugin.getCost() + ", have $" + gameData.getMoney());
                        break;
                    }
                    gameData.addMoney(-cropPlugin.getCost());
                    CropEntity crop = cropPlugin.createCrop();
                    crop.setX(plot.getX());
                    crop.setY(plot.getY());
                    plot.setCrop(crop);
                    world.addEntity(crop);
                    System.out.println("Planted " + actionName + " in plot " + plot.getSlotId() + " for $" + cropPlugin.getCost());
                }
                break;
        }
    }
}
