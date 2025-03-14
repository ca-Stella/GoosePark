package game_logic;

/**
 * This class is used to make the actual workings of the game.
 */

public class TicTacToeGameLogic implements IGameLogic {

    private TicTacToeBoard board;
    private String rulespath;

    /**
     * This method sees if the move made by a player is invalid or not.
     *
     * @return true if the move valid, else returns false.
     */
    @Override
    public boolean showInvalidMove() {
        return false;
    }

    /**
     * This method is used to update the player's board after a move has been made by either of the players.
     */
    @Override
    public void updateBoard() {
        //TODO CODE IMPLEMENTATION
    }

    /**
     * This method is responsible for receiving the moves of the opponent.
     *
     * @param board is the board after a move has been by the opponent.
     *              This is useful as making a move doesn't necessarily mean they ended their turn
     *              as they could use a "power-up" to manipulate the board in some way too. Just something
     *              we might execute.
     */
    @Override
    public void receiveMove(AbstractBoard board) {
        //TODO CODE IMPLEMENTATION
    }
}
