package comp1110.ass2.copenhagen.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

class UtilsTest {
    /**
     * This is to test the maximum number in an array
     * Case1: {1,2,3,4,5,6,7,8,9,10}->10
     * Case2: {5,1,2,5,7,1,2,3,11}->11
     * Case3: {5,9,-10,222,1}-222
     */
    @Test
    void maxNum(){
        Assertions.assertEquals(Utils.maxNum(new int[]{1,2,3,4,5,6,7,8,9,10}), 10);
        Assertions.assertEquals(Utils.maxNum(new int[]{5,1,2,5,7,1,2,3,11}), 11);
        Assertions.assertEquals(Utils.maxNum(new int[]{5,9,-10,222,1}), 222);
    }


    /**
     * This is to test the rotate function
     * Case1: Y3->{{0, 1, 1}, {0, 0, 1}} Rotation: PI/2(clockwise) After rotation->{{0, 0, 1}, {1, 0, 0}}
     * Case2: Y3->{{0, 1, 1}, {0, 0, 1}} Rotation: PI(clockwise) After rotation->{{1, 0, 0}, {1, 1, 0}}
     * Case3: Y3->{{0, 1, 1}, {0, 0, 1}} Rotation: 3PI/2(clockwise) After rotation->{{1, 1, 0}, {0, 1, 1}}
     * Case4: Y4L->{{0, 0, 1, 1}, {0, 1, 1, 2}} Rotation: PI/2 After rotation->{{1, 2, 0,1}, {1, 1, 0,0}}
     */
    @Test
    void rotate(){
        int[][] rotate1 = Utils.rotate(ConstantData.tiles.get("Y3"),1);
        int[][] rotate2 = Utils.rotate(ConstantData.tiles.get("Y3"),2);
        int[][] rotate3 = Utils.rotate(ConstantData.tiles.get("Y3"),3);
        int[][] rotate4 = Utils.rotate(ConstantData.tiles.get("Y4R"),1);
        Assertions.assertTrue(Arrays.deepEquals(rotate1,new int[][]{{0, 0, 1}, {1, 0, 0}}));
        Assertions.assertTrue(Arrays.deepEquals(rotate2,new int[][]{{1, 0, 0}, {1, 1, 0}}));
        Assertions.assertTrue(Arrays.deepEquals(rotate3,new int[][]{{1, 1, 0}, {0, 1, 1}}));
        Assertions.assertTrue(Arrays.deepEquals(rotate4,new int[][]{{1, 2, 0,1}, {1, 1, 0,0}}));
    }
}