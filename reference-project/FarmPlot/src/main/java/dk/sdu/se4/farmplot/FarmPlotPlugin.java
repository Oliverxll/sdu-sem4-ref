package dk.sdu.se4.farmplot;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;
import dk.sdu.se4.common.services.IGamePluginService;
import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

/**
 * Plugin that creates farm plot entities based on map markers.
 */
public class FarmPlotPlugin implements IGamePluginService {

    // Grid dimensions (4 columns based on map.fxml layout)
    public static final int GRID_COLUMNS = 10;

    @Override
    public void start(GameData gameData, World world) {
        // Get map node from GameData (set by Core after map loading)
        Node mapNode = gameData.getMapNode();
        if (mapNode instanceof Pane pane) {
            createPlotsFromMap(pane, world);
        } else {
            System.err.println("FarmPlotPlugin: Map node not found or not a Pane");
        }
    }

    private void createPlotsFromMap(Pane mapPane, World world) {
        // Force layout computation before calculating coordinates (DO NOT REMOVE)
        mapPane.applyCss();
        mapPane.layout();
        
        int slotId = 0;
        // Recursively find all plot rectangles (they may be nested in HBox/VBox containers)
        for (Rectangle rect : findPlotRectangles(mapPane)) {
            int row = slotId / GRID_COLUMNS;
            int col = slotId % GRID_COLUMNS;
            
            var bounds = rect.localToScene(rect.getBoundsInLocal());
            
            FarmPlotEntity plot = new FarmPlotEntity(slotId, row, col);
            plot.setX(bounds.getCenterX());
            plot.setY(bounds.getCenterY());
            world.addEntity(plot);
            System.out.println("Created FarmPlot at slot " + slotId + 
                " (row=" + row + ", col=" + col + ") at (" + plot.getX() + ", " + plot.getY() + ")");
            slotId++;
        }
    }

    /**
     * Recursively finds all Rectangle nodes with IDs starting with "plot".
     */
    private java.util.List<Rectangle> findPlotRectangles(javafx.scene.Parent parent) {
        java.util.List<Rectangle> plots = new java.util.ArrayList<>();
        for (Node child : parent.getChildrenUnmodifiable()) {
            String id = child.getId();
            if (id != null && id.startsWith("plot") && child instanceof Rectangle rect) {
                plots.add(rect);
            }
            // Recursively search children if this is a Parent node
            if (child instanceof javafx.scene.Parent childParent) {
                plots.addAll(findPlotRectangles(childParent));
            }
        }
        return plots;
    }

    @Override
    public void stop(GameData gameData, World world) {
        // Remove all farm plots
        for (var entity : world.getEntities(FarmPlotEntity.class)) {
            world.removeEntity(entity);
        }
    }
}
