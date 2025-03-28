package project.data.games;

/**
 * This interface will be extended by all the games as this contains the common methods
 * that will be uniquely executed by all the games.
 */

public interface IGameLogic {

    /**
     * Check the current state of the game.
     *
     * @return WIN/LOSS/TIE/NONE for the player based on game state.
     */
    WinState getGameEndState();

    /**
     * This method is used to play a turn.
     */
    void playTurn();


    void receiveMove(AbstractBoard board);
}