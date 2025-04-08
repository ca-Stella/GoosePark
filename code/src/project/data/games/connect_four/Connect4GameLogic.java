package project.data.games.connect_four;

import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import project.data.games.AbstractBoard;
import project.data.games.IGameLogic;
import project.data.games.WinState;

import javax.print.attribute.standard.PresentationDirection;

public class Connect4GameLogic implements IGameLogic {

    private Connect4Board board;
    private String rulesPath;
    private ChipType chip;
    private WinState gameState;
    private final int WIN = 4;
   private  boolean isPlayer_1; // User id == initial currentPlayer()




    public Connect4GameLogic(boolean isPlayer_1){
        this.board = new Connect4Board();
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
     * This method is used to check for win on the entire board
     * @return returns true if there is a win for the player, else returns false.
     */
    public ChipType checkWin() {
        //gets the board for easier iteration through it
        Connect4Tile[][] grid = board.getBoard();
        for (int i = 0; i < board.getBoardSize(); i++) {            //iterates through all the rows
            for (int j = 0; j < board.getBoardSize(); j++) {        //iterates through each chip
                if (grid[i][j].getPlayer() != null) {               //if the player is not null, then it checks for win
                    Boolean player = grid[i][j].getPlayer();        //gets the boolean as it represents player or opponent
                    if (player && checkWin(player, grid)){          //if it is the player, and it is a win for the player
                        if (checkWin(false, grid)){          //checks if the opp wins too for a special case.
                            this.gameState = WinState.TIE;          //makes the game a tie if both the players and opp won
                            return ChipType.NONE;                   //returns ChipType None as both of them won.
                        }
                        this.gameState = WinState.WIN;          //makes the gameState Win as only the player won
                        return ChipType.GREEN;                  //returns the ChipType Green.
                    }
                    else if (checkWin(player, grid)){           //else, we are checking for a win for the opponent only
                        this.gameState = WinState.LOSE;         //if the opp won, makes the gameState Lose and
                        return ChipType.RED;                    //returns ChipType Red.
                    }
                }
            }
        }
        for (int i = 0; i < board.getBoardSize(); i++) {        //if no one won, checks if the board is full
            if (!board.isColumnFull(i)){                        //if even one of the column is not full
                this.gameState = WinState.NONE;                 //makes the gameState None
                return ChipType.NONE;                           //returns ChipType None as no one as won yet
            }
        }
        this.gameState = WinState.TIE;                          //else if all the columns are full, returns a tie
        return ChipType.NONE;                                   //returns the chip type none
    }

    /**
     * This method is used to check for a win on each tile.
     * @param player is the boolean that represents if we are checking for the player or not.
     * @param grid is the map
     * @return true if the player won or not.
     */
    private boolean checkWin(boolean player, Connect4Tile[][] grid){
        for (int i = 0; i < board.getBoardSize(); i++) {
            for (int j = 0; j < board.getBoardSize(); j++) {
                int connect = 0;                            //sets connect as 0
                int row = i;                                //sets a new variable row that is i, used for checking
                int column = j;                             //sets a new variable column that is j, used for checking

                //This is a while loop for checking the \ diagonal so rows are -- and column is ++.
                //The first iteration will always run as row and column are i and j which are from the if condition.
                //Adds 1 to the connect to see how many of them are in a row.
                //If connect == 4, 4 has been connected so returns true.
                //row-- and column++ so checks for the appropriate line.

                while (isValidMove(row, column) && grid[row][column].getPlayer() != null && grid[row][column].getPlayer() == player){
                    connect++;
                    if (connect == 4){
                        return true;
                    }
                    row--;
                    column++;
                }

                //This resets the values.

                connect = 0;
                row = i;
                column = j;

                //This checks for the / diagonal.
                //Same logic as above but its row++ and column++.
                //Exits if connect is 4.

                while (isValidMove(row, column) && grid[row][column].getPlayer() != null && grid[row][column].getPlayer() == player){
                    connect++;
                    if (connect == 4){
                        return true;
                    }
                    row++;
                    column++;
                }

                //This resets the values for more checking

                connect = 0;
                row = i;
                column = j;

                //This while loop checks for win in a column.
                //It only adds to the rows, so it checks for the same column down the rows.
                //If there are 4 in a row in a column (heh), it returns true.

                while (isValidMove(row, column) && grid[row][column].getPlayer() != null  && grid[row][column].getPlayer() == player){
                    connect++;
                    if (connect == 4){
                        return true;
                    }
                    row++;
                }

                //This resets connect and row, not column as it checked for te same column

                connect = 0;
                row = i;

                //This while loop checks for win in a row by going down the columns.
                //Same logic and exit conditions.

                while (isValidMove(row, column) && grid[row][column].getPlayer() != null  && grid[row][column].getPlayer() == player){
                    connect++;
                    if (connect == 4){
                        return true;
                    }
                    column++;
                }
            }
        }
        return false;
    }

    /**
     * This method checks if a move is valid.
     * @param row is the row to check for.
     * @param col is the column to check for.
     * @return returns true if the move is valid, else returns false.
     */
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

    public void testGetImgView_and_gridpane(ImageView iv, GridPane gp){



    }
}
