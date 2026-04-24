package comp1110.ass2.copenhagen.utils;

import java.util.Map;

public class ConstantData {
    public static Map<String, String> colors = Map.ofEntries
            (
                    Map.entry("R", "Red"),
                    Map.entry("B", "Blue"),
                    Map.entry("P", "Purple"),
                    Map.entry("W", "White"),
                    Map.entry("G", "Green"),
                    Map.entry("Y", "Yellow"),
                    Map.entry("S", "Gray")
            );
    static int[][] l2 = new int[][]{{0, 0}, {0, 1}};
    static int[][] l3 = new int[][]{{0, 0, 0}, {0, 1, 2}};
    static int[][] a3 = new int[][]{{0, 1, 1}, {0, 0, 1}};
    static int[][] s1 = new int[][]{{0}, {0}};

    public static Map<String, int[][]> tiles = Map.ofEntries
            (       // Red
                    Map.entry("R2", l2),
                    Map.entry("R3", a3),
                    Map.entry("R4", new int[][]{{0, 0, 1, 1}, {0, 1, 0, 1}}), // x2
                    Map.entry("R5", new int[][]{{0, 1, 1, 2, 2}, {0, 0, 1, 0, 1}}),
                    // Blue
                    Map.entry("B2", l2),
                    Map.entry("B3", a3),
                    Map.entry("B4L", new int[][]{{0, 1, 1, 1}, {0, 0, 1, 2}}),
                    Map.entry("B4R", new int[][]{{0, 0, 0, 1}, {0, 1, 2, 0}}),
                    Map.entry("B5", new int[][]{{0, 1, 1, 1, 2}, {0, 0, 1, 2, 0}}),
                    // Purple
                    Map.entry("P2", l2),
                    Map.entry("P3", l3),
                    Map.entry("P4", new int[][]{{0, 0, 0, 0}, {0, 1, 2, 3}}), // x2
                    Map.entry("P5", new int[][]{{0, 1, 2, 3, 4}, {0, 0, 0, 0, 0}}),
                    // Green
                    Map.entry("G2", l2),
                    Map.entry("G3", l3), // TODO fix bug
                    Map.entry("G4L", new int[][]{{0, 1, 1, 1}, {1, 0, 1, 2}}),
                    Map.entry("G4R", new int[][]{{0, 0, 0, 1}, {0, 1, 2, 1}}),
                    Map.entry("G5", new int[][]{{0, 1, 1, 1, 2}, {1, 0, 1, 2, 1}}),
                    // Yellow
                    Map.entry("Y2", l2),
                    Map.entry("Y3", a3),
                    Map.entry("Y4L", new int[][]{{0, 0, 1, 1}, {0, 1, 1, 2}}),
                    Map.entry("Y4R", new int[][]{{0, 0, 1, 1}, {1, 2, 0, 1}}),
                    Map.entry("Y5", new int[][]{{0, 0, 1, 2, 2}, {0, 1, 1, 1, 2}}),
                    // Special tiles ("S" -> Colour.GRAY)
                    Map.entry("S1X", s1), // [X] fixed
                    Map.entry("S1O", s1), // [O] fixed - bonus
                    Map.entry("R1",new int[][]{{0},{0}})
            );

    public static Map<String, int[][]> abilitySheet = Map.ofEntries(
            //array[0] = positions of star
            //array[1] = positions of bonus
            //array[2] = positions of plus 2(also the max index of array)
            Map.entry("Red",new int[][]{{0,1,3,5,6,7},{2,4},{10}}),
            Map.entry("Blue",new int[][]{{1,3,5},{0,4},{8}}),
            Map.entry("Purple",new int[][]{{2,4,6},{0,3},{8}}),
            Map.entry("Green",new int[][]{{3,6,7},{0,4},{8}}),
            Map.entry("Yellow",new int[][]{{2,5,6},{0,3},{8}})
    );

    public static String[] abilitySheetColor = {"Red", "Blue", "Purple", "Green", "Yellow"};

    public static int[] POSITION_COAT_ROW = {1,3,5};
    public static int[] POSITION_COAT_COL = {1,3};
}
