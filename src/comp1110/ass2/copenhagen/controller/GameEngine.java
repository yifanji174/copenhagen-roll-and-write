package comp1110.ass2.copenhagen.controller;

import comp1110.ass2.copenhagen.model.Dice;
import comp1110.ass2.copenhagen.model.Player;
import comp1110.ass2.copenhagen.utils.GameSettings;

import java.util.ArrayList;
import java.util.List;

public class GameEngine {

    private boolean abilityReuse = false;
    private ArrayList<String> availableTilesLimitedReuse;
    private ArrayList<Player> players;
    private ArrayList<String> availableTilesLimited;
    private ArrayList<String> availableTilesUnlimited;
    private Dice dice;
    private ArrayList<String> currentDice;
    private GameSettings gameSettings;
    private Player currentPlayer;
    //0->tile not placed
    //1->tile placed
    private int currentPlayerStatus;
    private ArrayList<String> currentPlayerBonusUsed;
    public ArrayList<String> getAvailableTiles(){
        ArrayList<String> tiles = new ArrayList<>();
        for(String tile: availableTilesLimited){
            if(currentPlayer.selectTile(tile,dice)){
                tiles.add(tile);
            }
        }
        for(String tile: availableTilesUnlimited){
            if(currentPlayer.selectTile(tile,dice)){
                tiles.add(tile);
            }
        }
        return tiles;
    }
    public ArrayList<String> getAvailableTilesLimited() {
        return availableTilesLimited;
    }

    public void setAvailableTilesLimited(ArrayList<String> availableTilesLimited) {
        this.availableTilesLimited = availableTilesLimited;
    }

    public ArrayList<String> getAvailableTilesUnlimited() {
        return availableTilesUnlimited;
    }

    public void setAvailableTilesUnlimited(ArrayList<String> availableTileUnlimited) {
        this.availableTilesUnlimited = availableTileUnlimited;
    }

    /**
     * To initialize gameEngine
     * @author Jerry Yang
     */
    public GameEngine(ArrayList<Player> players, Dice dice, GameSettings gameSettings) {
        this.players = players;
        this.currentPlayer = players.get(0);
        this.currentPlayerStatus = 0;
        this.dice = dice;
        this.currentDice = new ArrayList<>(List.of(dice.getCurrentColors()));
        this.gameSettings = gameSettings;
        this.currentPlayerBonusUsed = new ArrayList<>();
    }

    /**
     * Set whose turn it is currently
     * @author Jerry Yang
     */
    public boolean setCurrentPlayer(int id) {
        if(this.players!=null && !this.players.isEmpty() && this.players.stream().anyMatch(x->x.getId() == id)) {
            this.currentPlayer = this.players.get(id);
            return true;
        }
        else {
            return false;
        }
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Dice getDice() {
        return dice;
    }

    public GameSettings getGameSettings() {
        return gameSettings;
    }

    public void startGame(){
        System.out.println("Program entrance, to be Implemented.");
    }

    /**
     * @return 0-> tile not placed yet 1-> Tile placed
     */
    public int getCurrentPlayerStatus() {
        return currentPlayerStatus;
    }

    public void setCurrentPlayerStatus(int currentPlayerStatus) {
        this.currentPlayerStatus = currentPlayerStatus;
    }

    /**
     * To get the next player based on their id order
     * if there is no player behind the current player
     * next player is the first player
     */
    public void nextPlayer(){
        int id = currentPlayer.getId();
        if(id == players.size()-1){
            currentPlayer = players.get(0);
        }
        else {
            currentPlayer = players.get(id+1);
        }
        currentPlayerStatus = 0;
    }

    public ArrayList<String> getCurrentDice() {
        return currentDice;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void setCurrentDice(List<String> currentDice) {
        this.currentDice.clear();
        this.currentDice.addAll(currentDice);
    }

    public boolean isAbilityReuse() {
        return abilityReuse;
    }

    public void setAbilityReuse(boolean abilityReuse) {
        this.abilityReuse = abilityReuse;
    }

    public ArrayList<String> getAvailableTilesLimitedReuse() {
        return availableTilesLimitedReuse;
    }

    public void setAvailableTilesLimitedReuse(ArrayList<String> availableTilesLimitedReuse) {
        this.availableTilesLimitedReuse = availableTilesLimitedReuse;
    }
    public int[] getAllScore(){
        int[] score = new int[players.size()];
        for(int i = 0; i < players.size(); i++){
            score[i] = players.get(i).getScore();
        }
        return score;
    }

    /**
     * To get the used bonus color of the current player
     * When the player's round is over the list will be cleard
     * @return A list of color with max size of 2
     */
    public ArrayList<String> getCurrentPlayerBonusUsed() {
        return currentPlayerBonusUsed;
    }

    /**
     * To get available tiles based on one or two bonus activated
     * @param color the bonus color
     * @param num 1 or 2
     * @return A list of tile names
     */
    public ArrayList<String> getAvailableTilesByBonus(String color,int num){
        ArrayList<String> tiles = new ArrayList<>();
        for(String tile: availableTilesLimited){
            if(currentPlayer.selectTileByBonus(tile,dice,color,num)){
                tiles.add(tile);
            }
        }
        for(String tile: availableTilesUnlimited){
            if(currentPlayer.selectTileByBonus(tile,dice,color,num)){
                tiles.add(tile);
            }
        }
        return tiles;
    }
}
