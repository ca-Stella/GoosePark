package project.data.games.connect_four;
import javafx.scene.image.Image;
import org.junit.jupiter.api.*;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;


public class Connect4TileTest {

    static Connect4Tile tile;
    @BeforeAll

    public static void setUp() {
        Image chip_red = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/chip_red.png")));
        Image chip_yellow = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/chip_yellow.png")));
        Image tile_img = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/tile.png")));
        tile = new Connect4Tile(0,0,null,null,tile_img);
    }

    @AfterEach
    public void tearDown() {
        tile = null;
    }

    @Test
    void testSetChip1(){
        tile.setChip(ChipType.GREEN, true);
        assertEquals(tile.getChip(), ChipType.GREEN);
        assertTrue(tile.getPlayer());
    }

    @Test
    void testSetChip2(){
        tile.setChip(ChipType.BOMB, true);
        assertEquals(tile.getChip(), ChipType.BOMB);
        assertTrue(tile.getPlayer());
    }

    @Test
    public void testUpdateBoard(){
        tile.setChip(ChipType.GREEN, true);
        assertEquals(ChipType.GREEN, tile.getChip());
    }

    @Test
    public void testIsEmpty(){
        assertTrue(tile.isEmpty());
    }

    @Test
    void testGetChip1(){
        tile.setChip(ChipType.GREEN, true);
        assertEquals(ChipType.GREEN, tile.getChip());
    }

    @Test
    void testGetChip2(){
        tile.setChip(ChipType.RED, false);
        assertEquals(tile.getChip(), ChipType.RED);
    }

    @Test
    void testGetPlayer1(){
        tile.setChip(ChipType.GREEN, true);
        assertTrue(tile.getPlayer());
    }

    @Test
    void testToString(){
        String chip = "[0,0,NONE]";
        assertEquals(tile.toString(), chip);
    }

}
