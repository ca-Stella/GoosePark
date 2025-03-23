package project.data.games.connect_four;

import project.data.games.AbstractBoard;

public class Connect4Board extends AbstractBoard {

    private final int ROWS = 6;
    private final int COLS = 7;
    private Connect4Tile[][] board;


    public Connect4Board(){
        board = new Connect4Tile[ROWS][COLS];
        //TODO: do we need to initialize the tiles/board
    }

    public void dropPiece(int col, ChipType chip){
        //TODO: Drop the chip in the specified column at the bottom-most open point
    }

    boolean isColumnFull(int col){
        return false;
        //TODO: Check if chosen column is full
    }

    private void setGravity(){
        //TODO:This method changes the gravity of the board ,meaning the ground of the board changes to any of the 4 edges.
        //TODO:(we can discuss special features in a team meeting)
    }

    protected boolean isValidMove(){
        return true;
        //TODO: return true if move is allowed
    }

    /***
     *
     * @param col board column
     * @param row board row
     * @return Tile
     */
    public Connect4Tile getTile(int row, int col){
        return board[row][col];
    }

}
