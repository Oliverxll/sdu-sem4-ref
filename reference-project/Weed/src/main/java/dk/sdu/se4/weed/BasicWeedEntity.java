package dk.sdu.se4.weed;

import dk.sdu.se4.common.weed.data.WeedEntity;

/**
 * Basic weed entity that grows on farm plots.
 * Rendered as an overlay on top of the plot and crop.
 */
public class BasicWeedEntity extends WeedEntity {

    public BasicWeedEntity() {
        setRadius(32f);
        setZOrder(1);
        setRenderAnchorY(0.85);
        setIcon(getImage("/weed.png", BasicWeedEntity.class));
    }
}
