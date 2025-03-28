package project.data.games.connect_four;

import javafx.scene.image.Image;
import project.data.authentication.User;
import project.data.games.AbstractBoard;

public class Connect4Board extends AbstractBoard {
    private final int size = 7;
    private final Connect4Tile[][] board = new Connect4Tile[size][size];


    public Connect4Board(Image red_chip_img, Image yellow_chip_img, Image tile_img, ChipType player_chip){
        for (int i = 0; i < size ; i++) {
            for (int j = 0; j < size; j++) {
                this.board[i][j] = new Connect4Tile(red_chip_img,yellow_chip_img,tile_img,player_chip);
            }
        }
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
    public int getBoardSize(){
        return this.size;//this.getBOARD_SIZE();
    }
    public Connect4Tile[][] getBoard(){
        return this.board;
    }

    public void setCell(int row, int col,ChipType c) {

       Connect4Tile tile = getTile(row,col);
       tile.setChip(c);

    }
}
