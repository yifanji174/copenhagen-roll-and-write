package d2c;

import comp1110.ass2.copenhagen.controller.GameEngine;
import comp1110.ass2.copenhagen.model.Dice;
import comp1110.ass2.copenhagen.model.Player;
import comp1110.ass2.copenhagen.model.Tile;
import comp1110.ass2.copenhagen.utils.ConstantData;
import comp1110.ass2.copenhagen.utils.GameSettings;
import comp1110.ass2.copenhagen.utils.Utils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.ArrayList;
import java.util.Arrays;



public class D2CTest {
    Dice dice;
    ArrayList<Player> players;
    Player currentPlayer;
    GameEngine gameEngine;

    /**
     * Set up the game engine
     * There are 2 players, their id are 0 and 1
     * Player 0 is the current player
     * Currently the dice has 3 red 1 blue and 1 white
     * <p>
     * Place two tiles before the test begins
     * 1.B3 at (0,0) with 1 rotation(PI/2, clockwise), windows = [true,false,true]
     * 2.G4L at (3,0) with no rotation, windows = [true,false,true,true]
     */
    @BeforeEach
    void setUp() {
        dice = new Dice();
        players = new ArrayList<>();
        players.add(new Player(0));
        players.add(new Player(1));
        dice.setColors(new String[]{"Red", "Red", "Red", "Blue", "White"});
        gameEngine = new GameEngine(players,dice,new GameSettings(2));
        gameEngine.setCurrentPlayer(0);
        currentPlayer = gameEngine.getCurrentPlayer();
        currentPlayer.placeTile(0,0,new Tile("B3",1,new boolean[]{true,false,true}));
        currentPlayer.placeTile(3,0,new Tile("G4L",0,new boolean[]{true,false,true,true}));
    }

    /**
     * Test 1 is to test whether the player can select a particular tile
     * There are 5 test cases:
     * 1. Current player choose a R3 which is allowed
     * 2. Current player choose a R4 which is allowed
     * 3. Current player choose a R5 which is NOT allowed
     * 4. Current player choose a G3 which is Not allowed
     * 5. Current player choose a B2 which is allowed
     */
    @Test
    public void test1(){
        Assertions.assertTrue(currentPlayer.selectTile("R3", dice));
        Assertions.assertTrue(currentPlayer.selectTile("R4", dice));
        Assertions.assertFalse(currentPlayer.selectTile("R5", dice));
        Assertions.assertFalse(currentPlayer.selectTile("G3", dice));
        Assertions.assertTrue(currentPlayer.selectTile("B2", dice));
    }

    /**
     * Test 2 is to test whether the player can put a particular tile in facade sheet
     * Before the player place, there are already 2 tiles in sheet
     * 1.B3 at (0,0) with 1 rotation(PI/2, clockwise), windows = [true,false,true]
     * 2.G4L at (3,0) with no rotation, windows = [true,false,true,true]
     * <p>
     * There are 5 test cases
     * 1.Y3 at (1,0) with no rotation, windows = [false,true,true] NOT ALLOWED
     * 2.Y3 at (1,0) with 3 rotation(3PI/2,clockwise), windows = [false,true,true] ALLOWED
     * 3.Y3 at (2,0) with 2 rotation(3PI/2,clockwise), windows = [false,true,true] NOT ALLOWED
     * 4.Y3 at (2,0) with 1 rotation(PI/2,clockwise), windows = [false,true,true] Allowed
     * 5.Y3 at (1,1) with 3 rotation(3PI/2,clockwise), windows = [false,true,true] NOT ALLOWED
     * 6.Y4R at (2,2) with 1 rotation(PI/2,clockwise), windows = [false,true,true,true,true] ALLOWED
     * 7.B2 at (2,2) with no rotation, windows = [false,true] NOT ALLOWED
     */
    @Test
    public void test2_1(){
        Assertions.assertFalse(currentPlayer.placeTile(1,0,new Tile("Y3",0,new boolean[]{false,true,true})));
    }
    @Test
    public void test2_2(){
        Assertions.assertTrue(currentPlayer.placeTile(1,0,new Tile("Y3",3,new boolean[]{false,true,true})));
    }
    @Test
    public void test2_3(){
        Assertions.assertFalse(currentPlayer.placeTile(2,0,new Tile("Y3",3,new boolean[]{false,true,true})));
    }
    @Test
    public void test2_4(){
        Assertions.assertTrue(currentPlayer.placeTile(2,0,new Tile("Y3",1,new boolean[]{false,true,true})));
    }
    @Test
    public void test2_5(){
        Assertions.assertFalse(currentPlayer.placeTile(1,1,new Tile("Y3",3,new boolean[]{false,true,true})));
    }
    @Test
    public void test2_6(){
        Assertions.assertTrue(currentPlayer.placeTile(2,2,new Tile("Y4R",1,new boolean[]{false,true,true,true,true})));
    }
    @Test
    public void test2_7(){
        Assertions.assertFalse(currentPlayer.placeTile(2,2,new Tile("B2",0,new boolean[]{false,true})));
    }
}
