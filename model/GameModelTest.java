package model;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameModelTest {

    private GameModel model;

    @BeforeEach
    void setUp() {
        DifficultyConfigLoader config = new DifficultyConfigLoader();
        model = new GameModel(config);
        model.startNewGame("Test", Difficulty.FACIL);
    }


    @Test
    void testIsNumeric_ValidNumber() {
        assertTrue(model.isNumeric("10"));
    }

    @Test
    void testIsNumeric_InvalidText() {
        assertFalse(model.isNumeric("abc"));
    }

    @Test
    void testCheckNumber_IncrementsAttempts() {
        model.checkNumber(5);
        model.checkNumber(8);
        assertEquals(2, model.getAttempts());
    }


    @Test
    void testIsInRange_LowerBoundary() {
        assertTrue(model.isInRange(1));
    }

    @Test
    void testIsInRange_UpperBoundary() {
        assertTrue(model.isInRange(20));
    }

    @Test
    void testIsInRange_BelowRange() {
        assertFalse(model.isInRange(0));
    }

    @Test
    void testIsInRange_AboveRange() {
        assertFalse(model.isInRange(21));
    }
}
