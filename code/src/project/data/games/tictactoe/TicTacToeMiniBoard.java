package project.data.games.tictactoe;

/**
 * TicTacToeMiniBoard
 *
 * This class represents the mini boards used in the main TicTacToeBoard. Mini boards are made up of 3x3 tiles.
 *
 * @author Dhruv Keshwala, Sean de Koning, Stella Heo
 */

import project.data.games.WinState;
import project.data.games.AbstractBoard;

import java.util.ArrayList;

public class TicTacToeMiniBoard extends AbstractBoard {

    private ArrayList<ArrayList<TicTacToeTile>> tiles;      //it says Array in the diagram but that don't work for this
    private boolean isFull;
    private WinState winstate;
    private PieceType winner;

    /**
     * The constructor for TicTacToeMiniBoard.
     * Initializes tiles.
     */
    public TicTacToeMiniBoard() {
        tiles = new ArrayList<>();
        this.winner = null;
        this.winstate = WinState.NONE;
        this.isFull = false;

        this.tiles = new ArrayList<>();
        for (int i = 0; i < 3; i++){
            ArrayList<TicTacToeTile> row = new ArrayList<>();
            for (int j = 0; j < 3; j++){
                row.add(new TicTacToeTile());
            }
            tiles.add(row);
        }
    }

    /**
     * This checks if the move on the miniboard is a valid move or not.
     * @return true if it's a valid move, else returns false
     */
    protected boolean isValidMove(Position pos){
        // If the TicTacToeTile in the position is taken, return false
        if (this.tiles.get(pos.getRow()).get(pos.getCol()).isTaken()){
            return false;
        }
        // Otherwise, the position is empty and the move is valid
        return true;
    }

    /**
     * Gets the Positions that are empty on the mini board.
     * @return ArrayList of Positions.
     */
    protected ArrayList<Position> getEmptyPositions() {
        // Create a new ArrayList to keep track of empty positions
        ArrayList<Position> emptyPositions = new ArrayList<>();

        // Iterate through every position
        for (int i = 0; i < 9; i++){
            Position currentPosition = Position.indToPos(i);

            // If the tile at the current position is not Taken, add it to emptyPositions
            if (! this.tiles.get(currentPosition.getRow()).get(currentPosition.getCol()).isTaken()){
                emptyPositions.add(currentPosition);
            }
        }

        // Return emptyPositions
        return emptyPositions;
    }

    /**
     *
     * @param pos
     * @param piece
     * @return
     */
    public boolean placePiece(Position pos, PieceType piece){

        // If the move is valid
        if (this.isValidMove(pos)) {

            // Place the piece
            this.tiles.get(pos.getRow()).get(pos.getCol()).setTaker(piece);

            // Set flags with the new board state
            this.setFlags();
            return true;
        }

        return false;
    }

    /**
     * Sets boolean/enum flags after a piece has been placed. Does various checks.
     */
    private void setFlags(){
        // Set isFull
        if (this.getEmptyPositions().isEmpty())
            this.setIsFull();

        // Finds winner
        if (this.winstate == WinState.NONE) {

            // Checks if O has won
            if (this.checkPieceWon(PieceType.O)) {
                this.winner = PieceType.O;
            }

            // Checks if X has won
            else if (this.checkPieceWon(PieceType.X)) {
                this.winner = PieceType.X;
            }
        }

        // Set winState
        if (this.winner != null) {
            this.winstate = WinState.WIN;
        }
        else if (this.isFull){
            this.winstate = WinState.TIE;
        }
    }

    private boolean checkPieceWon(PieceType piece){
        for (int i = 0; i < 3; i++){
            // Check for horizontal wins
            if (this.tiles.get(i).get(0).getTaker() == piece &&
                    this.tiles.get(i).get(1).getTaker() == piece &&
                        this.tiles.get(i).get(2).getTaker() == piece) {

                return true;
            }

            // Check for vertical wins
            if (this.tiles.get(0).get(i).getTaker() == piece &&
                    this.tiles.get(1).get(i).getTaker() == piece &&
                        this.tiles.get(2).get(i).getTaker() == piece){

                return true;
            }
        }

        // Check / diagonal
        if (this.tiles.get(2).get(0).getTaker() == piece &&
                this.tiles.get(1).get(1).getTaker() == piece &&
                    this.tiles.get(0).get(2).getTaker() == piece){

            System.out.println("ForwardSlash Diagonal");
            return true;
        }

        // Check \ diagonal
        if (this.tiles.get(0).get(0).getTaker() == piece &&
                this.tiles.get(1).get(1).getTaker() == piece &&
                    this.tiles.get(2).get(2).getTaker() == piece){

            System.out.println("BackSlash Diagonal");
            return true;
        }

        return false;
    }

    /**
     * Get status of this mini board.
     * @return WinState
     */
    public WinState getEndState() {
        return this.winstate;
    }

    /**
     * This method is used to get the winner of that mini board.
     * @return the user that won the current mini board.
     */
    public PieceType getWinner() {
        return winner;
    }

    /**
     * Sets the mini board to be marked as full.
     */
    public void setIsFull() {
        this.isFull = true;
    }
    /**
     * Check whether the mini board is full.
     * @return true if the board is full, else returns false.
     */
    public boolean getIsFull() {
        return this.isFull;
    }

    @Override
    public String toString(){
        StringBuilder result = new StringBuilder();
        for (ArrayList<TicTacToeTile> row : this.tiles) {
            for (TicTacToeTile col : row) {
                result.append(col.getTaker().toString());
            }
            result.append('\n');
        }
        return result.toString();
    }
}