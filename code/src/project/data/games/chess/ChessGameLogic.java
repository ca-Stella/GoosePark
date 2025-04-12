package project.data.games.chess;

import javafx.scene.control.ChoiceDialog;
import javafx.scene.image.Image;
import project.app.games.chess.ChessController;
import project.data.games.AbstractBoard;
import project.data.games.IGameLogic;
import project.data.games.WinState;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

/**
 * The ChessGameLogic class represents the game logic for a chess game.
 * It implements the IGameLogic interface and provides the implementation for the game logic.
 *
 * @author Eric Moore
 * @author Tysen Meroniuk
 */
public class ChessGameLogic {
    ChessBoard board;
    WinState winState = WinState.NONE;
    private double gambleSuccess = 0.125;
    //write java doc
    //main function to help us test

    /**
     * Constructs a ChessGameLogic object with the specified chess board.
     *
     * @param board the chess board
     */
    public ChessGameLogic(ChessBoard board, double gambleSuccess) {
        this.board = board;
        this.gambleSuccess = gambleSuccess;
    }

    /**
     * This method checks for Check
     * int 1 is white king in check
     * int 2 is black king in check
     * int 3 is both kings in check
     * int 0 is no king in check
     * @param board board to check
     * @param piece piece to check
     * @param x x coordinate of the move
     * @param y y coordinate of the move
     * @return int that represents the check status
     */
    public int checkForCheck(ChessBoard board, Piece piece, int x, int y, boolean gamblingAPawn){
        if (!gamblingAPawn) {
            return checkingForCheckWhenMoving(board, piece, x, y);
        } else{
            return checkingForCheckWhenRemovingPiece(board, piece, x, y);
        }
    }

    /**
     * This method checks for Checkmate
     * @param board board to check
     * @param activePieces active pieces to check
     * @param white true if white is active
     * @return boolean
     */
    public boolean checkForCheckmate(ChessBoard board, ArrayList<Piece> activePieces, boolean white){
        // check if the king is in check and no matter what move is made the king is still in check
        for (Piece piece : new ArrayList<>(activePieces)){
            ArrayList<ChessTile> validMoves = piece.showValidMoves(board, piece, this);
            for(ChessTile validMove : validMoves){ // check all valid moves of pieces
                int checkStatus1 = checkForCheck(board, piece, validMove.getXtile(), validMove.getYtile(), false);
                if (white) { // if any of the moves do not put the king in check then it is not checkmate
                    if (checkStatus1 == 0 || checkStatus1 == 2) {
                        System.out.println("valid Move out of check is" + validMove.getXtile() + " " + validMove.getYtile() + piece.getType());
                        return false;
                    }
                } else {
                    if (checkStatus1 == 0 || checkStatus1 == 1) {
                        return false;
                    }
                }
            }
        }
        //else checkmate
        System.out.println("King is in Checkmate");
        return true;
    }

    /**
     * This method checks for Stalemate
     * @param board board to check
     * @param activePieces active pieces to check
     * @param white true if white is active
     * @return boolean
     */
    public boolean checkForForcedStalemate(ChessBoard board, ArrayList<Piece> activePieces, boolean white){
        // check if the king is not in check but every move puts the king in check
        for ( Piece piece : new ArrayList<>(activePieces)){
            ArrayList<ChessTile> validMoves = piece.showValidMoves(board, piece, this);
            for(ChessTile validMove : validMoves){
                int checkStatus1 = checkForCheck(board, piece, validMove.getXtile(), validMove.getYtile(), false);
                if (white) { // if any of the moves do not put the king in check then it is not stalemate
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
        // else stalemate
        System.out.println("King is in Stalemate");
        return true;
    }
    public boolean gambleSuccess(){
        if (Math.random() < gambleSuccess){
            return true;
        }
        return false;
    }

    /**
     * This method checks if a move is valid
     * @param x x coordinate of the move
     * @param y y coordinate of the move
     * @param piece piece to move
     * @param board board to check
     * @return boolean
     */
    public boolean isValidMove(int x, int y, Piece piece, ChessBoard board){

        boolean valid;
        if(x >= board.getBoard().size() || y >= board.getBoard().size() || x < 0 || y < 0){ // check if the move is out of bounds
            valid = false;
        }
        else if(board.getBoard().get(x).get(y).getPiece() != null && board.getBoard().get(x).get(y).getPiece().isWhite() == piece.isWhite()){ // check if the move is to a tile with a piece of the same color

            valid = false;
        }
        else{ // else true
            valid = true;
        }

        return valid;
    }

    /**
     * This method checks if a move is a capture
     * @param x x coordinate of the move
     * @param y y coordinate of the move
     * @param piece piece to move
     * @param board board to check
     * @return boolean
     */
    public boolean checkForCapture(int x, int y, Piece piece, ChessBoard board){
        return board.getBoard().get(x).get(y).getPiece().isWhite() != piece.isWhite();
    }

    /**
     * This method promotes a pawn
     * @param piece piece to promote
     * @param board board to check
     * @return Piece
     */
    public Piece promotePiece(Piece piece, ChessBoard board, int x) {
        if (board.whiteTurn && piece.getType() == PieceType.PAWN){ // check if the piece is a pawn and if it is white turn
            if(x == 0 && piece.isWhite()){ // check if the piece is on the last row
               PieceType chosenType = piecePromotionChoice(piece.isWhite()); // prompt the user to choose a piece
                return replacePawn(board,piece, chosenType);

            }
        } else if (!board.whiteTurn && piece.getType() == PieceType.PAWN){ // same as above but for black turn
            if(x == 0 && !piece.isWhite()){
                PieceType chosenType = piecePromotionChoice(piece.isWhite());
                return replacePawn(board,piece, chosenType);

            }
        }
        return piece;
    }

    /**
     * This method replaces a pawn with a chosen piece
     * @param board board to check
     * @param piece piece to replace
     * @param chosenType type of piece to replace with
     * @return Piece
     */
    public Piece replacePawn(ChessBoard board, Piece piece, PieceType chosenType) {
        // Get the coordinates of the piece
        if (piece != null && piece.getType() == PieceType.PAWN) {
            System.out.printf("we here replacing");
            int x = piece.getX();
            int y = piece.getY();
            boolean isWhite = piece.isWhite();
            board.getBoard().get(x).get(y).setPiece(null); // remove the piece from the board
            // Remove the piece from the appropriate list
            if (isWhite) {
                board.whitePieces.remove(piece);
            } else {
                board.blackPieces.remove(piece);
            }
            //depending on the type of piece chosen, create a new piece, falling back on queen
            Piece newPiece;
            switch (chosenType) {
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
        return piece;
    }

    /**
     * This method prompts the player to choose a piece for promotion
     * @return PieceType
     */
    public PieceType piecePromotionChoice(boolean isWhite){
        // Create a dialog to choose the piece type
        PiecePromotionDialog dialog = new PiecePromotionDialog(isWhite);
        Optional<PieceType> result = dialog.showAndWait();

        // Return the chosen type (default to QUEEN if they cancel, for example)
        return result.orElse(PieceType.QUEEN);
    }


    /**
     * This method checks if the game has ended
     * @return boolean
     */

    public boolean checkGameEnd() {
        boolean piecesToLoopThrough = !board.whitePlayer;

        // Get the active pieces
        ArrayList<Piece> activePieces = piecesToLoopThrough ? board.whitePieces : board.blackPieces;

        // Check if that side is in checkmate
        if (checkForCheckmate(board, activePieces, piecesToLoopThrough)) {
            this.winState = WinState.WIN;
            System.out.println("checkForCheckmate returned: " + true);
            System.out.println("Checked On King of colour: " + piecesToLoopThrough);
            System.out.println("winState: " + winState);
            // Possibly set winState to WIN or LOSS, etc.

            return true;
        } if(checkForForcedStalemate(board, activePieces, piecesToLoopThrough)){
            this.winState = WinState.TIE;
            System.out.println("checkForCheckmate returned: " + true);
            System.out.println("Checked On King of colour: " + piecesToLoopThrough);
            System.out.println("winState: " + winState);

            return true;
        }


        // You could also check for stalemate or other conditions here.
        this.winState = WinState.NONE;
        System.out.println("checkForCheckmate returned: " + false);
        System.out.println("Checked On King of colour: " + piecesToLoopThrough);
        System.out.println("winState: " + winState);
        return false;
    }

    /**
     * This method gets the game end state
     * @return WinState
     */

    private int checkingForCheckWhenMoving(ChessBoard board, Piece piece, int x, int y){
        board.isCheckingCurrently = true; // set the board to checking
        int oldX = piece.getX(); // get the old x coordinate
        int oldY = piece.getY(); // get the old y coordinate
        Piece potentialCapturedPiece = board.getBoard().get(x).get(y).getPiece(); // get the potential captured piece
        board.movePiece(x, y, piece); // move the piece to the new location

        int checkStatus = 0; // initialize check status to 0

        if (piece.isWhite()) { // if the piece is white check black first then flip and check white
            for (Piece blackPiece : board.blackPieces) { // check black pieces
                for (ChessTile validMove : blackPiece.showValidMoves(board, blackPiece, this)) { // check valid moves and if they put white king in check
                    if (validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && validMove.getPiece().isWhite()) {
                        checkStatus = 1;
                    }
                }
            }

            board.flipBoard();
            // check white pieces and if they put black king in check
            for (Piece whitePiece : board.whitePieces) {
                for (ChessTile validMove : whitePiece.showValidMoves(board, whitePiece, this)) {
                    if (validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && !validMove.getPiece().isWhite()) {
                        if (checkStatus == 1) { // if checkStatus is 1 then both kings are in check
                            checkStatus = 3;
                        } else {
                            checkStatus = 2;
                        }
                    }
                }
            }
        } else { // do same but white first then black if piece is black
            for (Piece whitePiece : board.whitePieces) {
                for (ChessTile validMove : whitePiece.showValidMoves(board, whitePiece, this)) {
                    if (validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && !validMove.getPiece().isWhite()) {
                        checkStatus = 2;
                    }
                }
            }

            board.flipBoard();

            for (Piece blackPiece : board.blackPieces) {
                for (ChessTile validMove : blackPiece.showValidMoves(board, blackPiece, this)) {
                    if (validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && validMove.getPiece().isWhite()) {
                        if (checkStatus == 2) {
                            checkStatus = 3;
                        } else {
                            checkStatus = 1;
                        }
                    }
                }
            }
        }
        // move the piece back to the old location
        board.movePiece(oldX, oldY, piece);
        // flip the board so that the pieces are in the correct location
        board.flipBoard();
        // set the potential captured piece back to its original location
        board.getBoard().get(x).get(y).setPiece(potentialCapturedPiece);

        System.out.println("checkStatus: " + checkStatus);
        board.isCheckingCurrently = false;
        return checkStatus;
    }

    private int checkingForCheckWhenRemovingPiece(ChessBoard board, Piece piece, int x, int y){
        board.isCheckingCurrently = true; // set the board to checking
        Piece potentialCapturedPiece = board.getBoard().get(x).get(y).getPiece(); // get the potential captured piece
        board.getBoard().get(x).get(y).setPiece(null); // move the piece to the new location

        int checkStatus = 0; // initialize check status to 0

        if (piece.isWhite()) { // if the piece is white check black first then flip and check white
            for (Piece blackPiece : board.blackPieces) { // check black pieces
                for (ChessTile validMove : blackPiece.showValidMoves(board, blackPiece, this)) { // check valid moves and if they put white king in check
                    if (validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && validMove.getPiece().isWhite()) {
                        checkStatus = 1;
                    }
                }
            }

            board.flipBoard();
            // check white pieces and if they put black king in check
            for (Piece whitePiece : board.whitePieces) {
                for (ChessTile validMove : whitePiece.showValidMoves(board, whitePiece, this)) {
                    if (validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && !validMove.getPiece().isWhite()) {
                        if (checkStatus == 1) { // if checkStatus is 1 then both kings are in check
                            checkStatus = 3;
                        } else {
                            checkStatus = 2;
                        }
                    }
                }
            }
        } else { // do same but white first then black if piece is black
            for (Piece whitePiece : board.whitePieces) {
                for (ChessTile validMove : whitePiece.showValidMoves(board, whitePiece, this)) {
                    if (validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && !validMove.getPiece().isWhite()) {
                        checkStatus = 2;
                    }
                }
            }

            board.flipBoard();

            for (Piece blackPiece : board.blackPieces) {
                for (ChessTile validMove : blackPiece.showValidMoves(board, blackPiece, this)) {
                    if (validMove.getPiece() != null && validMove.getPiece().getType() == PieceType.KING && validMove.getPiece().isWhite()) {
                        if (checkStatus == 2) {
                            checkStatus = 3;
                        } else {
                            checkStatus = 1;
                        }
                    }
                }
            }
        }
        // flip the board so that the pieces are in the correct location
        board.flipBoard();
        // set the potential captured piece back to its original location
        board.getBoard().get(x).get(y).setPiece(potentialCapturedPiece);

        System.out.println("checkStatus: " + checkStatus);
        board.isCheckingCurrently = false;
        return checkStatus;
    }
}
