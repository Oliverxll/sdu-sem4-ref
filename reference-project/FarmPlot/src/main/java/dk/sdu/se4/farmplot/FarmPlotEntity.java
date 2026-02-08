package dk.sdu.se4.farmplot;

import dk.sdu.se4.common.crop.data.CropEntity;
import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.ICollidable;
import dk.sdu.se4.common.farmplot.data.IFarmPlot;
import dk.sdu.se4.common.farmplot.data.PlotState;
import dk.sdu.se4.common.weed.data.WeedEntity;

/**
 * Entity representing a farm plot that can grow crops.
 */
public class FarmPlotEntity extends Entity implements ICollidable, IFarmPlot {

    private PlotState state = PlotState.TILLED;
    private int slotId;
    private int row;
    private int col;
    private CropEntity crop;
    private WeedEntity weed;

    public FarmPlotEntity(int slotId, int row, int col) {
        this.slotId = slotId;
        this.row = row;
        this.col = col;
        setRadius(64f);
        setZOrder(100);
        setRenderAnchorY(0.85);
        updateIcon();
    }

    private void updateIcon() {
        setIcon(getImage(state.getImagePath(), FarmPlotEntity.class));
    }

    public PlotState getState() {
        return state;
    }

    public void setState(PlotState state) {
        this.state = state;
        updateIcon();
    }

    public int getSlotId() {
        return slotId;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public CropEntity getCrop() {
        return crop;
    }

    public void setCrop(CropEntity crop) {
        this.crop = crop;
        if (crop != null) {
            // Position crop at plot center
            crop.setX(this.getX());
            crop.setY(this.getY());
        }
    }

    public WeedEntity getWeed() {
        return weed;
    }

    public void setWeed(WeedEntity weed) {
        this.weed = weed;
        if (weed != null) {
            // Position weed at plot center
            weed.setX(this.getX());
            weed.setY(this.getY());
        }
    }
}
