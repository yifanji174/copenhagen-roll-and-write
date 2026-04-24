package comp1110.ass2.copenhagen.model;

import comp1110.ass2.copenhagen.controller.GameEngine;
import comp1110.ass2.copenhagen.utils.ConstantData;
import comp1110.ass2.gui.GameGUI;

import java.util.Arrays;
import java.util.List;

/**
 * The Ability class provides a set of static methods representing different game abilities
 * such as rerolling dice, preventing X marks, setting one X, and changing the color of dice.
 */
public class Ability {

    /**
     * Rerolls the dice at the specified indices and updates their colors.
     *
     * @param gameEngine the game engine handling the dice operations
     * @param diceIndex a list of indices specifying which dice to reroll
     */
    public static void ReRoll(GameEngine gameEngine, List<Integer> diceIndex){
        for (int index : diceIndex){
            gameEngine.getDice().getNextRandomColors(index);
        }
        System.out.println(Arrays.toString(gameEngine.getDice().getCurrentColors()));
    }
    /**
     * Enables the "No X" flag for the player, preventing them from receiving an X mark.
     *
     * @param player the player for whom the No X flag should be set
     */
    public static void NoX(Player player){
        // Set the player's "No X" flag to true
        player.setNoXFlag(true);
    }

    public static void OneX(GameGUI gui, GameEngine gameEngine){
        // Set the "S1X" tile as an available option in the GUI
        gui.setAvailableTiles(List.of("S1X"));
        // Update the current player status in the game engine
        gameEngine.setCurrentPlayerStatus(0);
    }

    /**
     * Changes the color of dice at specified indices to the color corresponding to the provided index.
     *
     * @param gameEngine the game engine managing the dice operations
     * @param diceIndex a list of indices specifying which dice to change color
     * @param color_index the index representing the color to set (0 for Red, 1 for Blue, 2 for Purple,
     *                    3 for Green, 4 for Yellow)
     * @throws IllegalArgumentException if the color index is out of bounds
     */
    public static void ColorChange(GameEngine gameEngine, List<Integer> diceIndex, int color_index){
        // Define the mapping between index and color
        String[] colors = {"Red", "Blue", "Purple", "Green", "Yellow"};

        // Get the color corresponding to the index
        if (color_index < 0 || color_index >= colors.length) {
            throw new IllegalArgumentException("Invalid color index");
        }

        String selectedColor = colors[color_index];

        // Apply the color change to the specified dice
        for (int index : diceIndex) {
            gameEngine.getDice().setColor(index, selectedColor);
        }
    }
}
