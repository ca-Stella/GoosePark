package project.data.games.chess;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import project.app.AbstractController;
import project.app.games.AbstractGameController;
import project.app.games.chess.ChessController;
import project.data.games.AbstractBoard;
import project.data.games.WinState;
import project.data.matchmaking.Match;
import project.net.Client;
import project.net.MessageType;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * The ChessBoard class represents a chess board.
 * It extends the AbstractBoard class and provides the implementation for initializing the board and pieces, moving pieces, and flipping the board.
 *
 * @Author
 * Eric Moore
 * Tysen Meroniuk
 */
public class ChessBoard extends AbstractBoard {
    private GridPane grid;
    private GridPane topGrid;
    private GridPane bottomGrid;
    private static final int BOARD_SIZE = 8;
    private ArrayList<ArrayList<ChessTile>> board = new ArrayList<>();
    private Button gambleButton;
    private Label tokenCount;
    private Match match;
    public ChessBoard(GridPane grid, boolean white, GridPane topGrid, GridPane bottomGrid, Button gambleButton, Label tokenCount, Match match) {
        this.grid = grid;
        this.whiteTurn = white;
        this.turn = white;
        this.topGrid = topGrid;
        this.bottomGrid = bottomGrid;
        this.whitePlayer = white;
        this.gambleButton = gambleButton;
        this.tokenCount = tokenCount;
        this.match = match;
        initializeBoard();

    }

    protected boolean whitePlayer; // if the player is white
    private boolean moveEnabled = false; // if a piece is selected
    public Piece selectedPiece; // the piece that is selected
    public boolean whiteTurn = true; // if it is white's turn
    private ArrayList<ChessTile> validMoves = new ArrayList<>() ; // the valid moves for the selected piece
    private ArrayList<int[]> kingPositions = new ArrayList<>(); // the positions of the kings
    ChessGameLogic chessGameLogic = new ChessGameLogic(this, 0.125); // the chess game logic
    public ArrayList<Piece> whitePieces = new ArrayList<>(); // the white pieces
    public ArrayList<Piece> blackPieces = new ArrayList<>(); // the black pieces
    public boolean flipSide = false; // if the board is flipped
    private boolean endGame = false; // if the game is over
    public Piece lastMovedPiece = null; // the last moved piece
    public boolean turn = true; // if it is the player's turn
    public ArrayList<Piece> capturedWhitePieces = new ArrayList<>(); // the captured white pieces
    public ArrayList<Piece> capturedBlackPieces = new ArrayList<>(); // the captured black pieces
    public boolean confirmPiece = false; // if the piece is confirmed moving
    boolean piecePromoted = false; // if the piece is promoted
    private boolean check = false;
    public boolean isCheckingCurrently= false;// if the player is in check
    private int gamblePawnTokensWhite;
    private int gamblePawnTokensBlack;

    /**
     * Returns the chess board.
     *
     * @return the chess board
     */
    public ArrayList<ArrayList<ChessTile>> getBoard() {
        return board;
    }

    /**
     * Initializes the chess board.
     * Adds chess tiles to the board and sets event handlers for the tiles.
     */
    @FXML
    public void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) { // rows
            board.add(new ArrayList<>()); // create a new row
            for (int j = 0; j < BOARD_SIZE; j++) { // columns
                ChessTile tile = new ChessTile(((i + j) % 2 == 0), i, j); // create a new tile
                board.get(i).add(tile); // add the tile to the row
                grid.add(tile, j, i); // add the tile to the grid

                tile.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
                    if(turn) {
                        if (!moveEnabled || (tile.getPiece() != null && tile.getPiece().isWhite() == whiteTurn)) { // if a piece is selected
                            System.out.println("Tile clicked: " + tile.getXtile() + " " + tile.getYtile());
                            if (tile.getPiece() != null) { // if the tile has a piece
                                if (tile.getPiece().isWhite() == whiteTurn) { // if the piece is white then reset past valid move hightlighting and show new ones
                                    selectedPiece = tile.getPiece();
                                    if (selectedPiece != null && selectedPiece.getType() == PieceType.PAWN) {
                                        if (whitePlayer && gamblePawnTokensWhite > 0) {
                                            gambleButton.setVisible(true);
                                            gambleButton.setText("Gamble Pawn");
                                            gambleButton.setDisable(false);
                                        } else if (!whitePlayer && gamblePawnTokensBlack > 0){
                                            gambleButton.setVisible(true);
                                            gambleButton.setText("Gamble Pawn");
                                            gambleButton.setDisable(false);
                                        }

                                        else{
                                            gambleButton.setVisible(true);
                                            gambleButton.setDisable(true);
                                            gambleButton.setText("Not Enough Tokens :(");

                                        }
                                    } else {
                                        gambleButton.setVisible(false);
                                    }
                                    if (tile.overlay != null && !tile.isRed) {
                                        tile.resetOverlayTile();
                                    }
                                    if (!validMoves.isEmpty()) {
                                        for (ChessTile validMove : validMoves) {
                                            validMove.resetOverlayTile();
                                        }
                                    }
                                    validMoves = selectedPiece.showValidMoves(this, selectedPiece, chessGameLogic); // get the valid moves for the selected piece
                                    moveEnabled = true;
                                    System.out.println("Valid moves: ");
                                    for (ChessTile validMove : validMoves) {
                                        validMove.setValidMoveOverlay();
                                        System.out.println(validMove.getXtile() + " " + validMove.getYtile());
                                    }
                                }
                            }
                        } else {
                            for (ChessTile validMove : validMoves) {
                                if (tile.getXtile() == validMove.getXtile() && tile.getYtile() == validMove.getYtile()) {
                                    //check if the move puts us in check
                                    //loop through kings and remove any highlight
                                    for (Piece whitePiece : whitePieces) {
                                        if (whitePiece.getType() == PieceType.KING && board.get(whitePiece.getX()).get(whitePiece.getY()).overlay != null) {
                                            board.get(whitePiece.getX()).get(whitePiece.getY()).resetOverlayTile();

                                        }
                                    }

                                    if(chessGameLogic.promotePiece(selectedPiece,this, tile.getXtile()).getType() != PieceType.PAWN){
                                        piecePromoted = true;
                                        selectedPiece = board.get(selectedPiece.getX()).get(selectedPiece.getY()).getPiece();
                                    }
                                    int checks = chessGameLogic.checkForCheck(this, selectedPiece, tile.getXtile(), tile.getYtile(), false);
                                    if (whiteTurn) {
                                        if (checks == 1 || checks == 3) {
                                            //announce puts own king in check
                                            gambleButton.setVisible(false);
                                        } else if (checks == 2) {
                                            for (Piece whitePiece : whitePieces) {
                                                if (whitePiece.getType() == PieceType.KING && board.get(whitePiece.getX()).get(whitePiece.getY()).overlay != null) {
                                                    board.get(whitePiece.getX()).get(whitePiece.getY()).resetOverlayTile();

                                                }
                                            }
                                            check = true;
                                            //move is ok
                                            Client.sendMove(new ChessMove(selectedPiece.getX(), selectedPiece.getY(), tile.getXtile(), tile.getYtile(), check, piecePromoted, selectedPiece.getType()));
                                            piecePromoted = false;
                                            confirmPiece = true;
                                            gambleButton.setVisible(false);
                                            movePiece(tile.getXtile(), tile.getYtile(), selectedPiece);
                                            updateTokenLabel();
                                            confirmPiece = false;
                                            selectedPiece.setHasMoved(true);

                                            tile.resetOverlayTile();
                                            // announce which king in check;
                                            if (chessGameLogic.checkGameEnd()){
                                                System.out.println("GAME OVER HAH");
                                                if (chessGameLogic.winState == WinState.WIN) {
                                                    if (Client.getUser().getUserID().equals(match.getStartingPlayer().getUserID()) == whitePlayer) {
                                                        Client.endGame(match.getGameID(), match.getStartingPlayer().getUserID());
                                                    } else {
                                                        if (match.getStartingPlayerIndex() == 0) {
                                                            Client.endGame(match.getGameID(), match.getPlayer(1).getUserID());
                                                        } else {
                                                            Client.endGame(match.getGameID(), match.getPlayer(0).getUserID());
                                                        }
                                                    }
                                                } else if (chessGameLogic.winState == WinState.TIE) {
                                                    Client.endGame(match.getGameID(), null);
                                                }
                                            }

                                            flipBoard();
                                            turn = !turn;
                                            whiteTurn = !whiteTurn; // switch turns
                                            //updateCheckHighlighting(this, overlayCheck);
                                        } else {
                                            for (Piece whitePiece : whitePieces) {
                                                if (whitePiece.getType() == PieceType.KING && board.get(whitePiece.getX()).get(whitePiece.getY()).overlay != null) {
                                                    board.get(whitePiece.getX()).get(whitePiece.getY()).resetOverlayTile();

                                                }
                                            }
                                            check = false;

                                            //move is ok
                                            Client.sendMove(new ChessMove(selectedPiece.getX(), selectedPiece.getY(), tile.getXtile(), tile.getYtile(), check, piecePromoted, selectedPiece.getType()));
                                            piecePromoted = false;
                                            confirmPiece = true;
                                            gambleButton.setVisible(false);
                                            movePiece(tile.getXtile(), tile.getYtile(), selectedPiece);
                                            updateTokenLabel();
                                            confirmPiece = false;
                                            selectedPiece.setHasMoved(true);

                                            //check if you force stalemated the other player
                                            endGame = chessGameLogic.checkGameEnd();
                                            if (endGame) {
                                                System.out.println("game over");
                                            }
                                            flipBoard();
                                            turn = !turn;
                                            whiteTurn = !whiteTurn; // switch turns
                                        }
                                    } else {
                                        if (checks == 2 || checks == 3) {
                                            //announce puts own king in check
                                            gambleButton.setVisible(false);
                                        } else if (checks == 1) {
                                            for (Piece blackPiece : blackPieces) {
                                                if (blackPiece.getType() == PieceType.KING && board.get(blackPiece.getX()).get(blackPiece.getY()).overlay != null) {
                                                    board.get(blackPiece.getX()).get(blackPiece.getY()).resetOverlayTile();

                                                }
                                            }
                                            check = true;
                                            //move is ok
                                            Client.sendMove(new ChessMove(selectedPiece.getX(), selectedPiece.getY(), tile.getXtile(), tile.getYtile(), check, piecePromoted, selectedPiece.getType()));
                                            piecePromoted = false;
                                            confirmPiece = true;
                                            gambleButton.setVisible(false);
                                            movePiece(tile.getXtile(), tile.getYtile(), selectedPiece);
                                            updateTokenLabel();
                                            confirmPiece = false;
                                            selectedPiece.setHasMoved(true);

                                            tile.resetOverlayTile();
                                            // announce which king in check;
                                            if (chessGameLogic.checkGameEnd()){
                                                System.out.println("GAME OVER HAH");
                                                if (chessGameLogic.winState == WinState.WIN) {
                                                    if (Client.getUser().getUserID().equals(match.getStartingPlayer().getUserID()) == !whitePlayer) {
                                                        Client.endGame(match.getGameID(), match.getStartingPlayer().getUserID());
                                                    } else {
                                                        if (match.getStartingPlayerIndex() == 0) {
                                                            Client.endGame(match.getGameID(), match.getPlayer(1).getUserID());
                                                        } else {
                                                            Client.endGame(match.getGameID(), match.getPlayer(0).getUserID());
                                                        }
                                                    }
                                                } else if (chessGameLogic.winState == WinState.TIE) {
                                                    Client.endGame(match.getGameID(), null);
                                                }
                                            }
                                            flipBoard();
                                            turn = !turn;
                                            whiteTurn = !whiteTurn; // switch turns
                                            //updateCheckHighlighting(this, overlayCheck);

                                        } else {
                                            for (Piece blackPiece : blackPieces) {
                                                if (blackPiece.getType() == PieceType.KING && board.get(blackPiece.getX()).get(blackPiece.getY()).overlay != null) {
                                                    board.get(blackPiece.getX()).get(blackPiece.getY()).resetOverlayTile();

                                                }
                                            }
                                            //check for promote piece
                                            check = false;
                                            //move is ok
                                            Client.sendMove(new ChessMove(selectedPiece.getX(), selectedPiece.getY(), tile.getXtile(), tile.getYtile(), check, piecePromoted, selectedPiece.getType()));
                                            piecePromoted = false;
                                            confirmPiece = true;
                                            gambleButton.setVisible(false);
                                            movePiece(tile.getXtile(), tile.getYtile(), selectedPiece);
                                            updateTokenLabel();
                                            confirmPiece = false;
                                            selectedPiece.setHasMoved(true);

                                            //check if you force stalemated the other player
                                            endGame = chessGameLogic.checkGameEnd();
                                            if (endGame) {

                                            }
                                            flipBoard();
                                            turn = !turn;
                                            whiteTurn = !whiteTurn; // switch turns
                                        }
                                    }
                                    if (validMoves.size() > 0) {

                                        for (ChessTile validMove1 : validMoves) {
                                            //check if the tile is current highlighted to be in check
                                            if (validMove1.overlay != null) {
                                                validMove1.resetOverlayTile();
                                            }
                                        }
                                    }
                                    moveEnabled = false;
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    /**
     * Initializes the chess pieces.
     * Adds the pieces to the board and the white and black pieces lists.
     */
    public void initializePieces(){
        // initialize the pieces on the board
        board.get(0).get(0).setPiece(new Rook(false, 0, 0));
        board.get(0).get(1).setPiece(new Knight(false, 0, 1));
        board.get(0).get(2).setPiece(new Bishop(false, 0, 2));
        board.get(0).get(3).setPiece(new Queen(false, 0, 3));
        board.get(0).get(4).setPiece(new King(false, 0, 4));
        board.get(0).get(5).setPiece(new Bishop(false, 0, 5));
        board.get(0).get(6).setPiece(new Knight(false, 0, 6));
        board.get(0).get(7).setPiece(new Rook(false, 0, 7));
        for (int i = 0; i < BOARD_SIZE; i++) {
            board.get(1).get(i).setPiece(new Pawn(false, 1, i));
        }
        for (int i = 0; i < BOARD_SIZE; i++) {
            board.get(6).get(i).setPiece(new Pawn(true, 6, i));
        }
        board.get(7).get(0).setPiece(new Rook(true, 7, 0));
        board.get(7).get(1).setPiece(new Knight(true, 7, 1));
        board.get(7).get(2).setPiece(new Bishop(true, 7, 2));
        board.get(7).get(3).setPiece(new Queen(true, 7, 3));
        board.get(7).get(4).setPiece(new King(true, 7, 4));
        board.get(7).get(5).setPiece(new Bishop(true, 7, 5));
        board.get(7).get(6).setPiece(new Knight(true, 7, 6));
        board.get(7).get(7).setPiece(new Rook(true, 7, 7));
        kingPositions.add(new int[]{0, 4});
        kingPositions.add(new int[]{7, 4});

        //add pieces to white and black pieces array
        for(int i = 0; i < BOARD_SIZE; i++){
            whitePieces.add(board.get(6).get(i).getPiece());
            whitePieces.add(board.get(7).get(i).getPiece());
            blackPieces.add(board.get(0).get(i).getPiece());
            blackPieces.add(board.get(1).get(i).getPiece());
        }
    }
    private boolean isCastleMove = false;

    /**
     * Moves a piece to a new location on the board.
     * Removes the captured piece from the board and the white or black pieces list.
     * Updates the piece's location and adds it to the white or black pieces list.
     * Flips the board and changes the turn to the other player.
     *
     * @param targetx the x-coordinate of the target location
     * @param targety the y-coordinate of the target location
     * @param piece the piece to move
     */
    public void movePiece(int targetx, int targety, Piece piece){

        //check if the move is the king castling
        if(piece != null && (piece.getType() == PieceType.KING && Math.abs(piece.getY() - targety) == 2) && !isCheckingCurrently){
            //System.out.printf("King castling to %d %d\n", targetx, targety);
                this.isCastleMove = true; // set the castle move flag so that we don't flip the board when moving the rook
                if (targety == 6) {
                    //print out rook type
                    //System.out.println("Rook type: " + board.get(7).get(7).getPiece().getType());
                    movePiece(7, 5, board.get(7).get(7).getPiece());
                } else if (targety == 2) {
                    movePiece(7, 3, board.get(7).get(0).getPiece());
                }
                if (targety == 1){
                    movePiece(7,2, board.get(7).get(0).getPiece());
                }else if (targety == 5){
                    movePiece(7,4, board.get(7).get(7).getPiece());
                }

            isCastleMove = false;
        }
        //remove captured piece from white or black pieces list
        if(board.get(targetx).get(targety).getPiece() != null){
            if(board.get(targetx).get(targety).getPiece().isWhite()){
                whitePieces.remove(board.get(targetx).get(targety).getPiece());
                //add to captured pieces list
                //add to top grid for displaying captured pieces
                //depending on size of captured pieces list, place a tile in the correct place of top grid and set the piece
                //set the tile to the correct piece
                if(confirmPiece) {
                    capturedWhitePieces.add(board.get(targetx).get(targety).getPiece());
                    ChessTile capturedTile = new ChessTile(capturedWhitePieces.size() - 1, 0);
                    capturedTile.setPiece(board.get(targetx).get(targety).getPiece());
                    topGrid.add(capturedTile, capturedWhitePieces.size() - 1, 0);
                    gamblePawnTokensBlack += 1;
                }


            }else{
                blackPieces.remove(board.get(targetx).get(targety).getPiece());
                //add to captured pieces list
                //add to bottom grid for displaying captured pieces
                if(confirmPiece) {
                    capturedBlackPieces.add(board.get(targetx).get(targety).getPiece());
                    ChessTile capturedTile = new ChessTile(capturedBlackPieces.size() - 1, 0);
                    capturedTile.setPiece(board.get(targetx).get(targety).getPiece());
                    bottomGrid.add(capturedTile, capturedBlackPieces.size() - 1, 0);
                    gamblePawnTokensWhite += 1;
                }

            }
        } else if (board.get(targetx).get(targety).getPiece() == null && Math.abs(piece.getY() - targety) == 1 && piece.getType() == PieceType.PAWN) {
            if (board.get(targetx+1).get(targety).getPiece() != null
                    && board.get(targetx + 1).get(targety).getPiece().isWhite()) {
                whitePieces.remove(board.get(targetx + 1).get(targety).getPiece());
                //add to captured pieces list
                //add to top grid for displaying captured pieces
                //depending on size of captured pieces list, place a tile in the correct place of top grid and set the piece
                //set the tile to the correct piece
                if (confirmPiece) {
                    capturedWhitePieces.add(board.get(targetx + 1).get(targety).getPiece());
                    ChessTile capturedTile = new ChessTile(capturedWhitePieces.size() - 1, 0);
                    capturedTile.setPiece(new Pawn(true, targetx+1, targety ));
                    topGrid.add(capturedTile, capturedWhitePieces.size() - 1, 0);
                    System.out.println("WHITE PIECE HAS BEEN CAPTURED");
                    gamblePawnTokensBlack += 1;
                    System.out.println(gamblePawnTokensBlack);
                    updateTokenLabel();
                }
            } else {
                blackPieces.remove(board.get(targetx + 1).get(targety).getPiece());
                //add to captured pieces list
                //add to bottom grid for displaying captured pieces
                if (confirmPiece) {
                    capturedBlackPieces.add(board.get(targetx + 1).get(targety).getPiece());
                    ChessTile capturedTile = new ChessTile(capturedBlackPieces.size() - 1, 0);
                    capturedTile.setPiece(new Pawn(false, targetx+1, targety ));
                    bottomGrid.add(capturedTile, capturedBlackPieces.size() - 1, 0);
                    System.out.println("BLACK PIECE HAS BEEN CAPTURED");
                    gamblePawnTokensWhite += 1;
                    updateTokenLabel();
                }
            }
            board.get(targetx + 1).get(targety).setPiece(null);
        }
        //remove piece from white or black pieces list
        if(piece.isWhite()){
            whitePieces.remove(piece);
            //add to captured pieces list
        }else{
            blackPieces.remove(piece);
            //add to captured pieces list
        }

        board.get(targetx).get(targety).setPiece(piece);
        // board.get(targetx).get(targety).setPieceType(piece.getType().toString());
        //System.out.println("Piece successfully moved " + board.get(targetx).get(targety).getPiece().getType() + board.get(targetx).get(targety).getPiece().isWhite());
        // remove old piece

        board.get(piece.getX()).get(piece.getY()).setPiece(null);

//        if (piece.getType() == PieceType.PAWN && targety - piece.getY() == 1) {
//            board.get(piece.getX()).get(piece.getY()+1).setPiece(null);
//        }else if (piece.getType() == PieceType.PAWN && targety - piece.getY() == -1) {
//            board.get(piece.getX()).get(piece.getY()-1).setPiece(null);
//        }
        //remove piece from white or black pieces list

        // set new piece location
        if (piece.getType() == PieceType.PAWN  && (Math.abs(piece.getX() - targetx) == 2)){
            ((Pawn) piece).setEnPassant(true);
        } else if (piece.getType() == PieceType.PAWN){
            ((Pawn) piece).setEnPassant(false);
        }
        piece.setX(targetx);
        piece.setY(targety);

        lastMovedPiece = piece;

        // add piece to white or black pieces list
        if(piece.isWhite()){
            whitePieces.add(piece);
        }else{
            blackPieces.add(piece);
        }

        //check new piece location using board.get(targetx).get(targety).getPiece()
        //System.out.println("Piece is now in " + board.get(targetx).get(targety).getXtile() + " " + board.get(targetx).get(targety).getYtile());

        //call flip board for second player
        if(!isCastleMove){
            flipBoard();
            whiteTurn =! whiteTurn;
        }

        // print out piece in p list

        //need to add logic for adding and removing pieces from whitePieces and blackPieces
    }

    public void gamblePawn(Piece piece) {
        int checks = chessGameLogic.checkForCheck(this, piece,piece.getX(), piece.getY(), true);
        if ((checks == 2 && whiteTurn) || (checks == 1 && !whiteTurn) || (checks == 0)) {
            piecePromoted = true;
            if (gamblePawnSuccess()) {
                System.out.println("Gamble successful");
                PieceType pieceType = chessGameLogic.piecePromotionChoice(piece.isWhite());
                selectedPiece = chessGameLogic.replacePawn(this, piece, pieceType);
                ArrayList<ChessTile> potentialCheck = selectedPiece.showValidMoves(this, selectedPiece, chessGameLogic);
                for (ChessTile chessTile : potentialCheck) {
                    if (chessTile.getPiece() != null && chessTile.getPiece().getType() == PieceType.KING) {
                        check = true;
                    }
                }
                Client.sendMove(new ChessMove(selectedPiece.getX(), selectedPiece.getY(), selectedPiece.getX(), selectedPiece.getY(), check, piecePromoted, selectedPiece.getType()));
            } else {
                PieceType pieceType = PieceType.NULL;
                Client.sendMove(new ChessMove(piece.getX(), piece.getY(), piece.getX(), piece.getY(), check, piecePromoted, pieceType));
                board.get(piece.getX()).get(piece.getY()).setPiece(null);

                System.out.println("gamble failed " + piece.getX() + " " + piece.getY());
            }
            turn = !turn;
            piecePromoted = false;
            moveEnabled = false;
            gambleButton.setVisible(false);
        } else {
            gambleButton.setText("Gamble Puts King In Check");
        }


        if (!validMoves.isEmpty()) {
            for (ChessTile validMove1 : validMoves) {
                //check if the tile is current highlighted to be in check
                    validMove1.resetOverlayTile();
            }
        }
        if (whitePlayer){
            gamblePawnTokensWhite--;
        }else {
            gamblePawnTokensBlack--;
        }
        updateTokenLabel();
    }

    /**
     * Sets the chess board.
     *
     * @param board the chess board
     */
    public void setBoard(ArrayList<ArrayList<ChessTile>> board) {
        this.board = board;
    }

    /**
     * Flips the board.
     * Rotates the board so that we see the game from the perspective of the other player.
     */
    public void flipBoard(){
        flipSide = !flipSide;
        //rotate the board so that we see the game from the perspective of the other player
        for (int i = 0; i < BOARD_SIZE / 2; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                ChessTile tile1 = board.get(i).get(j);
                ChessTile tile2 = board.get(BOARD_SIZE - 1 - i).get(BOARD_SIZE - 1 - j);

                // Swap the pieces
                Piece tempPiece = tile1.getPiece();
                tile1.setPiece(tile2.getPiece());
                tile2.setPiece(tempPiece);

                if (tile1.getPiece() != null) {
                    tile1.getPiece().setX(i);
                    tile1.getPiece().setY(j);
                }
                if (tile2.getPiece() != null) {
                    tile2.getPiece().setX(BOARD_SIZE - 1 - i);
                    tile2.getPiece().setY(BOARD_SIZE - 1 - j);
                }


            }
        }
    }
    public void receiveMove(Object move) {
         if (move instanceof ChessMove pieceMove) {
             flipBoard();
            if(pieceMove.promotion){
                if (pieceMove.promotionType == PieceType.NULL){
                    board.get(pieceMove.endX).get(pieceMove.endY).setPiece(null);
                } else {
                    chessGameLogic.replacePawn(this, board.get(pieceMove.startX).get(pieceMove.startY).getPiece(), pieceMove.promotionType);
                    System.out.println(board.get(pieceMove.startX).get(pieceMove.startY).getPiece().getType());
                    System.out.println("THIS IS THE NEW PIECE" + pieceMove.promotionType);
                }
            }
            // flip the move received so we the move will be made from the top.
            confirmPiece = true;
            Piece piece = board.get(pieceMove.startX).get(pieceMove.startY).getPiece(); // get piece that is supposed to move
            if (pieceMove.startX != pieceMove.endX || pieceMove.startY != pieceMove.endY) {
                movePiece(pieceMove.endX, pieceMove.endY, piece); // move piece so your board updates
            } else{
                flipBoard();
                whiteTurn = ! whiteTurn;

            }
                confirmPiece = false;
            // update the highlighting in case of someone in check
            updateHighlightingAfterMove(pieceMove.check);
            turn = true; // switch turns
             whiteTurn = ! whiteTurn;
             updateTokenLabel();
        }
    }

    public record ChessMove(int startX, int startY, int endX, int endY, boolean check, boolean promotion, PieceType promotionType) implements Serializable {
    }



    public ChessMove flipMove(ChessMove move) {
        // when we receive a move, since both players will have their colour at the bottom we need to flip the coordinates
        // this will ensure the "opponents" pieces will move from the top down
        int flippedStartX = 7 - move.startX;
        int flippedStartY = 7 - move.startY;
        int flippedEndX = 7 - move.endX;
        int flippedEndY = 7 - move.endY;
        return new ChessMove(flippedStartX, flippedStartY, flippedEndX, flippedEndY, move.check, move.promotion, move.promotionType);
    }

    public void updateHighlightingAfterMove(Boolean check) {
        if(check){
            if(whitePlayer){
                //highlight white king
                for (Piece whitePiece : whitePieces) {
                    if (whitePiece.getType() == PieceType.KING) {
                        board.get(whitePiece.getX()).get(whitePiece.getY()).setValidMoveCheck();
                    }
                }
            }else{
                //highlight black king
                for (Piece blackPiece : blackPieces) {
                    if (blackPiece.getType() == PieceType.KING) {
                        board.get(blackPiece.getX()).get(blackPiece.getY()).setValidMoveCheck();
                    }
                }
            }

        }
    }

    private void updateTokenLabel(){
        if (whitePlayer){
            tokenCount.setText(String.valueOf(gamblePawnTokensWhite));
        } else {
            tokenCount.setText(String.valueOf(gamblePawnTokensBlack));
        }
    }

    protected boolean gamblePawnSuccess(){
        return chessGameLogic.gambleSuccess();
    }

}

