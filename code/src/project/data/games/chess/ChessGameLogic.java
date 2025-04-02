package project.data.games.chess;

import javafx.scene.control.ChoiceDialog;
import project.app.games.chess.ChessController;
import project.data.games.AbstractBoard;
import project.data.games.IGameLogic;
import project.data.games.WinState;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

public class ChessGameLogic implements IGameLogic {
    ChessBoard board;
    WinState winState = WinState.NONE;
    //write java doc
    //main function to help us test
    public ChessGameLogic(ChessBoard board) {
        this.board = board;
    }

    /**
     * This method checks for Check
     * int 1 is white king in check
     * int 2 is black king in check
     * int 3 is both kings in check
     * int 0 is no king in check
     * @param board
     * @return int[]
     */
    public int checkForCheck(ChessBoard board, Piece piece, int x, int y){
        //then call checks
        int oldX = piece.getX();
        int oldY = piece.getY();
        Piece potentialCapturedPiece = board.getBoard().get(x).get(y).getPiece();
        board.movePiece(x, y, piece);

        int checkStatus = 0;

        if(piece.isWhite()){
            for(Piece blackPiece : board.blackPieces){
                for(ChessTile validMove : blackPiece.showValidMoves(board, blackPiece, this)){
                    if(validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && validMove.getPiece().isWhite()){
                        checkStatus = 1;
                    }
                }
            }

            board.flipBoard();

            for(Piece whitePiece : board.whitePieces){
                for(ChessTile validMove : whitePiece.showValidMoves(board, whitePiece, this)){
                    if(validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && !validMove.getPiece().isWhite()){
                        if(checkStatus == 1){
                            checkStatus = 3;
                        }
                        else{
                            checkStatus = 2;
                        }
                    }
                }
            }
        }else{
            for(Piece whitePiece : board.whitePieces){
                for(ChessTile validMove : whitePiece.showValidMoves(board, whitePiece, this)){
                    System.out.printf("We are checking the attacking piece moves: %d %d\n", validMove.getXtile(), validMove.getYtile());
                    if(validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && !validMove.getPiece().isWhite()){
                        checkStatus = 2;
                    }
                }
            }

            board.flipBoard();

            for(Piece blackPiece : board.blackPieces){
                for(ChessTile validMove : blackPiece.showValidMoves(board, blackPiece, this)){
                    if(validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && validMove.getPiece().isWhite()){
                        if(checkStatus == 2){
                            checkStatus = 3;
                        }
                        else{
                            checkStatus = 1;
                        }
                    }
                }
            }
        }

        board.movePiece(oldX, oldY, piece);
        board.flipBoard();
        board.getBoard().get(x).get(y).setPiece(potentialCapturedPiece);

        System.out.println("checkStatus: " + checkStatus);
        return checkStatus;
    }
    public boolean checkForCheckmate(ChessBoard board, ArrayList<Piece> activePieces, boolean white){
        for ( Piece piece : new ArrayList<>(activePieces)){
            ArrayList<ChessTile> validMoves = piece.showValidMoves(board, piece, this);
            for(ChessTile validMove : validMoves){
                int checkStatus1 = checkForCheck(board, piece, validMove.getXtile(), validMove.getYtile());
                if (white) {
                    if (checkStatus1 == 0 || checkStatus1 == 2) {
                        return false;
                    }
                } else {
                    if (checkStatus1 == 0 || checkStatus1 == 1) {
                        return false;
                    }
                }
            }
        }

        System.out.println("King is in Checkmate");
        return true;
    }
    public boolean checkForForcedStalemate(ChessBoard board, ArrayList<Piece> activePieces, boolean white){
        // check if the king is not in check but every move puts the king in check
        for ( Piece piece : new ArrayList<>(activePieces)){
            ArrayList<ChessTile> validMoves = piece.showValidMoves(board, piece, this);
            for(ChessTile validMove : validMoves){
                int checkStatus1 = checkForCheck(board, piece, validMove.getXtile(), validMove.getYtile());
                if (white) {
                    if (checkStatus1 == 0 || checkStatus1 == 2) {
                        return false;
                    }
                } else {
                    if (checkStatus1 == 0 || checkStatus1 == 1) {
                        return false;
                    }
                }
            }
        }

        System.out.println("King is in Stalemate");
        return true;
    }
    public boolean gambleSuccess(){
        return false;
    }


    public boolean isValidMove(int x, int y, Piece piece, ChessBoard board){
        boolean valid;
        if(x >= board.getBoard().size() || y >= board.getBoard().size() || x < 0 || y < 0){
            valid = false;
        }
        else if(board.getBoard().get(x).get(y).getPiece() != null && board.getBoard().get(x).get(y).getPiece().isWhite() == piece.isWhite()){

            valid = false;
        }
        else{
            valid = true;
        }

        return valid;
    }
    public boolean checkForCapture(int x, int y, Piece piece, ChessBoard board){
        return board.getBoard().get(x).get(y).getPiece().isWhite() != piece.isWhite();
    }

    public Piece promotePiece(Piece piece, ChessBoard board){
        if (board.whiteTurn && piece.getType() == PieceType.PAWN){
            if(piece.getX() == 0 && piece.isWhite()){
               PieceType chosenType = piecePromotionChoice();
                return replacePawn(board,piece, chosenType);

            } else if (piece.getX() == 7 && !piece.isWhite()){
                PieceType chosenType = piecePromotionChoice();
                return replacePawn(board,piece, chosenType);


            }
        } else if (!board.whiteTurn && piece.getType() == PieceType.PAWN){
            if(piece.getX() == 7 && piece.isWhite()){
                PieceType chosenType = piecePromotionChoice();
                return replacePawn(board,piece, chosenType);

            } else if (piece.getX() == 0 && !piece.isWhite()){
                PieceType chosenType = piecePromotionChoice();
                return replacePawn(board,piece, chosenType);
            }
        }
        return piece;
    }

    private Piece replacePawn(ChessBoard board, Piece piece, PieceType chosenType) {
        int x = piece.getX();
        int y = piece.getY();
        boolean isWhite = piece.isWhite();
        board.getBoard().get(x).get(y).setPiece(null);

        if (isWhite) {
            board.whitePieces.remove(piece);
        } else {
            board.blackPieces.remove(piece);
        }
        Piece newPiece;
        switch (chosenType){
            case QUEEN:
                newPiece = new Queen(isWhite, x, y);
                break;
            case ROOK:
                newPiece = new Rook(isWhite, x, y);
                break;
            case BISHOP:
                newPiece = new Bishop(isWhite, x, y);
                break;
            case KNIGHT:
                newPiece = new Knight(isWhite, x, y);
                break;
            default:
                // Fallback to queen
                newPiece = new Queen(isWhite, x, y);
                break;
        }
        board.getBoard().get(x).get(y).setPiece(newPiece);
        // Add to the appropriate list
        if (isWhite) {
            board.whitePieces.add(newPiece);
        } else {
            board.blackPieces.add(newPiece);
        }

        return newPiece;
    }

    public PieceType piecePromotionChoice(){
        ChoiceDialog<String> dialog = new ChoiceDialog<>("Queen", Arrays.asList("Queen", "Rook", "Bishop", "Knight"));
        dialog.setTitle("Pawn Promotion");
        dialog.setHeaderText("Choose a piece for promotion");
        dialog.setContentText("Select piece:");

        Optional<String> result = dialog.showAndWait();
        if(result.isPresent()){
            String piece = result.get();
            switch (piece) {
                case "Queen":
                    return PieceType.QUEEN;
                case "Rook":
                    return PieceType.ROOK;
                case "Bishop":
                    return PieceType.BISHOP;
                case "Knight":
                    return PieceType.KNIGHT;
                default:
                    return PieceType.QUEEN;
            }
        }
        return PieceType.QUEEN;
    }



    @Override
    public boolean checkGameEnd() {
        boolean playerTurn = board.whiteTurn;

        // Get the active pieces
        ArrayList<Piece> activePieces = playerTurn ? board.whitePieces : board.blackPieces;

        // Check if that side is in checkmate
        if (checkForCheckmate(board, activePieces, playerTurn)) {
            // Possibly set winState to WIN or LOSS, etc.
            this.winState = WinState.WIN;
            return true;
        } else if(checkForForcedStalemate(board, activePieces, playerTurn)){
            this.winState = WinState.TIE;
            return true;
        }


        // You could also check for stalemate or other conditions here.
        return false;
    }

    @Override
    public WinState getGameEndState() {
        return winState;
    }

    @Override
    public void updateBoard() {

    }

    @Override
    public void receiveMove(AbstractBoard board) {

    }

    @Override
    public void showInvalidMove() {

    }

    @Override
    public AbstractBoard toBoard() {
        return null;
    }

    @Override
    public boolean sendToNet(String string) {
        return false;
    }
}
