package comp1110.ass2.copenhagen.model;

import comp1110.ass2.copenhagen.utils.GameSettings;

import java.util.Arrays;
import java.util.Random;

public class Dice {
    private final String[] colorOptions = GameSettings.COLOR_SIX;
    private String[] colors;
    private final Random rand = new Random();

    /**
     * @author Jerry Yang
     */
    public Dice(){
        this.colors = new String[GameSettings.DICE_NUM];
        for(int i = 0; i < colors.length; i++){
            this.colors[i] = colorOptions[rand.nextInt(colorOptions.length)];
        }
    }

    public void getNextRandomColors(int index){
        this.colors[index] = colorOptions[rand.nextInt(colorOptions.length)];
    }

    /**
     * @author Jerry Yang
     */
    public String[] getNextRandomColors(){
        for(int i = 0; i < colors.length; i++){
            this.colors[i] = colorOptions[rand.nextInt(colorOptions.length)];
        }
        return colors;
    }

    public String getCurrentColors(int index){
        return colors[index];
    }

    /**
     * @author Jerry Yang
     */
    public String[] getCurrentColors(){
        return colors;
    }

    public void setColor(int index, String color){
        this.colors[index] = color;
    }

    /**
     * @author Jerry Yang
     */
    public void setColors(String[] colors){
        if (colors.length!=5){
        }
        else {
            this.colors = colors;
        }
    }
}
