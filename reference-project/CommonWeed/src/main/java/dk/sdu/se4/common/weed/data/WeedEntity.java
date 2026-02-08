package dk.sdu.se4.common.weed.data;

import dk.sdu.se4.common.data.Entity;
import dk.sdu.se4.common.data.ICollidable;

/**
 * Abstract base class for all weed entities.
 * Concrete weed types extend this class and provide their own icon.
 * 
 * <p>Weeds grow on farm plots and damage crops over time.
 * The {@code exposureTime} tracks how long a crop has been exposed to this weed.</p>
 */
public abstract class WeedEntity extends Entity implements ICollidable {

    private float exposureTime = 0f;

    /**
     * Gets how long the crop on the same plot has been exposed to this weed.
     * @return Exposure time in seconds
     */
    public float getExposureTime() {
        return exposureTime;
    }

    /**
     * Adds delta time to the exposure timer.
     * @param deltaTime Time since last frame in seconds
     */
    public void addExposureTime(float deltaTime) {
        this.exposureTime += deltaTime;
    }

    /**
     * Resets the exposure timer to zero (e.g., when a crop is killed).
     */
    public void resetExposureTime() {
        this.exposureTime = 0f;
    }
}
