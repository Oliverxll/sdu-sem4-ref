package dk.sdu.se4.common.crop.data;

import dk.sdu.se4.common.data.Entity;
import javafx.scene.effect.ColorAdjust;

/**
 * Base class for all crop entities.
 * Concrete crops (Wheat, Tomato, etc.) extend this class.
 */
public abstract class CropEntity extends Entity {

    private int growthStage = 0;
    private int maxGrowthStage;
    private float growthTimer = 0f;
    private float growthInterval;
    private int harvestValue;
    private boolean watered = false;
    
    // Hover effect
    private boolean hovered = false;
    private final ColorAdjust hoverEffect = new ColorAdjust(0, 0, 0.3, 0);
    
    // Weed damage effect - lerps toward brown/death
    private float weedDamage = 0f;
    private final ColorAdjust weedDamageEffect = new ColorAdjust();

    /**
     * Creates a new crop entity.
     * 
     * @param maxGrowthStage Number of growth stages (0 to maxGrowthStage)
     * @param growthInterval Time in seconds between growth stages
     * @param harvestValue Money earned when harvested
     */
    public CropEntity(int maxGrowthStage, float growthInterval, int harvestValue, float radius) {
        this.maxGrowthStage = maxGrowthStage;
        this.growthInterval = growthInterval;
        this.harvestValue = harvestValue;
        setRadius(radius);
        setZOrder(50);
        setRenderAnchorY(0.85);
        updateIcon();
    }

    /**
     * Advances growth based on delta time. Only grows if watered.
     * 
     * @param deltaTime Time since last frame in seconds
     */
    public void grow(float deltaTime) {
        if (!watered || isFullyGrown()) {
            return;
        }

        growthTimer += deltaTime;
        if (growthTimer >= growthInterval) {
            growthTimer = 0f;
            growthStage++;
            updateIcon();
            
            if (isFullyGrown()) {
                System.out.println("Crop fully grown!");
            }
        }
    }

    /**
     * Updates the entity's icon based on current growth stage.
     * Subclasses implement this to provide stage-specific images.
     */
    protected abstract void updateIcon();

    public boolean isFullyGrown() {
        return growthStage >= maxGrowthStage;
    }

    public int getGrowthStage() {
        return growthStage;
    }

    public int getMaxGrowthStage() {
        return maxGrowthStage;
    }

    public int getHarvestValue() {
        return harvestValue;
    }

    public boolean isWatered() {
        return watered;
    }

    public void setWatered(boolean watered) {
        this.watered = watered;
    }

    public float getGrowthTimer() {
        return growthTimer;
    }

    public float getGrowthInterval() {
        return growthInterval;
    }

    public boolean isHovered() {
        return hovered;
    }

    /**
     * Sets the hover state and applies/removes the hover effect.
     * @param hovered Whether the crop is being hovered
     */
    public void setHovered(boolean hovered) {
        this.hovered = hovered;
        updateEffect();
    }

    public float getWeedDamage() {
        return weedDamage;
    }

    /**
     * Sets the weed damage progress (0.0 to 1.0+).
     * Lerps the tint toward brown, then snaps to off-black at death.
     * @param damage Progress from 0 (healthy) to 1+ (dead)
     */
    public void setWeedDamage(float damage) {
        this.weedDamage = damage;
        updateEffect();
    }

    /**
     * Updates the visual effect based on hover and weed damage state.
     */
    private void updateEffect() {
        if (getImageView() == null) {
            return;
        }

        if (weedDamage >= 1.0f) {
            // Dead - off-black tint
            weedDamageEffect.setHue(0);
            weedDamageEffect.setSaturation(-0.9);
            weedDamageEffect.setBrightness(-0.7);
            weedDamageEffect.setContrast(0);
            getImageView().setEffect(weedDamageEffect);
        } else if (weedDamage > 0) {
            // Lerp toward brown tint based on damage
            // Brown effect: reduce saturation, reduce brightness slightly
            weedDamageEffect.setHue(0);
            weedDamageEffect.setSaturation(-0.8f * weedDamage);
            weedDamageEffect.setBrightness(-0.3f * weedDamage);
            weedDamageEffect.setContrast(0);
            getImageView().setEffect(weedDamageEffect);
        } else if (hovered) {
            // Hover effect - brighten
            getImageView().setEffect(hoverEffect);
        } else {
            // No effect
            getImageView().setEffect(null);
        }
    }
}
