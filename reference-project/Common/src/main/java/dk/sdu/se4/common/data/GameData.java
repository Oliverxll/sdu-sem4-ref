package dk.sdu.se4.common.data;

public class GameData {

    private final GameTime time = new GameTime();
    private final GameKeys keys = new GameKeys();

    private int displayWidth = 1440;
    private int displayHeight = 810;

    public void setDisplayWidth(int width) {
        this.displayWidth = width;
    }

    public int getDisplayWidth() {
        return displayWidth;
    }

    public void setDisplayHeight(int height) {
        this.displayHeight = height;
    }

    public int getDisplayHeight() {
        return displayHeight;
    }

    public GameTime getTime() {
        return time;
    }

    public GameKeys getKeys() {
        return keys;
    }
}
