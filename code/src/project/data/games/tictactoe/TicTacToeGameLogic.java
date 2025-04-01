package project.data.games.tictactoe;



/**
 * TicTacToeGameLogic
 *
 * This class holds the main functionality of tic-tac-toe game, including the board.
 *
 * @author Dhruv Keshwala, Sean de Koning, Stella Heo
 */

import com.almasb.fxgl.core.collection.Array;
import project.data.games.IGameLogic;
import project.data.games.WinState;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;


public class TicTacToeGameLogic implements IGameLogic {

    private final PieceType player;
    private String rulesPath;
    private TicTacToeBoard board;


    public TicTacToeGameLogic(PieceType player) {
        this.board = new TicTacToeBoard();
        this.player = player;
    }

    /**
     * This method checks for win for all the games.
     *
     * @return true if the game results a win for any of the player, else returns false.
     */
    public boolean checkGameEnd() {
        if (board.makeValidMini().isEmpty()){
            return true;
        }
        return board.checkWin() != null;
    }

    /**
     * Check the current state of the game.
     *
     * @return WIN/LOSS/TIE/NONE for the player based on game state.
     */
    @Override
    public WinState getGameEndState() {
        if (checkGameEnd()) {       //only true when the board is full, or when checkWin returns a piece type
            PieceType pieceType = board.checkWin();
            if (pieceType != null && pieceType != player){    //if player won
                return WinState.LOSE;        //returns win
            }
            else if (pieceType == player){   //else if win is not null or player
                return WinState.WIN;       //returns lose
            }
            return WinState.TIE;        //else returns null because board is full
        }
        else {
            return WinState.NONE;       //else returns NONE because game is on going.
        }
    }

    /**
     * This method is used to update the player's board after a move has been made by either of the players.
     *
     * @param move MoveInfo of the move made.
     */
    public void updateBoard(TicTacToeMoveInfo move) {
        // This gets all necessary information out of MoveInfo
        Position miniBoardPos = move.getBoardIndex();
        Position buttonPos = move.getMiniBoardIndex();
        PieceType pieceType = move.getPiece();
        Position board1Id = move.getBoard1();
        Position board2Id = move.getBoard2();

        ArrayList<Position> validMinis = board.getValidMinis();     //TODO added this condition for tests

        //if the position to put board is not in validMini, it does not update board.
        if (!validMinis.contains(miniBoardPos)){
            return;
        }

        // This places the piece on the miniBoard
        board.getMini(miniBoardPos).placePiece(buttonPos, pieceType);

//        // This sees that if the position of boards to be swapped are different.
//        // If they are, it does the swap, else it ignores the swap.
//        if (board1Id != board2Id){                    //if the positions of board to be swapped are different
//            board.swapMinis(board1Id, board2Id);      //board swaps them
//        }

        /*
         * This gets the appropriate valid Mini.
         * If the board to go to is full, then it allows the player to place the piece anywhere.
         * Else, it goes to that one board as there is a place where a piece can be placed.
         */
        TicTacToeMiniBoard goToBoard = board.getMiniByPos(buttonPos);
        ArrayList<Position> validMini = new ArrayList<>();          //initialises the array for validMini
        if (goToBoard.getIsFull()){                                 //checks if the board to go to is full
            for (int i = 0; i < 3; i++) {                           //if it is, checks for all the boards
                for (int j = 0; j < 3; j++) {
                    int ind = (i*3) + j;                            //gets the index which will be from 0 to 8
                    Position pos = Position.indToPos(ind);          //the index is used to be converted to Position

                    if (!board.getMini(pos).getIsFull() && pos != miniBoardPos){           //if the board on the position is not full
                        validMini.add(pos);                         //adds it to valid mini
                    }

                }
            }
            board.setValidMinis(validMini);  //sets the valid mini to the positions of all the non-full boards
        }
        else {

            validMini.add(buttonPos);                   //else, if the board to go to is not full
            board.setValidMinis(validMini);             //just goes to that one board
        }



    }

    /**
     * This method is used to check if a move is valid.
     * @param pos is the position to check for the valid move.
     * @param miniBoard is the board that the position is checked on.
     * @return true if it is a valid move, else return false.
     */
    public boolean isValidMove(Position pos, TicTacToeMiniBoard miniBoard){
        return miniBoard.isValidMove(pos);
    }

    /**
     * Update timer, etc. that we might add
     */
    public void playTurn(){
        //TODO EDIT COMMENT when decided what we are going to do
    }


    /**
     * Gets a random mini board after a mini board is won to swap with.
     * Uses getRandMiniIndex to get a value between 0-8, checks it is not the index of the board
     * that we are swapping with.
     *
     * @param pos Position of a pre-selected mini board that is to be swapped with.
     * @return Position of the randomly selected mini board.
     */
    public Position getRandMiniPosition(Position pos) {
        int r = getRandMiniIndex();

        while (r == pos.getInd()) {
            r = getRandMiniIndex();
        }
        return Position.indToPos(r);
    }

    /**
     * Gets random integer in the range of 0-8.
     *
     * @return Position corresponding to a random integer from 0-8.
     */
    private int getRandMiniIndex() {
        Random random = new Random();
        return random.nextInt(0,9);
    }

    /**
     * This method is used to simulate if a move on the board will win.
     * @param miniIdPos is the position of the mini board on the big board.
     * @param tilePos is the position of the tile on the mini board.
     * @param piece is the piece that will be placed on the tile.
     * @return returns true if the move done will win, else returns false.
     */
    public boolean willMiniWin(Position miniIdPos, Position tilePos, PieceType piece) {
        return board.getMini(miniIdPos).simulatePlacePiece(tilePos, piece);
    }

    /**
     * This method is used to get the board.
     * @return returns the board.
     */
    public TicTacToeBoard getBoard() {
        return this.board;
    }
}
