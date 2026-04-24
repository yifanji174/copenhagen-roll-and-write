package comp1110.ass2.copenhagen.model;

import comp1110.ass2.copenhagen.utils.ConstantData;
import comp1110.ass2.copenhagen.utils.Utils;

import java.util.ArrayList;
import java.util.HashMap;

public class Player {
    private int id;
    private int score;
    private FacadeSheet facadeSheet;
    private int starUsed = 0;
    private int bonusUsed = 0;

    public HashMap<String, Integer> starUsedCount = new HashMap<>() {{
        put("Red", 0);
        put("Blue", 0);
        put("Purple", 0);
        put("Green", 0);
        put("Yellow", 0);
    }};

    // Track the number of times each bonus is used for each color
    public HashMap<String, Integer> bonusUsedCount = new HashMap<>() {{
        put("Red", 0);
        put("Blue", 0);
        put("Purple", 0);
        put("Green", 0);
        put("Yellow", 0);
    }};

    // To record each player's ability.Key:Color, value:Position of X
    public HashMap<String,Integer> abilityTrack;

    private boolean noXFlag = false;

    public Player(int id) {
        this.id = id;
        this.score = 0;
        this.facadeSheet = new FacadeSheet();
        this.abilityTrack = new HashMap<>();
        this.abilityTrack.put("Red",1);
        this.abilityTrack.put("Blue",-1);
        this.abilityTrack.put("Purple",-1);
        this.abilityTrack.put("Green",-1);
        this.abilityTrack.put("Yellow",-1);
    }

    /**
     * To show whether player can select a particular tile based on 5 colors
     * @author Jerry Yang
     */
    public boolean selectTile(String tile,Dice dice){
        String color = ConstantData.colors.get(tile.charAt(0)+"");
        int number = Integer.parseInt(tile.charAt(1)+"");
        int diceColorNumber = 0;
        for(String i:dice.getCurrentColors()){
            if (i.equals(color)|| i.equals("White")){
                diceColorNumber++;
            }
        }
        return diceColorNumber >= number;
    }

    /**
     * The same to selectTile(String tile,Dice dice)
     * Used in bonus ability usage
     * @param tile a particular tile
     * @param dice 5 dice with colors
     * @param colorBonus the color chose by player
     * @param num no bigger than 2 because the player can only use at most 2 bonus in a round
     * @return whether the player can select a tile with bonus activated
     */
    public boolean selectTileByBonus(String tile,Dice dice,String colorBonus,int num){
        String color = ConstantData.colors.get(tile.charAt(0)+"");
        int number = Integer.parseInt(tile.charAt(1)+"");
        int diceColorNumber = 0;
        for(String i:dice.getCurrentColors()){
            if (i.equals(color)|| i.equals("White")){
                diceColorNumber++;
            }
        }
        if (colorBonus.equals(color)){
            diceColorNumber = diceColorNumber+num;
        }
        return diceColorNumber >= number;
    }

    public int getId() {
        return id;
    }

    /**
     * Place a tile in facadeSheet
     * @author Jerry Yang
     */
    public boolean placeTile(int x, int y, Tile tile){
        boolean placeResult = this.facadeSheet.placeTile(x,y,tile, this.noXFlag);
        if (placeResult){
            this.noXFlag = false;
        }
        //To check whether to score
        ArrayList<Integer> xs = new ArrayList<>();
        ArrayList<Integer> ys = new ArrayList<>();
        int[][] coordinates = Utils.rotate(ConstantData.tiles.get(tile.getName()),tile.getRotation());
        for(int i =0; i < coordinates[0].length; i++){
            int xOnGrid = coordinates[0][i]+x;
            int yOnGrid = coordinates[1][i]+y;
            if(xs.stream().noneMatch(j->j.equals(xOnGrid))){
                xs.add(xOnGrid);
            }
            if(ys.stream().noneMatch(j->j.equals(yOnGrid))){
                ys.add(yOnGrid);
            }
        }
        for(Integer tempX:xs){
            int countX = 0;
            boolean flag = true;
            for (int tempY = 0;tempY< 9;tempY++){
                if (this.facadeSheet.axios[tempX][tempY].isOccupied()){
                    if(!this.facadeSheet.axios[tempX][tempY].isWindows()){
                        countX++;
                    }
                }
                else {
                    countX = 0;
                    flag = false;
                    break;
                }
            }
            if (flag&&countX == 0){
                this.score =Math.min(12,score+4);
            }
            else if (flag&&countX >= 1){
                this.score =Math.min(12,score+2);
            }
        }
        for(Integer tempY:ys){
            int countX = 0;
            boolean flag = true;
            for (int tempX = 0;tempX< 5;tempX++){
                if (this.facadeSheet.axios[tempX][tempY].isOccupied()){
                    if(!this.facadeSheet.axios[tempX][tempY].isWindows()){
                        countX++;
                    }
                }
                else {
                    countX = 0;
                    flag = false;
                    break;
                }
            }
            if (flag&&countX == 0){
                this.score =Math.min(12,score+2);
            }
            else if (flag&&countX >= 1){
                this.score =Math.min(12,score+1);
            }
        }
        return placeResult;
    }

    public boolean isNoXFlag() {
        return noXFlag;
    }

    public void setNoXFlag(boolean noXFlag) {
        this.noXFlag = noXFlag;
    }

    /**
     * To place X at the columns of a particular color
     * If a previous position of X is A, the new position should be A+num
     * The new position should not exceed the max index
     * If A+num>max index, then the new position is max index
     * If a particular color is fulfilled, the player get 2 score
     * @param color a particular color
     * @return true if success, false if fail
     * @author Yifan Ji
     */
    public boolean abilityTrackPlace(String color,int num){
        if (this.abilityTrack.containsKey(color)) {
            int currentPos = this.abilityTrack.get(color);
            int newPos = currentPos + num;
            int maxIndex = ConstantData.abilitySheet.get(color)[2][0];
            if (newPos >= maxIndex) {
                newPos = maxIndex;
                this.score = Math.min(12,score+2);
            }
            this.abilityTrack.put(color, newPos);
            return true;
        }
        return false;
    }

    /**
     * To return abilitySheet
     * @return a matrix array[x][y]
     * X: 0->Red 1->Blue 2->Purple 3->Green 4->Yellow
     * Y: 0->Occupied Cubes->next Bonus 2->next Star 3->available Bonus number 4->available Star number

     * The getAbilitySheet method returns the player's current ability sheet, including the current track position
     * of each color, the next bonus and star positions, and the number of available bonuses and stars.
     * @author Yifan Ji
     */
    public int[][] getAbilitySheet() {
        int[][] abilitySheet = new int[5][5];
        String[] colors = {"Red", "Blue", "Purple", "Green", "Yellow"};

        for (int i = 0; i < colors.length; i++) {
            int currentPos = this.abilityTrack.get(colors[i]);
            abilitySheet[i][0] = currentPos+1;
            int[][] colorData = ConstantData.abilitySheet.get(colors[i]);
            int nextStar = -1;
            int nextBonus = -1;
            for (int starPos : colorData[0]) {
                if (starPos > currentPos) {
                    nextStar = starPos;
                    break;
                }

            }
            // the position of the next bonus for the color
            for (int bonusPos : colorData[1]) {
                if (bonusPos > currentPos) {
                    nextBonus = bonusPos;
                    break;
                }
            }
            abilitySheet[i][1] = nextBonus;
            abilitySheet[i][2] = nextStar;

            int availableBonus = 0;
            int availableStar = 0;
            for (int starPos : colorData[0]) {
                if (starPos <= currentPos) {
                    availableStar++;
                }
            }
            for (int bonusPos : colorData[1]) {
                if (bonusPos <= currentPos) {
                    availableBonus++;
                }
            }
            abilitySheet[i][3] = availableBonus-bonusUsed; // number of available bonus
            abilitySheet[i][4] = availableStar-starUsed;  // number of available star
        }
        return abilitySheet;
    }

    public int getScore() {
        return score;
    }

    public FacadeSheet getFacadeSheet() {
        return facadeSheet;
    }
}
