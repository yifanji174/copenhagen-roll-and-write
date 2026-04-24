package comp1110.ass2.copenhagen.model;

import comp1110.ass2.copenhagen.utils.ConstantData;
import comp1110.ass2.copenhagen.utils.Utils;

import java.util.ArrayList;
import java.util.Arrays;


public class FacadeSheet {
    public Cube[][] axios;

    public FacadeSheet() {
        this.axios = new Cube[5][9];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 9; j++) {
                this.axios[i][j] = new Cube(i,j,null,false,false);
            }
        }
    }

    /**
     * @author Jerry Yang
     */
    public boolean placeTile(int x, int y, Tile tile, boolean noXFlag){
        int[][] coordinates = Utils.rotate(ConstantData.tiles.get(tile.getName()),tile.getRotation());
        boolean flagBeneath = false;
        //check if every cube is unoccupied
        for(int i =0; i < coordinates[0].length; i++){
            int xOnGrid = coordinates[0][i]+x;
            int yOnGrid = coordinates[1][i]+y;
            if (axios[xOnGrid][yOnGrid].isOccupied()){
                return false;
            }
        }
        //check if there is cube beneath
        for(int i =0; i < coordinates[0].length; i++){
            int xOnGrid = coordinates[0][i]+x;
            int yOnGrid = coordinates[1][i]+y;
            if(yOnGrid == 0){
                flagBeneath = true;
                break;
            }
            else {
                if(axios[xOnGrid][yOnGrid-1].isOccupied()&&axios[xOnGrid][yOnGrid-1].isWindows()){
                    flagBeneath = true;
                    break;
                }
            }
        }
        if(flagBeneath){
            if(noXFlag){
                // Get the boolean array from tile.getWindows()
                boolean[] windows = tile.getWindows();
                // Set all elements of the array to true
                Arrays.fill(windows, true);

                tile.setWindows(windows);
            }
            for(int i =0; i < coordinates[0].length; i++){
                System.out.println(noXFlag);
                int xOnGrid = coordinates[0][i]+x;
                int yOnGrid = coordinates[1][i]+y;
                axios[xOnGrid][yOnGrid].setOccupied(true);
                axios[xOnGrid][yOnGrid].setColor(ConstantData.colors.get(tile.getName().charAt(0)+""));
                axios[xOnGrid][yOnGrid].setWindows(tile.getWindows()[i]);
            }
            return true;
        }
        else {
            return false;
        }

    }

    /**
     * To get completed columns and rows
     * @param coordinates the coordinates of a tile
     * @param x x axios where the tile is placed
     * @param y y axios where the tile is placed
     * @return
     */
    public int[][] getCompletedRowsAndColumns(int[][] coordinates,int x,int y) {
        ArrayList<Integer> xs = new ArrayList<>();
        ArrayList<Integer> ys = new ArrayList<>();
        ArrayList<Integer> rows = new ArrayList<>();
        ArrayList<Integer> columns = new ArrayList<>();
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
            boolean flag = true;
            for (int tempY = 0;tempY< 9;tempY++){
                if (!axios[tempX][tempY].isOccupied()){
                    flag = false;
                    break;
                }

            }
            if (flag){
                columns.add(tempX);
            }
        }
        for(Integer tempY:ys){
            boolean flag = true;
            for (int tempX = 0;tempX< 5;tempX++){
                if (!axios[tempX][tempY].isOccupied()){
                    flag = false;
                    break;
                }

            }
            if (flag){
                rows.add(tempY);
            }
        }
        int[][] result = new int[2][];
        result[0] = rows.stream().mapToInt(i->i).toArray();
        result[1] = columns.stream().mapToInt(i->i).toArray();
        return result;
    }



}
