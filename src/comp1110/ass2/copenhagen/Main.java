package comp1110.ass2.copenhagen;

import comp1110.ass2.copenhagen.controller.GameEngine;
import comp1110.ass2.copenhagen.model.Dice;
import comp1110.ass2.copenhagen.model.Player;
import comp1110.ass2.copenhagen.model.Tile;
import comp1110.ass2.copenhagen.model.Ability;
import comp1110.ass2.copenhagen.utils.ConstantData;
import comp1110.ass2.copenhagen.utils.GameSettings;
import comp1110.ass2.copenhagen.utils.Utils;
import comp1110.ass2.gui.GameGUI;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.util.*;

public class Main extends Application {
    GameGUI gui;
    GameEngine gameEngine;

    @Override
    public void start(Stage stage) throws Exception {
        gui = new GameGUI();

        Scene scene = new Scene(gui, GameGUI.WINDOW_WIDTH, GameGUI.WINDOW_HEIGHT);
        //Initialize game engine
        gui.setOnStartGame((np, isAI) -> {
            gui.setMessage("start new game with " + np + " players");
            ArrayList<Player> players = new ArrayList<>();
            for (int i = 0; i < np; i++) {
                players.add(new Player(i));
            }
            gameEngine = new GameEngine(players, new Dice(), new GameSettings(np));
            ArrayList<String> availableTilesUnlimited = new ArrayList<>();
            availableTilesUnlimited.add("R2");
            availableTilesUnlimited.add("R3");
            availableTilesUnlimited.add("B2");
            availableTilesUnlimited.add("B3");
            availableTilesUnlimited.add("P2");
            availableTilesUnlimited.add("P3");
            availableTilesUnlimited.add("G2");
            availableTilesUnlimited.add("G3");
            availableTilesUnlimited.add("Y2");
            availableTilesUnlimited.add("Y3");
            gameEngine.setAvailableTilesUnlimited(availableTilesUnlimited);

            ArrayList<String> availableTilesLimited = new ArrayList<>();
            availableTilesLimited.add("R4");
            availableTilesLimited.add("R4");
            availableTilesLimited.add("R5");
            availableTilesLimited.add("B4L");
            availableTilesLimited.add("B4R");
            availableTilesLimited.add("B5");
            availableTilesLimited.add("P4");
            availableTilesLimited.add("P4");
            availableTilesLimited.add("P5");
            availableTilesLimited.add("G4L");
            availableTilesLimited.add("G4R");
            availableTilesLimited.add("G5");
            availableTilesLimited.add("Y4L");
            availableTilesLimited.add("Y4R");
            availableTilesLimited.add("Y5");
            gameEngine.setAvailableTilesLimited(availableTilesLimited);
            gui.setAvailableDice(List.of(gameEngine.getDice().getCurrentColors()));
            gui.setAvailableTiles(gameEngine.getAvailableTiles());
//            gui.setAvailableActions(List.of("Reroll", "Give up"));
//            gui.setAvailableActions(List.of("Reroll"));
            gui.setAvailableTiles(gameEngine.getAvailableTiles());
            gui.setControlPlayer(gui.getSelectedPlayer());
            updateAbilityInfo(gui.getSelectedPlayer());
            if (gameEngine.getPlayers().size() == 2) {
                apply2PlayerSpecialRule();
            }
        });
        //The player can only select a tile when the player did not place a tile
        gui.setOnTileSelected((p) -> {
            if (gameEngine.getCurrentPlayerStatus() == 0) {
                gui.setMessage("tile selected: " + p);
            } else {
                gui.setMessage("you have already placed a tile");
            }
        });

        gui.setOnTilePlaced((p) -> {
            gui.setMessage("tile placed: " + p);
            Tile tile = new Tile(p.getTileName(), p.getRotation(), p.getWindows());
            if(tile.getName().equals("R1")){
                boolean[] windows ={true};
                tile.setWindows(windows);
            }
            int playerId = gameEngine.getCurrentPlayer().getId();
            //check whether this tile can be placed
            if (playerId == p.getPlayerId() && gameEngine.getCurrentPlayerStatus() == 0 && gameEngine.getCurrentPlayer().placeTile(p.getX(), p.getY(), tile)) {
                //set status to "tile placed"
                gameEngine.setCurrentPlayerStatus(1);
                if (gameEngine.getAvailableTilesLimited().stream().anyMatch(x -> x.equals(p.getTileName()))) {
                    gameEngine.getAvailableTilesLimited().remove(p.getTileName());
                }
                gui.setScore(playerId, gameEngine.getCurrentPlayer().getScore());
                //When the player place a single cube in facadeSheet
                //The dice is not considered as used
                //Otherwise the other players can not choose this color again
                if (!p.getTileName().equals("R1")) {
                    String color = ConstantData.colors.get(p.getTileName().split("")[0]);
                    int num = Integer.parseInt(String.valueOf(p.getTileName().charAt(1)));
                    ArrayList<String> colors = gameEngine.getCurrentDice();
                    for (int i = 0; i < colors.size(); ) {
                        if (colors.get(i).equals(color) && num > 0) {
                            colors.remove(i);
                            num--;
                        } else {
                            i++;
                        }
                    }
                }
                if (gameEngine.getCurrentPlayer().getScore() >= 12) {
                    gui.endGame(gameEngine.getAllScore());
                }
                gui.setAvailableDice(gameEngine.getCurrentDice());
                //place tile in GUI
                int count_coat = 0;
                int[][] coordinates = Utils.rotate(ConstantData.tiles.get(tile.getName()), tile.getRotation());
                for (int i = 0; i < coordinates[0].length; i++) {
                    int xOnGrid = coordinates[0][i] + p.getX();
                    int yOnGrid = coordinates[1][i] + p.getY();
                    gui.setFacadeSquare(playerId, xOnGrid, yOnGrid, ConstantData.colors.get(tile.getName().charAt(0) + ""), tile.getWindows()[i]);
                }
                //To get the number of coat of arms unlocked
                int[][] completedRowsAndColumns = gameEngine.getCurrentPlayer().getFacadeSheet().getCompletedRowsAndColumns(coordinates, p.getX(), p.getY());
                if (completedRowsAndColumns[0] != null) {
                    for (int i = 0; i < completedRowsAndColumns[0].length; i++) {
                        int temp = completedRowsAndColumns[0][i];
                        if (Arrays.stream(ConstantData.POSITION_COAT_ROW).anyMatch(x -> x == temp)) {
                            count_coat++;
                        }
                    }
                }
                if (completedRowsAndColumns[1] != null) {
                    for (int i = 0; i < completedRowsAndColumns[1].length; i++) {
                        int temp = completedRowsAndColumns[1][i];
                        if (Arrays.stream(ConstantData.POSITION_COAT_COL).anyMatch(x -> x == temp)) {
                            count_coat++;
                        }
                    }
                }
                //Call the reward handle function based on the number of coat of arms unlocked
                for (int i = 0; i < count_coat; i++) {
                    triggerRewardSelection();
                }

                if (gameEngine.isAbilityReuse()) {
                    gameEngine.setAbilityReuse(false);
                    gameEngine.setAvailableTilesLimited(gameEngine.getAvailableTilesLimitedReuse());
                }
            } else {
                gui.setMessage("tile place failed");
            }
        });

        gui.setOnConfirm((s) -> {
            //When it is the player's round, switch to next player
            if (gameEngine.getCurrentPlayer().getId() == gui.getSelectedPlayer()) {
                gui.setMessage("switch to next player");
                gameEngine.nextPlayer();
                gui.setAvailableDice(List.of(gameEngine.getDice().getNextRandomColors()));
                gui.setAvailableTiles(gameEngine.getAvailableTiles());
                gameEngine.setCurrentDice(List.of(gameEngine.getDice().getCurrentColors()));
                gameEngine.getCurrentPlayerBonusUsed().clear();
            } else {
                //If it is not the player's round
                // the player can select a color and place an x in ability track based on color
                List<Integer> dices = gui.getSelectedDice();
                if (dices.size() != 1) {
                    gui.setMessage("you must select one dice");
                } else {
                    int index = dices.get(0);
                    String color = gameEngine.getCurrentDice().get(dices.get(0));
                    if (!color.equals("White")) {
                        gameEngine.getPlayers().get(gui.getSelectedPlayer()).abilityTrackPlace(color, 1);
                        if (gameEngine.getPlayers().get(gui.getSelectedPlayer()).getScore()==12){
                            gui.endGame(gameEngine.getAllScore());
                        }
                        gui.setMessage(color + " selected");
//                    gameEngine.getCurrentDice().remove(index);
                        gui.setAvailableDice(gameEngine.getCurrentDice());
//                    updateAbilityTrackDisplayAll();
                        updateAbilityInfo(gui.getSelectedPlayer());
                    } else {
                        gui.setMessage("you can not select White dice");
                    }
                }
            }
        });

        gui.setOnTrackSelectionChanged((i) -> {
        });

        gui.setOnDiceSelectionChanged((i) -> {
        });

        gui.setOnBonus((s) -> {
            //Ask the player to select a color
            int selectedPlayer = gui.getSelectedPlayer();
            if (selectedPlayer == gameEngine.getCurrentPlayer().getId() && gameEngine.getCurrentPlayerStatus() == 0) {
                Alert rewardDialog = new Alert(Alert.AlertType.CONFIRMATION);
                rewardDialog.setTitle("Use bonus");
                rewardDialog.setHeaderText("Please select color");

                ButtonType color1 = new ButtonType("Red");
                ButtonType color2 = new ButtonType("Blue");
                ButtonType color3 = new ButtonType("Purple");
                ButtonType color4 = new ButtonType("Green");
                ButtonType color5 = new ButtonType("Yellow");

                rewardDialog.getButtonTypes().setAll(color1, color2, color3, color4, color5);

                Optional<ButtonType> result = rewardDialog.showAndWait();
                if (result.isPresent()) {
                    if (result.get() == color1) {
                        int bonusNum = gameEngine.getCurrentPlayer().getAbilitySheet()[0][3] - gameEngine.getCurrentPlayer().bonusUsedCount.get("Red");
                        if (bonusNum >= 1 &&
                                (gameEngine.getCurrentPlayerBonusUsed().isEmpty() || (gameEngine.getCurrentPlayerBonusUsed().size() == 1 && gameEngine.getCurrentPlayerBonusUsed().contains("Red")))) {
                            gameEngine.getCurrentPlayerBonusUsed().add("Red");
                            gui.setAvailableTiles(gameEngine.getAvailableTilesByBonus("Red", gameEngine.getCurrentPlayerBonusUsed().size()));
                            incrementBonusUsed("Red", gameEngine.getCurrentPlayer());
                        } else {
                            gui.setMessage("use bonus failed");
                        }
                    } else if (result.get() == color2) {
                        int bonusNum = gameEngine.getCurrentPlayer().getAbilitySheet()[1][3] - gameEngine.getCurrentPlayer().bonusUsedCount.get("Blue");
                        if (bonusNum >= 1 &&
                                (gameEngine.getCurrentPlayerBonusUsed().isEmpty() || (gameEngine.getCurrentPlayerBonusUsed().size() == 1 && gameEngine.getCurrentPlayerBonusUsed().contains("Blue")))) {
                            gameEngine.getCurrentPlayerBonusUsed().add("Blue");
                            gui.setAvailableTiles(gameEngine.getAvailableTilesByBonus("Blue", gameEngine.getCurrentPlayerBonusUsed().size()));
                            incrementBonusUsed("Blue", gameEngine.getCurrentPlayer());
                        } else {
                            gui.setMessage("use bonus failed");
                        }
                    } else if (result.get() == color3) {
                        int bonusNum = gameEngine.getCurrentPlayer().getAbilitySheet()[2][3] - gameEngine.getCurrentPlayer().bonusUsedCount.get("Purple");
                        if (bonusNum >= 1 &&
                                (gameEngine.getCurrentPlayerBonusUsed().isEmpty() || (gameEngine.getCurrentPlayerBonusUsed().size() == 1 && gameEngine.getCurrentPlayerBonusUsed().contains("Purple")))) {
                            gameEngine.getCurrentPlayerBonusUsed().add("Purple");
                            incrementBonusUsed("Purple", gameEngine.getCurrentPlayer());
                            gui.setAvailableTiles(gameEngine.getAvailableTilesByBonus("Purple", gameEngine.getCurrentPlayerBonusUsed().size()));
                        } else {
                            gui.setMessage("use bonus failed");
                        }
                    } else if (result.get() == color4) {
                        int bonusNum = gameEngine.getCurrentPlayer().getAbilitySheet()[3][3] - gameEngine.getCurrentPlayer().bonusUsedCount.get("Green");
                        if (bonusNum >= 1 &&
                                (gameEngine.getCurrentPlayerBonusUsed().isEmpty() || (gameEngine.getCurrentPlayerBonusUsed().size() == 1 && gameEngine.getCurrentPlayerBonusUsed().contains("Green")))) {
                            gameEngine.getCurrentPlayerBonusUsed().add("Green");
                            incrementBonusUsed("Green", gameEngine.getCurrentPlayer());
                            gui.setAvailableTiles(gameEngine.getAvailableTilesByBonus("Green", gameEngine.getCurrentPlayerBonusUsed().size()));
                        } else {
                            gui.setMessage("use bonus failed");
                        }
                    } else if (result.get() == color5) {
                        int bonusNum = gameEngine.getCurrentPlayer().getAbilitySheet()[4][3] - gameEngine.getCurrentPlayer().bonusUsedCount.get("Yellow");
                        if (bonusNum >= 1 &&
                                (gameEngine.getCurrentPlayerBonusUsed().isEmpty() || (gameEngine.getCurrentPlayerBonusUsed().size() == 1 && gameEngine.getCurrentPlayerBonusUsed().contains("Yellow")))) {
                            gameEngine.getCurrentPlayerBonusUsed().add("Yellow");
                            incrementBonusUsed("Yellow", gameEngine.getCurrentPlayer());
                            gui.setAvailableTiles(gameEngine.getAvailableTilesByBonus("Yellow", gameEngine.getCurrentPlayerBonusUsed().size()));
                        } else {
                            gui.setMessage("use bonus failed");
                        }
                    }
                    updateAbilityTrackDisplayAll(gameEngine.getCurrentPlayer().getId());
                }
            }
        });

        gui.getPlayer_selector().getSelectionModel().selectedItemProperty().addListener((observable, oldTab, newTab) -> {
            int selectedPlayer = gui.getSelectedPlayer();
            gui.setControlPlayer(selectedPlayer);
            gui.clearDiceSelection();
            gui.clearTileSelection();
            gui.clearTrackSelection();
//            gui.setAvailableActions(List.of("Reroll"));
//            gui.setTrackInfo(gui.getSelectedPlayer(), );
            updateAbilityInfo(selectedPlayer);
        });

        gui.setOnGameAction((s) -> {
            gui.setMessage("action: " + s);

            Player player = gameEngine.getPlayers().get(gui.getSelectedPlayer());
            // Handle the different actions based on the selected ability
            switch (s) {
                case "Reroll":
                    List<Integer> dices = gui.getSelectedDice();
                    if (dices.size() < 1) {
                        gui.setMessage("you must select a dice ");
                    } else {
                        gui.setMessage("Reroll ability activated!");
                        Ability.ReRoll(gameEngine, gui.getSelectedDice());
                        gui.setAvailableDice(List.of(gameEngine.getDice().getCurrentColors()));
                        gui.setAvailableTiles(gameEngine.getAvailableTiles());
                        gui.showState();
                        incrementStarUsed("Red", player);

                    }
                    break;
                case "No X":
                    gui.setMessage("No X ability activated!");
                    Ability.NoX(player);
                    incrementStarUsed("Blue", player);
                    break;
                case "one X":
                    if (gameEngine.getCurrentPlayerStatus()!=1){
                        gui.setMessage("You can only use this ability after you placed a tile");
                        break;
                    }
                    gui.setMessage("One X ability activated!");
                    Ability.OneX(gui, gameEngine); // use only after place a tile!!!
                    incrementStarUsed("Purple", player);
                    break;
                case "Color change":
                    List<Integer> tracks = gui.getSelectedTracks();
                    if (tracks.size()!=1){
                        gui.setMessage("you must select a single track as color");
                    }else {
                        gui.setMessage("Color change ability activated!");
                        Ability.ColorChange(gameEngine, gui.getSelectedDice(), gui.getSelectedTracks().get(0));
                        gui.setAvailableDice(List.of(gameEngine.getDice().getCurrentColors()));
                        gui.setAvailableTiles(gameEngine.getAvailableTiles());
                        gui.showState();
                        incrementStarUsed("Green", player);
                    }
                    break;
                case "Use again":
                    gui.setMessage("Use again ability activated!");
                    ArrayList<String> availableTilesLimited = new ArrayList<>();
                    availableTilesLimited.add("R4");
                    availableTilesLimited.add("R4");
                    availableTilesLimited.add("R5");
                    availableTilesLimited.add("B4L");
                    availableTilesLimited.add("B4R");
                    availableTilesLimited.add("B5");
                    availableTilesLimited.add("P4");
                    availableTilesLimited.add("P4");
                    availableTilesLimited.add("P5");
                    availableTilesLimited.add("G4L");
                    availableTilesLimited.add("G4R");
                    availableTilesLimited.add("G5");
                    availableTilesLimited.add("Y4L");
                    availableTilesLimited.add("Y4R");
                    availableTilesLimited.add("Y5");
                    gameEngine.setAvailableTilesLimitedReuse(gameEngine.getAvailableTilesLimited());
                    gameEngine.setAvailableTilesLimited(availableTilesLimited);
                    gameEngine.setAbilityReuse(true);
                    gui.setAvailableDice(List.of(gameEngine.getDice().getCurrentColors()));
                    gui.setAvailableTiles(gameEngine.getAvailableTiles());
                    gui.showState();
                    incrementStarUsed("Yellow", player);
                    break;
                default:
                    gui.setMessage("Unknown action selected");
            }
            updateAbilityInfo(gui.getSelectedPlayer());
        });

        stage.setScene(scene);
        stage.setTitle("Copenhagen Roll & Write");
        stage.show();
    }

    /**
     * Helper function to increment the star used count for a specific color.
     *
     * @param color the color of the ability track (e.g., "Red", "Blue").
     * @param player the player whose star used count is being incremented.
     */
    public void incrementStarUsed(String color, Player player) {
        int currentCount = player.starUsedCount.get(color);
        player.starUsedCount.put(color, currentCount + 1);
        gui.setMessage(color + " ability (star) used " + (currentCount + 1) + " times!");
    }

    /**
     * Helper function to increment the bonus used count for a specific color.
     *
     * @param color the color of the ability track (e.g., "Red", "Blue").
     * @param player the player whose bonus used count is being incremented.
     */
    public void incrementBonusUsed(String color, Player player) {
        int currentCount = player.bonusUsedCount.get(color);
        player.bonusUsedCount.put(color, currentCount + 1);
        gui.setMessage(color + " bonus used " + (currentCount + 1) + " times!");
    }

    /**
     * Updates the ability information for the selected player.
     *
     * @param selectedPlayer the index of the selected player.
     */
    private void updateAbilityInfo(int selectedPlayer) {
        updateAbilityTrackDisplayAll(selectedPlayer);
        updateAvailableAction(selectedPlayer);
        gui.showState();
    }

    /**
     * Updates the available actions for the selected player based on their remaining ability charges.
     *
     * @param selectedPlayer the index of the selected player.
     */
    public void updateAvailableAction(int selectedPlayer) {
        if (gameEngine == null) {
            return;
        }
        // Define the ordered list of actions
        List<String> orderedActions = List.of(
                "Reroll",
                "No X",
                "one X",
                "Color change",
                "Use again"
        );
        Player player = gameEngine.getPlayers().get(selectedPlayer);
        // Updated mapping between colors and actions
        Map<String, String> colorToActionMap = Map.of(
                "Red", "Reroll",
                "Blue", "No X",
                "Purple", "one X",
                "Green", "Color change",
                "Yellow", "Use again"
        );

        // Initialize an empty list to store available actions
        List<String> availableActions = new ArrayList<>();

        // Iterate through the ordered actions and check if they are available
        for (String action : orderedActions) {
            // Get the corresponding color for this action
            String color = getColorForAction(colorToActionMap, action);

            // Get the current number of marked squares for the selected player
            int markedCount = player.abilityTrack.get(color);

            // Get the total number of stars (abilities) for this color
            int[] starPositions = ConstantData.abilitySheet.get(color)[0];
            int availableAbilities = 0;

            // Calculate how many abilities have been unlocked based on the marks
            for (int i = 0; i <= markedCount; i++) {
                if (contains(starPositions, i)) {
                    availableAbilities++;
                }
            }

            // Get the number of times the ability has been used
            int usedAbilities = player.starUsedCount.get(color);

            // Add the action only if the player has at least one available ability (charge)
            if (availableAbilities > usedAbilities) {
                availableActions.add(action);
            }
        }

        // Update the GUI with the ordered list of available actions
        gui.setAvailableActions(availableActions);
    }

    /**
     * Helper function to get the color for a specific action.
     *
     * @param colorToActionMap the map linking colors to actions.
     * @param action the action for which to find the corresponding color.
     * @return the color corresponding to the action, or null if not found.
     */
    private String getColorForAction(Map<String, String> colorToActionMap, String action) {
        for (Map.Entry<String, String> entry : colorToActionMap.entrySet()) {
            if (entry.getValue().equals(action)) {
                return entry.getKey();
            }
        }
        return null;
    }

    /**
     * Updates the ability track display for all colors for the selected player.
     *
     * @param selectedPlayer the index of the selected player.
     */
    private void updateAbilityTrackDisplayAll(int selectedPlayer) {
        updateAbilityTrackDisplay(selectedPlayer, "Red");
        updateAbilityTrackDisplay(selectedPlayer, "Blue");
        updateAbilityTrackDisplay(selectedPlayer, "Purple");
        updateAbilityTrackDisplay(selectedPlayer, "Green");
        updateAbilityTrackDisplay(selectedPlayer, "Yellow");
    }

    /**
     * Updates the ability track display for a specific color and player.
     *
     * @param player the index of the player.
     * @param colour the color of the ability track.
     */
    private void updateAbilityTrackDisplay(int player, String colour) {
        if (gameEngine == null) {
            return;
        }
        if (gameEngine.getPlayers().isEmpty()) {
            return;
        }
        Player playerObj = gameEngine.getPlayers().get(player);
        // Get the number of marked squares for this player and color
        int markedCount = playerObj.abilityTrack.get(colour);

        // Get the relevant track data for the given color
        int[][] trackData = ConstantData.abilitySheet.get(colour);
        int[] starPositions = trackData[0];     // Positions of stars (abilities)
        int[] bonusPositions = trackData[1];    // Positions of bonuses
        int maxTrackLength = trackData[2][0];   // Maximum index of the track

        // Count how many bonuses and abilities have been unlocked
        int nBonusAvailable = 0;
        int nAbilityAvailable = 0;

        // Count the number of available bonuses and abilities
        for (int i = 0; i <= markedCount; i++) {
            if (contains(bonusPositions, i)) {
                nBonusAvailable++;
            }
            if (contains(starPositions, i)) {
                nAbilityAvailable++;
            }
        }

        // Subtract used bonuses and abilities from the available count
        int availableBonusCount = nBonusAvailable - playerObj.bonusUsedCount.get(colour);
        int availableStarCount = nAbilityAvailable - playerObj.starUsedCount.get(colour);

        // Make sure the available counts are not negative
        availableBonusCount = Math.max(0, availableBonusCount);
        availableStarCount = Math.max(0, availableStarCount);

        // Find the next bonus and ability positions after the marked count
        int nBonusToNext = findNext(bonusPositions, markedCount);
        int nAbilityToNext = findNext(starPositions, markedCount);

        if (colour.equals("Red")) {
            markedCount -= 2;
        }
        // Update the ability track display using the setTrackInfo method
        gui.setTrackInfo(player, colour, markedCount + 1, availableBonusCount, availableStarCount, nBonusToNext, nAbilityToNext);
    }

    /**
     * Checks if the value exists in the array.
     *
     * @param array the array to check.
     * @param value the value to find.
     * @return true if the array contains the value, false otherwise.
     */
    private boolean contains(int[] array, int value) {
        for (int i : array) {
            if (i == value) {
                return true;
            }
        }
        return false;
    }

    /**
     * Finds the next bonus or ability position after the current marked count.
     *
     * @param positions the array of positions for bonuses or abilities.
     * @param current the current marked count.
     * @return the distance to the next position, or -1 if no next position is found.
     */
    private int findNext(int[] positions, int current) {
        for (int position : positions) {
            if (position > current) {
                return position - current;  // Return the distance to the next bonus/ability
            }
        }
        return -1;  // Return -1 if there is no next bonus/ability (player reached the max)
    }

    /**
     * Triggered when the player unlocked a coat of arm
     * and ask the player to choose a reward
     */
    private void triggerRewardSelection() {
        Alert rewardDialog = new Alert(Alert.AlertType.CONFIRMATION);
        rewardDialog.setTitle("Unlocking coats-of-arms");
        rewardDialog.setHeaderText("Please select a special action");

        ButtonType reward1 = new ButtonType("place an O");
        ButtonType reward2 = new ButtonType("place 2 Xs in ability track");

        rewardDialog.getButtonTypes().setAll(reward1, reward2);

        Optional<ButtonType> result = rewardDialog.showAndWait();
        if (result.isPresent()) {
            if (result.get() == reward1) {
                applyRewardType1();
            } else if (result.get() == reward2) {
                applyRewardType2(gameEngine.getCurrentPlayer());
            }
        }
    }

    /**
     * Triggered when the player unlock a coat of arm
     * and choose to place single Cube in the facadeSheet
     */
    private void applyRewardType1() {
        gui.setAvailableTiles(List.of("R1"));
        gameEngine.setCurrentPlayerStatus(0);
//        gameEngine.getCurrentPlayer().setNoXFlag(true);
    }

    /**
     * Triggered when the player unlock a coat of arm
     * and choose to place 2 X at the abilityTrack
     * @param player a particular player
     */
    private void applyRewardType2(Player player) {
        Alert rewardDialog = new Alert(Alert.AlertType.CONFIRMATION);
        rewardDialog.setTitle("Placing 2 X");
        rewardDialog.setHeaderText("Player " + player.getId() + " Please select color");

        ButtonType color1 = new ButtonType("Red");
        ButtonType color2 = new ButtonType("Blue");
        ButtonType color3 = new ButtonType("Purple");
        ButtonType color4 = new ButtonType("Green");
        ButtonType color5 = new ButtonType("Yellow");

        rewardDialog.getButtonTypes().setAll(color1, color2, color3, color4, color5);

        Optional<ButtonType> result = rewardDialog.showAndWait();
        if (result.isPresent()) {
            if (result.get() == color1) {
                player.abilityTrackPlace("Red", 2);
            } else if (result.get() == color2) {
                player.abilityTrackPlace("Blue", 2);
            } else if (result.get() == color3) {
                player.abilityTrackPlace("Purple", 2);
            } else if (result.get() == color4) {
                player.abilityTrackPlace("Green", 2);
            } else if (result.get() == color5) {
                player.abilityTrackPlace("Yellow", 2);
            }
            if (player.getScore() == 12){
                gui.endGame(gameEngine.getAllScore());
            }
            updateAbilityTrackDisplayAll(gameEngine.getCurrentPlayer().getId());
            updateAbilityInfo(gui.getSelectedPlayer());
        }
    }

    /**
     * Special rule triggered when there are 2 players
     */
    private void apply2PlayerSpecialRule() {
        this.gameEngine.getAvailableTilesLimited().remove("R4");
        this.gameEngine.getAvailableTilesLimited().remove("B4L");
        this.gameEngine.getAvailableTilesLimited().remove("P4");
        this.gameEngine.getAvailableTilesLimited().remove("G4L");
        this.gameEngine.getAvailableTilesLimited().remove("Y4L");
        gui.setAvailableTiles(gameEngine.getAvailableTiles());
        applyRewardType2(gameEngine.getPlayers().get(0));
        applyRewardType2(gameEngine.getPlayers().get(1));
        updateAbilityInfo(gui.getSelectedPlayer());
    }
}
