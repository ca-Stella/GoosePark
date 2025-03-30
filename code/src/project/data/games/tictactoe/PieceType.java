package project.data.games.tictactoe;

/**
 * PieceType
 *
 * This enum holds representations of the piece types (X, O) in a tic-tac-toe game.
 *
 * @author Dhruv Keshwala, Sean de Koning, Stella Heo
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

    public int getValue() {
        return value;
    }

    public static PieceType getPiece(int value){
        if (value == 0){
            return O;
        }
        else {
            return X;
        }
    }
}
