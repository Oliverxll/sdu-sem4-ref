/**
 * This class manages game timing data, particularly delta time, which represents the time elapsed since the last frame.
 * Delta time is used to scale the speed of moving elements by multiplying their base speed with the time since the last update.
 * This approach makes movement time-dependent and independent of frame rate, ensuring consistent gameplay across different system performances.
 * Without delta time, applying a fixed movement speed every frame would cause objects to move faster on powerful systems and slower on less capable ones, leading to inconsistent behavior. By using delta time, movement is unified and predictable regardless of hardware.
 */
package dk.sdu.se4.common.data;

public class GameTime {

    private long lastFrameTime;
    private double deltaTime;

    public void update() {
        long currentTime = System.nanoTime();
        if (lastFrameTime > 0) {
            long timeDiff = currentTime - lastFrameTime;
            this.deltaTime = timeDiff / 1_000_000_000.0; // Convert from nanoseconds to seconds
        }
        lastFrameTime = currentTime;
    }

    public double getDeltaTime() {
        return deltaTime;
    }
}
