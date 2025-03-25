package project.data.games;

/**
 * This interface will be extended by all the games as this contains the common methods
 * that will be uniquely executed by all the games.
 *
 * GameLogic's must also implement Observer and have a method for update(Object object)
 */

public interface IGameLogic {

    /**
     * This method checks for win for all the games.
     *
     * @return true if the game results a win for any of the player, else returns false.
     */
    boolean checkGameEnd();

    /**
     * Check the current state of the game.
     *
     * @return WIN/LOSS/TIE/NONE for the player based on game state.
     */
    WinState getGameEndState();

}