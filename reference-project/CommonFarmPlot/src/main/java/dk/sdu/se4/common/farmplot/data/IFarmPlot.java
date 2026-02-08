package dk.sdu.se4.common.farmplot.data;

import dk.sdu.se4.common.crop.data.CropEntity;
import dk.sdu.se4.common.weed.data.WeedEntity;

/**
 * Interface for farm plot entities that can grow crops.
 */
public interface IFarmPlot {

    /**
     * Gets the current state of the plot.
     * @return The plot state
     */
    PlotState getState();

    /**
     * Sets the state of the plot.
     * @param state The new plot state
     */
    void setState(PlotState state);

    /**
     * Gets the crop currently planted on this plot.
     * @return The crop entity, or null if no crop is planted
     */
    CropEntity getCrop();

    /**
     * Sets the crop on this plot.
     * @param crop The crop entity to plant, or null to clear
     */
    void setCrop(CropEntity crop);

    /**
     * Gets the weed entity on this plot.
     * @return The weed entity, or null if no weed is present
     */
    WeedEntity getWeed();

    /**
     * Sets the weed entity on this plot.
     * @param weed The weed entity, or null to clear
     */
    void setWeed(WeedEntity weed);

    /**
     * Gets the grid row of this plot.
     * @return The row index
     */
    int getRow();

    /**
     * Gets the grid column of this plot.
     * @return The column index
     */
    int getCol();
}
