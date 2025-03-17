package project.data.games.tictactoe;

import project.data.games.AbstractBoard;

import java.util.ArrayList;

/**
 * This class is going to serve the purpose of a tic-tac-toe board.
 */

public class TicTacToeBoard extends AbstractBoard {

    private ArrayList<ArrayList<TicTacToeTile>> tiles;      //it says Array in the diagram but that don't work for this

    /**
     * This method is used to check if a move being made is valid or not
     * @return true if the move is valid, else it returns false
     */
    protected boolean isValidMove(){
        //TODO CODE IMPLEMENTATION
        return true;
    }

    public void playTurn(){
        //TODO CODE IMPLEMENTATION
    }
}
