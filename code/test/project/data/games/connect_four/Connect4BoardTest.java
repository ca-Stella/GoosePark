package project.data.games.connect_four;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;



public class Connect4BoardTest {

    private Connect4Board board;

    @BeforeEach
    public void setUp(){
        //board = new Connect4Board();
    }

    @AfterEach
    public void tearDown(){
        board = null;
    }

    @Test
    public void testDropPiecePlacement(){
        board.dropPiece(0, ChipType.RED);
    }

    @Test
    public void testIsColumnFull(){
        assertFalse(board.isColumnFull(7));
    }

    @Test
    public void testISValidMoveOnEmptyColumn(){
        assertTrue(board.isValidMove());
    }

    @Test
    public void testSetGravity(){
    }
}
