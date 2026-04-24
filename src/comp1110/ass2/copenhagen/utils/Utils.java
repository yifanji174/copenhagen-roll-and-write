package comp1110.ass2.copenhagen.utils;

public class Utils {

    /**
     * @author Jerry Yang
     */
    public static int maxNum(int[] numbers){
        int max = numbers[0];
        for(int i = 1; i < numbers.length; i++){
            if(numbers[i] > max){
                max = numbers[i];
            }
        }
        return max;
    }

    /**
     * @author Jerry Yang
     */
    public static int[][] rotate(int[][] coordinates,int rotation){
        int[][] coordinatesNew = new int[coordinates.length][coordinates[0].length];
        for(int i = 0; i < coordinates.length; i++){
            for(int j = 0; j < coordinates[0].length; j++){
                coordinatesNew[i][j] = coordinates[i][j];
            }
        }
        for(int i =0; i <rotation; i++){
            int maxX = Utils.maxNum(coordinatesNew[0]);
            for(int j =0; j < coordinatesNew[0].length; j++){
                int temp = coordinatesNew[0][j];
                coordinatesNew[0][j] = coordinatesNew[1][j];
                coordinatesNew[1][j] = -temp+maxX;
            }
        }
        return coordinatesNew;
    }
}
