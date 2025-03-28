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
        tile = new Connect4Tile(chip_red,chip_yellow,tile_img,ChipType.RED);
    }

    @AfterEach
    public void tearDown() {
        tile = null;
    }

    @Test
    public void testUpdateBoard(){
        tile.updateBoard(ChipType.YELLOW);
        assertEquals(ChipType.YELLOW, tile.getChip());
    }

    @Test
    public void testIsEmpty(){
        assertFalse(tile.isEmpty());
    }

    @Test
    public void testGetChip(){
        assertEquals(ChipType.RED, tile.getChip());
    }


}
