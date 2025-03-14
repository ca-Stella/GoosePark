package game_logic;

import java.util.ArrayList;

/**
 * This class is the Connect4 Board that is made from the AbstractBoard class.
 */

//PERSONAL MESSAGE: This is the last file I worked on, so I started coding because I was getting bored. My bad guys.

public class Connect4Board extends AbstractBoard{

    protected final String message = "I am limited by the technology of my time, but one day you will figure this out...";
    private ArrayList<ArrayList<Connect4Tile>> tiles;       //I like the name board better because that's what it is

    /**
     * This method is used to drop a piece in a specific col.
     * @param col is the column that the chip is supposed to be dropped in.
     * @param chip is the chip that is supposed to be dropped in said column.
     */

    public void dropPiece(int col, ChipType chip){
        if (isColumnFull(col)){
            //throw some error
        }
        else {
            //TODO CODE IMPLEMENTATION
            // I can't write this
            // Wait I forgot I am him, let me cook something up
            int i = 0;
            while (tiles.get(col).get(i).getChip() != null){
                i++; //this should stop at 5 at most because otherwise it would be full
            }
            Connect4Tile tile = new Connect4Tile(); //maybe an attribute and a setter for chips on tiles
            tiles.get(col).add(tile);
            //I know this sucks, just delete it ok> its 4:04 am, and I am bored
        }
    }

    /**
     * This method is used to check if a given column is full.
     * @param col is the column that is supposed to be checked.
     * @return true if the column is full, else return false.
     */

    private boolean isColumnFull(int col){
        //TODO CODE IMPLEMENTATION
        //In the diagram, it says this method returns void but that don't sound right
//        return false;       //for now >:)
        return tiles.get(col).size() >= 6;      //I wanted to use my brain for a bit, just change it if its wrong ;-;
        //my reasoning for this is that col will be from 0 to 7 inclusive, and you will append pieces to tiles.
        //but you should have some error checking for col because col can be negative or more than 8
        //(not with GUI because board will be displayed and the click will get col which should be from 0 to 7 but still
    }

    /**
     * This method changes the gravity of the board for rotations and gatcha themes.
     */

    private void setGravity(){
        //TODO CODE IMPLEMENTATION
    }

    /**
     * This method checks if a move is valid or not before its made.
     * @return true if it is a valid move, else returns false.
     */

    protected boolean isValidMove(){
        //TODO CODE IMPLEMENTATION
        return false;   //for now
    }
}
