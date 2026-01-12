package dk.sdu.se4.common.data;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameTimeTest {

    private GameTime gameTime;

    @BeforeEach
    void setup() {
        gameTime = new GameTime();
    }

    @Test
    void timeTest() {
        gameTime.update(); 
        try {
            Thread.sleep(5);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        gameTime.update();

        double delta = gameTime.getDeltaTime();
        assertTrue(delta > 0.0, "Delta time should be non-negative and bigger than 0");
    }
}