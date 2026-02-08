package dk.sdu.se4.common.crop.services;

import dk.sdu.se4.common.crop.data.CropEntity;
import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.services.IAction;
import javafx.scene.Node;

/**
 * Service interface for crop plugins that appear in the shop.
 * Crops can be selected like tools using IAction and planted on farm plots.
 */
public interface ICropPluginService extends IAction {
    
    /**
     * Gets the UI representation for the shop panel.
     * @param gameData The game data
     * @return A JavaFX Node to display in the shop
     */
    Node getShopUIRepresentation(GameData gameData);
    
    /**
     * Gets the cost to purchase this crop.
     * @return Cost in currency units
     */
    int getCost();
    
    /**
     * Creates a new instance of this crop entity for planting.
     * @return A new CropEntity instance
     */
    CropEntity createCrop();
}
