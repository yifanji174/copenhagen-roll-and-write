package comp1110.ass2.copenhagen.model;

import comp1110.ass2.copenhagen.utils.ConstantData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;


class PlayerTest {
    private Player player;

    @BeforeEach
    public void setUp() {
        player = new Player(1); // initial a player,id is 1
    }

    /**
     * test abilityTrackPlace method to make sure update ability track
     *
     * The initial condition is that the position of Red is 2 and Blue is 0.
     * First, abilityTrackPlace is called to increase Red's position by 2, and the expected result is that
     * Red's position should be 4, which is confirmed by an assertion.
     * Then, the method tests a case where the position exceeds the maximum index, calling abilityTrackPlace
     * to increase Red's position by 11. Since this exceeds the maximum value defined in the ability sheet,
     * the expected result is that Red's position will not exceed the maximum (in this case 11), which is
     * confirmed by an assertion.
     *
     **/
    @Test
    public void testAbilityTrackPlace() {
        assertTrue(player.abilityTrackPlace("Red", 2));
        assertEquals(4, player.getAbilitySheet()[0][0]);
        assertTrue(player.abilityTrackPlace("Red", 11));
        int maxIndex = ConstantData.abilitySheet.get("Red")[2][0];
        assertEquals(11, player.getAbilitySheet()[0][0]);
    }

    /**
     * Tests the getAbilitySheet method to ensure the correct ability sheet is returned.
     * First, it increases Red's position by 2, and the expected position for Red is 2.
     * Then, it checks if the returned ability sheet correctly reflects the ability status for each color.
     * The expected result is that Red occupies 4 squares, the next bonus position for Red is 4,
     * the next star position is 5, and the available stars for Red are 3.
     * Additionally, other colors (Blue, Purple, Green, Yellow) should have an initial position of 0.
     */

    @Test
    public void testGetAbilitySheet() {
        player.abilityTrackPlace("Red", 2); // position of red should be 2

        int[][] abilitySheet = player.getAbilitySheet();

        assertEquals(4, abilitySheet[0][0]); // four squares are occupied
        assertEquals(4, abilitySheet[0][1]); // test the next position of Red's bonus
        assertEquals(5, abilitySheet[0][2]); // test the next position of Red's star Red
        assertEquals(3, abilitySheet[0][4]); // test the available star of Red

        // check other colors' initial color
        assertEquals(0, abilitySheet[1][0]); // current X's position of Blue should be 0

        assertEquals(0, abilitySheet[2][0]); // current X's position of Purple should be 0

        assertEquals(0, abilitySheet[3][0]); // current X's position of Green should be 0

        assertEquals(0, abilitySheet[4][0]); // current X's position of Yellow should be  0

    }

}