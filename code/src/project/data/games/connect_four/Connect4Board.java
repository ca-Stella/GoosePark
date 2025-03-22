package project.data.games.connect_four;

import project.data.games.AbstractBoard;

public class Connect4Board extends AbstractBoard {

    private final int ROWS = 6;
    private final int COLS = 7;
    private Connect4Tile[][] tiles;


    public Connect4Board(){
        tiles = new Connect4Tile[ROWS][COLS];
        //TODO: do we need to initialize the tiles/board
    }

    public void dropPiece(int col, ChipType chip){
        //TODO: Drop the chip in the specified column at the bottom-most open point
    }

    private boolean isColumnFull(int col){
        return false;
        //TODO: Check if chosen column is full
    }

    private void setGravity(){
        //TODO: idk what this does?? for changing the board orientation or making sure the piece falls to the bottom
    }

    protected boolean isValidMove(){
        return true;
        //TODO: return true if move is allowed
    }


}
