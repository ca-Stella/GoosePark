package project.data.games.tictactoe;

import project.data.games.AbstractBoard;

import java.util.ArrayList;
import java.util.HashMap;
import project.data.games.tictactoe.PieceType;

/**
 * TicTacToeMiniBoard
 *
 * This class represents the whole main tic-tac-toe board, made up of 3x3 mini boards.
 *
 * @author Dhruv Keshwala, Sean de Koning, Stella Heo
 */

public class TicTacToeBoard extends AbstractBoard {
    private ArrayList<Position> validMiniBoards = new ArrayList<>();

    private ArrayList<ArrayList<TicTacToeMiniBoard>> board = new ArrayList<>();

    private HashMap<Position, Position> miniIdToPos;


    public TicTacToeBoard() {

        /**
         * This is done as in the beginning, all the valid boards are valid.
         */
        validMiniBoards.add(Position.TOPLEFT);
        validMiniBoards.add(Position.TOP);
        validMiniBoards.add(Position.TOPRIGHT);
        validMiniBoards.add(Position.MIDLEFT);
        validMiniBoards.add(Position.MID);
        validMiniBoards.add(Position.MIDRIGHT);
        validMiniBoards.add(Position.BOTLEFT);
        validMiniBoards.add(Position.BOT);
        validMiniBoards.add(Position.BOTRIGHT);

        for (int i = 0; i < 3; i++) {         //TODO this is needed right? we didn't have it and to me if felt like this
            ArrayList<TicTacToeMiniBoard> row = new ArrayList<>();  //TODO is basic so maybe it is implemented somewhere else
            for (int j = 0; j < 3; j++) {
                row.add(new TicTacToeMiniBoard());
            }
            board.add(row);
        }

    }

    /**
     * This method is used to check if the move made is valid or not.
     *
     * @param boardPos Position of miniboard within the big board
     * @param miniPos Position of tile wihtin the miniboard
     *
     * @return true if the move is valid, else return is false.
     */
    protected boolean isValidMove(Position boardPos, Position miniPos){
        return board.get(boardPos.getRow()).get(boardPos.getCol()).isValidMove(miniPos);
    }


    /**
     * Swaps two minis when a miniboard has been taken by a player.
     *
     * @param first Position of the first miniboard.
     * @param second Position of the other miniboard.
     */
    public void swapMinis(Position first, Position second) {
        TicTacToeMiniBoard board1 = board.get(first.getRow()).get(first.getCol());
        board.get(first.getRow()).set(first.getCol(), board.get(second.getRow()).get(second.getCol()));
        board.get(second.getRow()).set(second.getCol(), board1);

        miniIdToPos.put(first, second);
        miniIdToPos.put(second, first);
    }


    /**
     * Set validMiniBoards to the currently valid mini boards' positions that player can select from.
     *
     * @param positions ArrayList of valid mini boards' positions that the player can choose from.
     */
    public void setValidMinis(ArrayList<Position> positions) {
        validMiniBoards = positions;
    }

    /**
     * Get currently valid mini boards. Checks which mini boards are valid when called.
     *
     * @return ArrayList of valid mini boards' positions that the player can choose from.
     */
    public ArrayList<Position> getValidMinis() {
//        return this.validMiniBoards;
        ArrayList<Position> tmp =  new ArrayList<>();
        tmp.add(Position.TOPLEFT);
        tmp.add(Position.TOP);
        return tmp;
    }

    /**
     * This method is used to get the list of all valid mini boards at any time.
     * @return returns an arraylist of positions of the mini boards which are not full.
     */
    public ArrayList<Position> makeValidMini(){
        ArrayList<Position> valid = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            Position pos = Position.indToPos(i);
            if (!board.get(pos.getRow()).get(pos.getCol()).getIsFull()){
                valid.add(pos);
            }
        }
        return valid;
    }
    
    public PieceType checkWin(){
        /**
         * This for loop checks for all the rows and columns for win
         */
        for (int i = 0; i < 3; i++) {
            if (board.get(i).get(0).getWinner() == board.get(i).get(1).getWinner() && board.get(i).get(1).getWinner() == board.get(i).get(2).getWinner()) {
                return board.get(i).get(0).getWinner();
            }
            if (board.get(0).get(i).getWinner() == board.get(1).get(i).getWinner() && board.get(1).get(i).getWinner() == board.get(2).get(i).getWinner()) {
                return board.get(0).get(i).getWinner();
            }
        }
        /**
         * This checks for the diagonals
         */
        if (board.get(0).get(0).getWinner() == board.get(1).get(1).getWinner() && board.get(1).get(1).getWinner() == board.get(2).get(2).getWinner()) {
            return board.get(1).get(1).getWinner();
        }
        else if (board.get(2).get(0).getWinner() == board.get(1).get(1).getWinner() && board.get(1).get(1).getWinner() == board.get(0).get(2).getWinner()){
            return board.get(1).get(1).getWinner();
        }
        /**
         * If there are no wins for both the pieceType, returns null
         */
        return null;
    }


    /**
     * Gets the mini board at a specific position within the tic-tac-toe board.
     *
     * @param position Position of miniboard (within the board) that we want
     */
    public TicTacToeMiniBoard getMini(Position position) {
        return this.board.get(position.getCol()).get(position.getRow());
    }

}
