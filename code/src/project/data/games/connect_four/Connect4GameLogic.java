package project.data.games.connect_four;

import project.data.games.AbstractBoard;
import project.data.games.IGameLogic;
import project.data.games.WinState;

public class Connect4GameLogic implements IGameLogic {

    private Connect4Board board;
    private String rulesPath;
    private ChipType chip;
    private WinState gameState;
   private  boolean isPlayer_1; // User id == initial currentPlayer()


    public Connect4GameLogic(Connect4Board board, String rulesPath,boolean isPlayer_1){
        this.board = board;
        this.rulesPath = rulesPath;
        this.isPlayer_1 = isPlayer_1;
    }

    public void startGame(){

        if(this.isPlayer_1){
            //TODO: ENABLE BOARD ACTIONS
        }else {
            //TODO: WAITING ON PLAYER ONE TO PLAY (MAYBE SPINNING ANIMATION WHILE WAITING)
        }


    }

    /***
     * Purpose: Updates UI with visual indication of invalid move.
     */
    public void showInvalidMove() {
        //TODO: enable invalid move ui in controller.
    }

    /**
     * Create board from string
     */
    public AbstractBoard toBoard() {
        return null;
    }

    /**
     * Send the current board (in string) to network.
     *
     * @param string String representation of the board
     * @return true if successful; false otherwise
     */
    public boolean sendToNet(String string) {
        return false;
    }

    /**
     * Check the current state of the game.
     *
     * @return WIN/LOSS/TIE/NONE for the player based on game state.
     */
    @Override
    public WinState getGameEndState() {
        return this.gameState;
    }

    /**
     * This method is used to play a turn.
     */
    @Override
    public void playTurn() {

    }


    /**
     *   Purpose: Updates board after a move has been made aka render
     *
     */

    public void updateBoard() {
    }

    /**
     *   Purpose: Updates board from an incoming board from the server.
     *
     */
    @Override
    public void receiveMove(AbstractBoard board) {
            this.board = (Connect4Board) board;
    }

    public Connect4Board getBoard(){

        return this.board;
    }
}
