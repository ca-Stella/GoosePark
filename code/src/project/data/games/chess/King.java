package project.data.games.chess;


import java.util.ArrayList;
import java.util.List;

public class King extends Piece {

    public King(boolean white, int x, int y) {
        super(PieceType.KING, white, x, y);
    }
    ChessGameLogic chessGameLogic = new ChessGameLogic();

    private static final int[][] KING_OFFSETS = {
            {1, 0}, {1, 1}, {0, 1}, {-1, 1},
            {-1, 0}, {-1, -1}, {0, -1}, {1, -1}
    };

    @Override
    public ArrayList<ChessTile> showValidMoves(ChessBoard board, Piece piece) {
        int x = piece.getX();
        int y = piece.getY();
        ArrayList<ChessTile> validMoves = new ArrayList<>();
        List<int[]> potentialMoves = potentialKingMoves(piece);
        for(int[] move : potentialMoves){
            int targetX = move[0];
            int targetY = move[1];
            if(chessGameLogic.isValidMove(targetX, targetY, piece, board) && board.getBoard().get(targetX).get(targetY).getPiece() == null){
                validMoves.add(board.getBoard().get(targetX).get(targetY));
            }
            else if(chessGameLogic.isValidMove(targetX, targetY, piece, board) && board.getBoard().get(targetX).get(targetY).getPiece() != null){
                if(chessGameLogic.checkForCapture(targetX, targetY, piece, board)){
                    validMoves.add(board.getBoard().get(targetX).get(targetY));
                }
            }
        }
        // Castling
        if (piece.isWhite() && !piece.hasMoved() && board.getBoard().get(7).get(7).getPiece() != null && !board.getBoard().get(7).get(7).getPiece().hasMoved() && board.getBoard().get(7).get(7).getPiece().getType() == PieceType.ROOK) {
            //check no piece in way
            if(board.getBoard().get(7).get(5).getPiece() == null && board.getBoard().get(7).get(6).getPiece() == null){
                validMoves.add(board.getBoard().get(7).get(6));
            }
        }
        if (piece.isWhite() && !piece.hasMoved() && board.getBoard().get(7).get(0).getPiece() != null && !board.getBoard().get(7).get(0).getPiece().hasMoved() && board.getBoard().get(7).get(0).getPiece().getType() == PieceType.ROOK) {
            //check no piece in way
            if(board.getBoard().get(7).get(1).getPiece() == null && board.getBoard().get(7).get(2).getPiece() == null && board.getBoard().get(7).get(3).getPiece() == null){
                validMoves.add(board.getBoard().get(7).get(2));
            }



        }
        //castling for black pieces
        if (!piece.isWhite() && !piece.hasMoved()) {
            // King-side castling
            if (board.getBoard().get(0).get(7).getPiece() != null && !board.getBoard().get(0).get(7).getPiece().hasMoved() && board.getBoard().get(0).get(7).getPiece().getType() == PieceType.ROOK) {
                // check no piece in the way
                if (board.getBoard().get(0).get(5).getPiece() == null && board.getBoard().get(0).get(6).getPiece() == null) {
                    validMoves.add(board.getBoard().get(0).get(6));
                }
            }
            // Queen-side castling
            if ( board.getBoard().get(0).get(0).getPiece() != null && !board.getBoard().get(0).get(0).getPiece().hasMoved() && board.getBoard().get(0).get(0).getPiece().getType() == PieceType.ROOK) {
                // check no piece in the way
                if (board.getBoard().get(0).get(1).getPiece() == null && board.getBoard().get(0).get(2).getPiece() == null && board.getBoard().get(0).get(3).getPiece() == null) {
                    validMoves.add(board.getBoard().get(0).get(2));
                }
            }
        }
        return validMoves;
    }

    private List<int[]> potentialKingMoves(Piece piece) {
        int x = piece.getX();
        int y = piece.getY();

        List<int[]> moves = new ArrayList<>();
        for (int[] offset : KING_OFFSETS) {
            int newX = x + offset[0];
            int newY = y + offset[1];
            moves.add(new int[] { newX, newY });
        }

        return moves;
    }

}
