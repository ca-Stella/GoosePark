package project.data.games.connect_four;

import project.data.games.AbstractBoard;
import project.data.games.IGameLogic;
import project.data.games.WinState;

public class Connect4GameLogic implements IGameLogic {

    private Connect4Board board;
    private String rulesPath;
    private ChipType chip;
    private WinState gameState;
    private final int WIN = 4;


    public Connect4GameLogic(Connect4Board board, String rulesPath){
        this.board = board;
        this.rulesPath = rulesPath;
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
     * This method is used to check for win on the entire board
     * @return returns true if there is a win for the player, else returns false.
     */
    public boolean checkWin(){
        Connect4Tile[][] grid = board.getBoard();
        for (int i = 0; i < board.getBoardSize(); i++) {
            for (int j = 0; j < board.getBoardSize(); j++) {
                if (grid[i][j].getPlayer()){
                    int connect = 0;
                    int row = i;
                    int column = j;
                    while (isValidMove(row, column) && grid[row][column].getPlayer()){
                        connect++;
                        if (connect == 4){
                            return true;
                        }
                        row--;
                        column++;
                    }
                    connect = 0;
                    row = i;
                    column = j;
                    while (isValidMove(row, column) && grid[row][column].getPlayer()){
                        connect++;
                        if (connect == 4){
                            return true;
                        }
                        row++;
                        column++;
                    }
                    connect = 0;
                    row = i;
                    column = j;
                    while (isValidMove(row, column) && grid[row][column].getPlayer()){
                        connect++;
                        if (connect == 4){
                            return true;
                        }
                        row++;
                    }
                    connect = 0;
                    row = i;
                    while (isValidMove(row, column) && grid[row][column].getPlayer()){
                        connect++;
                        if (connect == 4){
                            return true;
                        }
                        column++;
                    }
                }
            }
        }
        return false;
    }

    private boolean isValidMove(int row, int col){
        return row >= 0 && row < 7 && col >= 0 && col < 7;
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
