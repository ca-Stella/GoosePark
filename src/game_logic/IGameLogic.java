package game_logic;

/**
 * This interface will be extended by all the games as this contains the common methods
 * that will be uniquely executed by all the games.
 */

public interface IGameLogic {

    /**
     * This method sees if the move made by a player is invalid or not.
     * @return true if the move valid, else returns false.
     */
    public boolean showInvalidMove();

    /**
     * This method checks for win for all the games.
     * @return true if the game results a win for any of the player, else returns false.
     */
    private boolean checkWin();

    /**
     *This method checks for draws for all the games.
     * @return true if the game results in a draw between both the players, else returns false.
     */
    private boolean checkDraw();

    /**
     * This method is used to update the player's board after a move has been made by either of the players.
     */
    public void updateBoard();

    /**
     * This method is responsible for receiving the moves of the opponent.
     * @param board is the board after a move has been by the opponent.
     *              This is useful as making a move doesn't necessarily mean they ended their turn
     *              as they could use a "power-up" to manipulate the board in some way too. Just something
     *              we might execute.
     */
    public void receiveMove(AbstractBoard board);
}