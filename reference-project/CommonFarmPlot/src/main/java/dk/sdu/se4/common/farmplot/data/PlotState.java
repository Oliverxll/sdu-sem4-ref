package dk.sdu.se4.common.farmplot.data;

/**
 * Represents the state of a farm plot.
 */
public enum PlotState {
    TILLED("plot_tilled.png"),
    WATERED("plot_watered.png");

    private final String imageName;

    PlotState(String imageName) {
        this.imageName = imageName;
    }

    public String getImagePath() {
        return "/" + imageName;
    }
}
