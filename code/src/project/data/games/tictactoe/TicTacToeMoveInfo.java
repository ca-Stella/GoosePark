package project.data.games.tictactoe;

import java.io.Serializable;

/**
 * TicTacToeMoveInfo
 *
 * This class holds the information for all the moves made in the game, including the indices
 * of the position of the move in the main grid as well as the mini grid, what piece was placed, and
 * which boards must be swapped.
 *
 * @author Dhruv Keshwala, Sean de Koning, Stella Heo
 */

public class TicTacToeMoveInfo implements Serializable {
    private Position boardIndex;
    private Position miniBoardIndex;
    private PieceType piece;

    private final Integer INDEX_BOARD_INDEX = 0;            //is the index of board index
    private final Integer INDEX_MINIBOARD_INDEX = 1;        //is the index of the position to place the piece on
    private final Integer INDEX_PIECE = 2;                  //is the index of the piece
    private final Integer INDEX_BOARD1_INDEX = 3;           //is the index of the board1 for swap
    private final Integer INDEX_BOARD2_INDEX = 4;           //is the index of the board2 for swap

    private Position board1;
    private Position board2;

    public TicTacToeMoveInfo() {
//        this.boardIndex = null;
//        this.miniBoardIndex = null;
//        this.piece = null;
//        this.board1 = null;
//        this.board2 = null;

    }
    public TicTacToeMoveInfo(Position boardInd, Position miniInd, PieceType piece, Position board1, Position board2) {
        this.boardIndex = boardInd;
        this.miniBoardIndex = miniInd;
        this.piece = piece;
        this.board1 = board1;
        this.board2 = board2;

    }

    public TicTacToeMoveInfo(String string) {
        String[] info = string.split(" ");
        this.boardIndex = Position.indToPos(Integer.parseInt(info[INDEX_BOARD_INDEX]));
        this.miniBoardIndex = Position.indToPos(Integer.parseInt(info[INDEX_MINIBOARD_INDEX]));
        this.piece = PieceType.getPiece(Integer.parseInt(info[INDEX_PIECE]));
        this.board1 = Position.indToPos(Integer.parseInt(info[INDEX_BOARD1_INDEX]));
        this.board2 = Position.indToPos(Integer.parseInt(info[INDEX_BOARD2_INDEX]));
    }

    /**
     * Converts move into String.
     *
     * @return String representation of the move
     */
    public String toString() {
        return String.format("%d %d %d %d %d", this.getBoardIndex().getInd(), this.getMiniBoardIndex().getInd(),
                this.getPiece().getValue(), this.getBoard1().getInd(), this.getBoard2().getInd());
    }

    public boolean equals(TicTacToeMoveInfo moveInfo){
        return this.getBoardIndex() == moveInfo.getBoardIndex() &&
                this.getMiniBoardIndex() == moveInfo.getMiniBoardIndex() &&
                this.getPiece() == moveInfo.getPiece() &&
                this.getBoard1() == moveInfo.getBoard1() &&
                this.getBoard2() == moveInfo.getBoard2();
    }


    public Position getBoardIndex() {
        return boardIndex;
    }

    public void setBoardIndex(Position boardIndex) {
        this.boardIndex = boardIndex;
    }

    public Position getMiniBoardIndex() {
        return miniBoardIndex;
    }

    public void setMiniBoardIndex(Position miniBoardIndex) {
        this.miniBoardIndex = miniBoardIndex;
    }

    public PieceType getPiece() {
        return piece;
    }

    public void setPiece(PieceType piece) {
        this.piece = piece;
    }

    public Position getBoard1() {
        return board1;
    }

    public void setBoard1(Position board1) {
        this.board1 = board1;
    }

    public Position getBoard2() {
        return board2;
    }

    public void setBoard2(Position board2) {
        this.board2 = board2;
    }
}
