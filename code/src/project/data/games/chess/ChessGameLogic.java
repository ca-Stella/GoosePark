package project.data.games.chess;

public class ChessGameLogic {
    public boolean checkForCheck(){
        return false;
    }
    public boolean checkForCheckmate(){
        return false;
    }
    public boolean checkForForcedStalemate(){
        return false;
    }
    public boolean gambleSuccess(){
        return false;
    }
    public boolean isValidMove(int x, int y, Piece piece, ChessBoard board){
        return false;
    }
    public boolean checkForCapture(int x, int y, Piece piece, ChessBoard board){
        return false;
    }
}
