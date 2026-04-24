package comp1110.ass2.copenhagen.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

class FacadeSheetTest {

    @Test
    void placeTile() {
        FacadeSheet facadeSheet = new FacadeSheet();
        Assertions.assertTrue(facadeSheet.placeTile(0,0,new Tile("B3",0,new boolean[]{true,true,true}), false));
        Assertions.assertFalse(facadeSheet.placeTile(0,4,new Tile("B3",0,new boolean[]{true,true,true}), false));
        Assertions.assertTrue(facadeSheet.placeTile(0,1,new Tile("B4L",2,new boolean[]{true,true,true,false}), false));
    }

    @Test
    void placeTileNoX() {
        FacadeSheet facadeSheet = new FacadeSheet();
        Assertions.assertTrue(facadeSheet.placeTile(0,0,new Tile("B3",0,new boolean[]{true,true,true}), true));
        Assertions.assertFalse(facadeSheet.placeTile(0,4,new Tile("B3",0,new boolean[]{true,true,true}), true));
        Assertions.assertTrue(facadeSheet.placeTile(0,1,new Tile("B4L",2,new boolean[]{true,true,true,false}), true));
    }

    /**
     * After placing tiles in facade sheet, test the completed rows and columns
     * Before the test, place B2 at (0,0),(0,2),(0,4),(0,6),(0,8)
     * The completed column should be 0
     */
    @Test void getCompletedRowsAndColumns(){
        FacadeSheet facadeSheet = new FacadeSheet();
        facadeSheet.placeTile(0,0,new Tile("B2",0,new boolean[]{true,true,true}), false);
        facadeSheet.placeTile(0,2,new Tile("B2",0,new boolean[]{true,true,true}), false);
        facadeSheet.placeTile(0,4,new Tile("B2",0,new boolean[]{true,true,true}), false);
        facadeSheet.placeTile(0,6,new Tile("B2",0,new boolean[]{true,true,true}), false);
        facadeSheet.placeTile(0,8,new Tile("B2",1,new boolean[]{true,true,true}), false);
        Assertions.assertTrue(Arrays.deepEquals(facadeSheet.getCompletedRowsAndColumns(new int[][]{{0}, {0}}, 0, 0), new int[][]{{}, {0}}));
    }
}