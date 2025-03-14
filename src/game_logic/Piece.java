package game_logic;

/**
 * The Piece class is used for executing each chess pieces' moves validity.
 * This is essential as all the pieces in chess move differently.
 */

public class Piece {

    private PieceType type;
    private boolean white;      //WELL WELL WELL
    private int x;
    private int y;

    /**
     * This method sets the x of a Piece.
     * @param x is the new value of x to be set.
     */

    public void setX(int x) {
        this.x = x;
    }

    /**
     * This method is used to move pieces on the board.
     * @param targetX is the new value of x
     * @param targetY is the new value of y
     */

    public void move(int targetX, int targetY){
        if (targetX < 0 || targetX > 7){
            //throw error InvalidMove or something
        }
        if (targetY < 0 || targetY > 7){
            //throw error InvalidMove or something with an error message
        }
        else{
            this.setX(targetX);     //moves the piece to targetX
            this.setY(targetY);     //moves the piece to targetY
        }
    }

    /**
     * This method is used to check if a given piece is white or black.
     * @return true if the piece is white, else returns false
     */

    public boolean isWhite(){
        return white;
    }

    /**
     * This method is used to get the x value of a piece.
     * @return the x value of a piece.
     */

    public int getX() {
        return x;
    }

    /**
     * This method is used to get the type of the piece
     * @return the piece type.
     */

    public PieceType getType() {
        return type;
    }

    /**
     * This method is used to show valid moves for a given piece.
     * @param board is the board on which valid moves will be shown
     * @return a list of places where the piece moves are valid?
     */
    //TODO check if I got the understanding of this function right
    public int[] showValidMoves(ChessBoard board) {
        //CODE IMPLEMENTATION
        return null;
    }

    /**
     * The method gets the y value of a piece.
     * @return the y value of the piece.
     */

    public int getY() {
        return y;
    }

    /**
     * This method is used to set a new value of y to a given piece.
     * @param y is the new value of y that is going to be set.
     */

    public void setY(int y) {
        this.y = y;
    }
}
