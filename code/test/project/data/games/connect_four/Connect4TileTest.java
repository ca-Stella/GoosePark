package project.data.games.connect_four;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


public class Connect4TileTest {

    static Connect4Tile tile = new Connect4Tile();
    @BeforeAll
    public static void setUp() {
        tile = new Connect4Tile();
    }

    @AfterEach
    public void tearDown() {
        tile = null;
    }

    @Test
    public void testUpdateBoard(){
        tile.updateBoard(ChipType.BLUE);
        assertEquals(ChipType.BLUE, tile.getChip());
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
