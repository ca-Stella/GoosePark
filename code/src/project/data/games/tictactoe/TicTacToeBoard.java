package project.data.games.tictactoe;

import project.data.games.AbstractBoard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        // Initialize id:position dictionary
        miniIdToPos = new HashMap<>();
        for (Position pos : Position.values()) {
            miniIdToPos.put(pos, pos);
        }

        //This is done as in the beginning, all the valid boards are valid.
        validMiniBoards.addAll(List.of(Position.values()));

        //This adds a mini board at each position.
        for (int i = 0; i < 3; i++) {
            ArrayList<TicTacToeMiniBoard> row = new ArrayList<>();
            for (int j = 0; j < 3; j++) {
                row.add(new TicTacToeMiniBoard());
            }
            board.add(row);
        }

    }

    /**
     * This method is used to check if the move made is valid or not.
     *
     * @param miniIdPos Position of miniboard within the big board
     * @param tilePos Position of tile within the miniboard
     *
     * @return true if the move is valid, else return is false.
     */
    protected boolean isValidMove(Position miniIdPos, Position tilePos){
        Position miniPos = miniIdToPos.get(miniIdPos);
        TicTacToeMiniBoard miniBoard = board.get(miniPos.getRow()).get(miniPos.getCol());
        return miniBoard.isValidMove(tilePos);
    }


    /**
     * Swaps two minis when a miniboard has been taken by a player.
     *
     * @param firstId Position ID of the first miniboard.
     * @param secondId Position ID of the other miniboard.
     */
    public void swapMinis(Position firstId, Position secondId) {
        // Get positions from ID's
        Position first = miniIdToPos.get(firstId);
        Position second = miniIdToPos.get(secondId);

        //This makes a temp board1 to store the first board to be swapped.
        //Puts the second board in the first board's position.
        //And then puts the first board in the second board's position.
        TicTacToeMiniBoard board1 = board.get(first.getRow()).get(first.getCol());
        board.get(first.getRow()).set(first.getCol(), board.get(second.getRow()).get(second.getCol()));
        board.get(second.getRow()).set(second.getCol(), board1);

        //This replaces the id of both the boards in the hashmap that stores the initial and current pos
        //of each board.
        miniIdToPos.replace(firstId, second);
        miniIdToPos.replace(secondId, first);
    }


    /**
     * Set validMiniBoards to the currently valid mini boards' positions that player can select from.
     *
     * @param positions ArrayList of valid mini boards' positions that the player can choose from.
     */
    public void setValidMinis(ArrayList<Position> positions) {
        // Clear valid mini boards
        validMiniBoards.clear();
        validMiniBoards.addAll(positions);
    }

    /**
     * This method is used to get the list of all valid mini boards at any time.
     * @return returns an arraylist of positions of the mini boards which are not full.
     */
    public ArrayList<Position> GetAllEmptyMini(){
        ArrayList<Position> valid = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            Position pos = Position.indToPos(i);
            if (!board.get(pos.getRow()).get(pos.getCol()).getIsFull()){
                valid.add(pos);
            }
        }
        return valid;
    }


    /**
     * Get currently valid mini boards. Checks which mini boards are valid when called.
     *
     * @return ArrayList of valid mini boards' positions that the player can choose from.
     */
    public ArrayList<Position> getValidMinis() {

        System.out.println(this.validMiniBoards);
        return this.validMiniBoards;
    }


    /**
     * This method is used to check for win for a specific pieceType.
     * @param checking is the pieceType that we are checking for win.
     * @return true if the given pieceType won, else returns false.
     */
    public boolean checkWin(PieceType checking){
        //This for loop checks for all the rows and columns for win
        for (int i = 0; i < 3; i++) {
            if (board.get(i).get(0).getWinner() == checking
                    && board.get(i).get(1).getWinner() == checking
                    && board.get(i).get(2).getWinner() == checking) {
                return true;
            }
            if (board.get(0).get(i).getWinner() == checking
                    && board.get(1).get(i).getWinner() == checking
                    && board.get(2).get(i).getWinner() == checking) {
                return true;
            }
        }

        //This checks win for the diagonals
        if (board.get(0).get(0).getWinner() == checking
                && board.get(1).get(1).getWinner() == checking
                && board.get(2).get(2).getWinner() == checking) {
            return true;
        }
        return board.get(2).get(0).getWinner() == checking
                && board.get(1).get(1).getWinner() == checking
                && board.get(0).get(2).getWinner() == checking;
        //If there are no wins for both the pieceType, returns null
    }


    /**
     * Gets the mini board with a specific position ID within the tic-tac-toe board.
     *
     * @param position specified ID position of the mini board
     * @return TicTacToeMiniBoard with that ID
     */
    public TicTacToeMiniBoard getMini(Position position) {
        Position miniId = miniIdToPos.get(position);
        return this.board.get(miniId.getRow()).get(miniId.getCol());
    }

    /**
     * Gets the mini board at a specific position within the tic-tac-toe board.
     *
     * @param position Specified position of the mini board
     * @return TicTacToeMiniBoard at that position
     */
    public TicTacToeMiniBoard getMiniByPos(Position position) {
        // If position is the same as the dictionary's position (value of entry), return that mini board
        for (Map.Entry<Position, Position> entry : miniIdToPos.entrySet()) {
            if (miniIdToPos.get(entry.getKey()) == position) {
                return getMini(entry.getKey());
            }
        }
        return null;
    }

    /**
     * This method is used to check if the board is full or not.
     * @return returns true if the board is full, else returns false.
     */
    protected boolean isFull(){
        for (int i = 0; i < 3; i++) {                       //iterates through all the rows
            for (int j = 0; j < 3; j++) {                   //iterates through all the columns
                if (!board.get(i).get(j).getIsFull() || board.get(i).get(j).getWinner() != null){      //if the mini board at that position is not full
                    return false;                           //returns false
                }
            }
        }
        return true;        //else returns true as all the boards are full
    }

    @Override
    public String toString(){
        StringBuilder result = new StringBuilder();
        int i = 0;
        for (ArrayList<TicTacToeMiniBoard> row : board) {
            for (TicTacToeMiniBoard col : row) {
                System.out.println(Position.indToPos(i).toString());
                System.out.println(col);
                i++;
            }
        }
        return result.toString();
    }

    /**
     * ___   ___   ___
     * ___   ___   ___
     * ___   ___   ___
     *
     * ___   ___   ___
     * ___   ___   ___
     * ___   ___   ___
     *
     * ___   ___   ___
     * ___   ___   ___
     * ___   ___   ___
     */
}
