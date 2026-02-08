package dk.sdu.se4.common.data;

/**
 * Handles all game input including keyboard and mouse state.
 * Tracks current and previous frame state for press detection.
 */
public class GameInput {

    // Mouse state
    private double mouseX;
    private double mouseY;
    private boolean rightClickPressed;
    private boolean prevRightClickPressed;
    private boolean leftClickDown;
    private boolean leftClickPressed;
    private boolean prevLeftClickPressed;

    // Keyboard state
    private int keyPressed = -1;
    private int prevKeyPressed = -1;

    public GameInput() {
    }

    /**
     * Updates previous frame state. Call once per frame after processing input.
     */
    public void update() {
        prevRightClickPressed = rightClickPressed;
        rightClickPressed = false; // Reset after consuming
        prevLeftClickPressed = leftClickPressed;
        leftClickPressed = false; // Reset after consuming
        prevKeyPressed = keyPressed;
        keyPressed = -1; // Reset after consuming
    }

    // Mouse position methods
    public double getMouseX() {
        return mouseX;
    }

    public void setMouseX(double mouseX) {
        this.mouseX = mouseX;
    }

    public double getMouseY() {
        return mouseY;
    }

    public void setMouseY(double mouseY) {
        this.mouseY = mouseY;
    }

    // Right-click methods
    public void setRightClickPressed(boolean pressed) {
        this.rightClickPressed = pressed;
    }

    /**
     * Returns true only on the frame the right mouse button was pressed.
     */
    public boolean isRightClickPressed() {
        return rightClickPressed && !prevRightClickPressed;
    }

    // Left-click methods
    public void setLeftClickDown(boolean down) {
        this.leftClickDown = down;
    }

    public void setLeftClickPressed(boolean pressed) {
        this.leftClickPressed = pressed;
    }

    /**
     * Returns true only on the frame the left mouse button was pressed.
     */
    public boolean isLeftClickPressed() {
        return leftClickPressed && !prevLeftClickPressed;
    }

    /**
     * Returns true while the left mouse button is held down.
     */
    public boolean isLeftClickDown() {
        return leftClickDown;
    }

    // Keyboard methods

    /**
     * Sets the key code that was pressed this frame.
     * @param keyCode the key code (e.g., KeyCode.ordinal())
     */
    public void setKeyPressed(int keyCode) {
        this.keyPressed = keyCode;
    }

    /**
     * Returns the key code pressed this frame, or -1 if none.
     * Only returns a value on the frame the key was first pressed.
     */
    public int getKeyPressed() {
        return (keyPressed != -1 && keyPressed != prevKeyPressed) ? keyPressed : -1;
    }
}
