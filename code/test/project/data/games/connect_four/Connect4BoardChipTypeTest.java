package project.data.games.connect_four;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Connect4BoardChipTypeTest {

    private static ChipType green = ChipType.GREEN;
    private static ChipType red = ChipType.RED;
    private static ChipType none = ChipType.NONE;
    private static ChipType gravity = ChipType.GRAVITY;
    private static ChipType hollow = ChipType.HOLLOW;
    private static ChipType bomb = ChipType.BOMB;

    @Test
    void testIsSpecial1(){
        assertTrue(bomb.isSpecial());
    }

    @Test
    void testIsSpecial2(){
        assertTrue(gravity.isSpecial());
    }

    @Test
    void testIsSpecial3(){
        assertFalse(green.isSpecial());
    }

    @Test
    void testIsRegualr1(){
        assertTrue(red.isRegular());
    }

    @Test
    void testIsRegualr2(){
        assertTrue(green.isRegular());
    }

    @Test
    void testIsRegualr3(){
        assertFalse(hollow.isRegular());
    }

    @Test
    void testIsEmpty1(){
        assertTrue(none.isEmpty());
    }

    @Test
    void testIsEmpty2(){
        assertFalse(green.isEmpty());
    }

}
