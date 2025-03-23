package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeMiniBoardTest {
    private TicTacToeBoard board;

    private TicTacToeMiniBoard miniboard0; // ETC.

    @BeforeEach
    void BeforeEach() {
        board = new TicTacToeBoard();
        miniboard0 = board.getMini(Position.TOPLEFT); // etc.
    }

    @Test
    void TestTTTMiniBoardInitialization() {

    }


    @Test
    void TestTTTMiniBoardValidMove() {
    }



    @Test
    void TestTTTMiniBoardInvalidMove() {

    }

    @Test
    void TestTTTMiniBoardValidTurn() {

    }

    @Test
    void TestTTTMiniBoardAllEmptyIndices() {
        // getEmptyIndices
    }


    @Test
    void TestTTTMiniBoardSomeEmptyIndices() {
        // getEmptyIndices
    }



    @Test
    void TestTTTMiniBoardNoEmptyIndices() {
        // getEmptyIndices
    }


    @Test
    void TestTTTMiniBoardNoWinner() {
        // getWinner
        // getState
    }




    @Test
    void TestTTTMiniBoardYesWinner() {
        // getWinner
        // getState
    }


    @Test
    void TestTTTMiniBoardTieWinner() {
            // getWinner
            // getState
    }



    @Test
    void TestTTTMiniBoardFull() {

    }

    @Test
    void TestTTTMiniBoardNotFull() {

    }

    @Test
    void TestTTTMiniBoardPlacePieceValid() {
    }

    @Test
    void TestTTTMiniBoardPlacePieceInvalid() {
    }
}