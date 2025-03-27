package project.data.games.tictactoe;

/**
 * This enum is used for the piece type in a tic-tac-toe game.
 */

public enum PieceType {

    O(0), X(1);

    private int value;

    PieceType(int value){
        this.value = value;
    }

    @Override
    public String toString(){
        if (this == O) return "O";
        return "X";
    }
}
