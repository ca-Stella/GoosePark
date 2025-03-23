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

    /**
     * This method is used to update the player's board after a move has been made by either of the players.
     */
    void updateBoard();

    /**
     * This method is responsible for receiving the moves of the opponent.
     * @param board is the board after a move has been by the opponent.
     *              This is useful as making a move doesn't necessarily mean they ended their turn
     *              as they could use a "power-up" to manipulate the board in some way too. Just something
     *              we might execute.
     */
    void receiveMove(AbstractBoard board);


    /**
     * Shows player if the move made by a player is invalid.
     */
    void showInvalidMove();

    /**
     * Create string version of the board
     */
    @Override
    String toString();

    /**
     * Create board from string
     */
    AbstractBoard toBoard();

    /**
     * Send the current board (in string) to network.
     *
     * @param string String representation of the board
     * @return true if successful; false otherwise
     */
    boolean sendToNet(String string);
}