package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeGameLogicTest {
    private TicTacToeGameLogic game;

    @BeforeEach
    void BeforeEach() {
        game = new TicTacToeGameLogic();
    }

    @Test
    void  testTTTGameLogicCheckGameEndOngoingGame() {
    }

    @Test
    void  testTTTGameLogicCheckGameEndWinningGame() {
    }


    @Test
    void  testTTTGameLogicCheckGameEndTiedGame() {
    }

    @Test
    void  testTTTGameLogicGetGameEndStateOngoing() {
    }


    @Test
    void  testTTTGameLogicGetGameEndStateWin() {
    }


    @Test
    void  testTTTGameLogicGetGameEndStateLoss() {
    }

    @Test
    void  testTTTGameLogicGetGameEndStateTie() {
    }

    @Test
    void  testTTTGameLogicUpdateBoardWithValidMove() {
        //TODO IDK
    }

    @Test
    void  testTTTGameLogicUpdateBoardWithInvalidMove() {
        //TODO IDK
    }

    @Test
    void  testTTTGameLogicIsValidMoveValid() {
    }

    @Test
    void  testTTTGameLogicIsValidMoveInvalid_reason1icantthinkof() {
        // TODO CHANGE NAME WITH VALID REASON FOR INVALID
    }

    @Test
    void  testTTTGameLogicIsValidMoveInvalid_reason2icantthinkof() {
        // TODO CHANGE NAME WITH VALID REASON FOR INVALID #2
    }

    @Test
    void  testTTTGameLogicPlayTurnValidOwnMove() {
    }

    @Test
    void  testTTTGameLogicPlayTurnValidOpponentMove() {
    }

    @Test
    void  testTTTGameLogicPlayTurnInvalid() {
    }
}