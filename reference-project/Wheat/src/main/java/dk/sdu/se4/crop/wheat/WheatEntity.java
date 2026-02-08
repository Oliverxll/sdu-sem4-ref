package dk.sdu.se4.crop.wheat;

import dk.sdu.se4.common.crop.data.CropEntity;

/**
 * Wheat crop entity with 4 growth stages.
 */
public class WheatEntity extends CropEntity {

    private static final int MAX_GROWTH_STAGE = 4;
    private static final float GROWTH_INTERVAL = 3f; // seconds between stages
    private static final int HARVEST_VALUE = 10;

    public WheatEntity() {
        super(MAX_GROWTH_STAGE, GROWTH_INTERVAL, HARVEST_VALUE, 56f);
    }

    @Override
    protected void updateIcon() {
        String imagePath = "/wheat_stage_" + getGrowthStage() + ".png";
        setIcon(getImage(imagePath, WheatEntity.class));
    }
}
