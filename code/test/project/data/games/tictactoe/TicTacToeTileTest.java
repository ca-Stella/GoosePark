package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeTileTest {
    private final ArrayList<ArrayList<TicTacToeTile>> miniBoard = new ArrayList<>();

    @BeforeEach
    void makeBoard() {
        for (int i = 0; i < 3; i++) {
            ArrayList<TicTacToeTile> row = new ArrayList<>();
            for (int j = 0; j < 3; j++) {
                row.add(new TicTacToeTile());
            }
            miniBoard.add(row);
        }
    }

    @Test
    void testTTTTileIsTakenTaken() {
        miniBoard.get(1).get(1).setTaker(PieceType.X);
        assertTrue(miniBoard.get(1).get(1).isTaken());
    }

    @Test
    void testTTTTileIsTakenNotTaken() {
        assertFalse(miniBoard.get(1).get(1).isTaken());
    }

    @Test
    void testTTTTileGetTakerTaker() {
        miniBoard.get(2).get(2).setTaker(PieceType.X);
        assertEquals(miniBoard.get(2).get(2).getTaker(), PieceType.X);
    }
    @Test
    void testTTTTileGetTakerNoTaker() {
        assertNull(miniBoard.get(1).getFirst().getTaker());
    }

    @Test
    void testTTTTileSetTaker() {
        miniBoard.get(1).get(2).setTaker(PieceType.X);
        assertTrue(miniBoard.get(1).get(2).isTaken());
    }

    @Test
    void testTTTTileClear(){
        miniBoard.getFirst().get(2).setTaker(PieceType.X);
        assertTrue(miniBoard.getFirst().get(2).isTaken());
        miniBoard.getFirst().get(2).clear();
        assertFalse(miniBoard.getFirst().get(2).isTaken());
    }
}