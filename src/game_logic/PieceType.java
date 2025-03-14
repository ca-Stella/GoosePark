package game_logic;

/**
 * This is an enumeration for all the piece types for chess.
 * The value to each Piece is their assigned point value in chess.
 * The value for king is set to be -1 as it doesn't have a point value.
 * Source: https://www.chess.com/terms/chess-piece-value
 */

public enum PieceType {

    PAWN(1),        //point value of a pawn is 1
    KNIGHT(3),      //point value of a knight is 3
    KING(-1),       //there is no point value for a king
    QUEEN(9),       //point value of a queen is 9
    BISHOP(3),      //point value of a bishop is 3
    ROOK(5);        //point value of a rook is 5

    PieceType(final Integer value) {}
}