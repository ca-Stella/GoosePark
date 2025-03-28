package project.data.games.tictactoe;

/**
 * TicTacToeMoveInfo
 *
 * This class holds the information for all the moves made in the game, including the indices
 * of the position of the move in the main grid as well as the mini grid, what piece was placed, and
 * which boards must be swapped.
 *
 * @author Dhruv Keshwala, Sean de Koning, Stella Heo
 */

public class TicTacToeMoveInfo {
    private Position boardIndex;
    private Position miniBoardIndex;
    private PieceType piece;

    private Position board1;
    private Position board2;

    public TicTacToeMoveInfo() {
        this.boardIndex = null;
        this.miniBoardIndex = null;
        this.piece = null;
        this.board1 = null;
        this.board2 = null;

    }
    public TicTacToeMoveInfo(Position boardInd, Position miniInd, PieceType piece, Position board1, Position board2) {
        this.boardIndex = boardInd;
        this.miniBoardIndex = miniInd;
        this.piece = piece;
        this.board1 = board1;
        this.board2 = board1;

    }

    public TicTacToeMoveInfo(String string) {

    }

    /**
     * Converts move into String.
     *
     * @return String representation of the move
     */
    public String toString() {
        return "";
    };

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
