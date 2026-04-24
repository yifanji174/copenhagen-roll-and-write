package comp1110.ass2.copenhagen.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiceTest {
    private Dice dice;


    @BeforeEach
    void setUp() {
        dice = new Dice();
    }
    /**
    * Tests if the initial colors of the dice are set correctly.
    * Ensures the initial colors are not null, and the number of initially set colors is 5.
    * Also verifies that each color is initialized and is one of the valid color options.
    **/
    @Test
    void testInitialColorsAreSet() {
        String[] initialColors = dice.getCurrentColors();
        assertNotNull(initialColors, "Initial colors should not be null");
        assertEquals(5, initialColors.length, "There should be 5 colors initially set");
        for (String color : initialColors) {
            assertNotNull(color, "Each color should be initialized");
            assertTrue(isValidColor(color), "The color should be one of the valid color options");
        }
    }

    /**
    * Tests if the dice can generate new random colors.
    * Ensures the new colors are not null, and the number of colors after rolling the dice is 5.
    * Also verifies that each color is valid and initialized.
    **/
    @Test
    void testGetNextRandomColors() {
        String[] firstColors = dice.getCurrentColors();
        String[] newColors = dice.getNextRandomColors();

        assertNotNull(newColors, "New colors should not be null");
        assertEquals(5, newColors.length, "There should be 5 colors after rolling the dice");

        for (String color : newColors) {
            assertNotNull(color, "Each color should be initialized");
            assertTrue(isValidColor(color), "The color should be one of the valid color options");
        }
    }

    /**
     * Tests if the setColors method can correctly set valid custom colors.
     * Sets the colors to a custom array of 5 colors (Red, Blue, Green, Yellow, Purple),
     * and verifies if the current colors match the custom values.
     **/
    @Test
    void testSetValidColors() {
        String[] customColors = {"Red", "Blue", "Green", "Yellow", "Purple"};
        dice.setColors(customColors);
        String[] currentColors = dice.getCurrentColors();
        assertArrayEquals(customColors, currentColors, "Colors should be correctly set to custom values");
    }

    /** Tests the behavior of the setColors method when an invalid color array is set.
     * The invalid color array has fewer than 5 colors (only Red and Blue),
     * and the dice's colors should not be changed.
    **/
    @Test
    void testSetInvalidColors() {
        String[] invalidColors = {"Red", "Blue"}; // Invalid length, should be ignored
        dice.setColors(invalidColors);
        String[] currentColors = dice.getCurrentColors();
        assertNotEquals(invalidColors.length, currentColors.length, "The invalid color array should not change the current colors");
    }

    /**Checks if the given color is valid.
     * Valid colors include Red, Blue, Green, Yellow, Purple, White, and Gray.
     **/
    private boolean isValidColor(String color) {
        String[] validColors = {"Red", "Blue", "Green", "Yellow", "Purple", "White", "Gray"};
        for (String validColor : validColors) {
            if (validColor.equals(color)) {
                return true;
            }
        }
        return false;
    }
}