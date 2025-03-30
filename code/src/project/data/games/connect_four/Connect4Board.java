package project.data.games.connect_four;

import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;

import project.data.games.AbstractBoard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Connect4Board extends AbstractBoard {
    private final int size = 7;
    private final Connect4Tile[][] board = new Connect4Tile[size][size];

    private final int ROWS = size;
    private final int COLS = size;

    private Image red_chip;
    private Image yellow_chip;

    private GridPane gripPane;

    private Action recent_action;


    public Connect4Board(GridPane gp,ChipType player_chip){

        Image tile_img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/tile.png")));
        this.red_chip = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/RedBombC4Chip.png")));;
        this.yellow_chip = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/chip_yellow.png")));;
        this.gripPane = gp;
        this.recent_action = Action.NONE;
        for (int i = 0; i < size ; i++) {
            for (int j = 0; j < size; j++) {
                this.board[i][j] = new Connect4Tile(red_chip,yellow_chip,tile_img,player_chip);
            }
        }
    }

    /***
     * transforms the connect4Board obj into a string
     * @return comma separated string of each tile of the board.
     */
    @Override
    public String toString(){
    ArrayList<String> tiles_list = new ArrayList<>();

        for (Connect4Tile[] row : board) {
            for (Connect4Tile tile : row) {
                //add tile formatted
                tiles_list.add(tile.toString());
            }
        }
        return String.join(", ",tiles_list);
    }

    /***
     * Creates the string to be sent to the server it includes coordinates, chipType and type of action in the string
     * @return
     */
    public String packBoard(){
        return this.toString() + "," + this.recent_action.toString();
    }
    public void loadBoard(String board){
        //split by delimiter
        String[] tiles = board.split("],");

        for (int i = 0; i < size*size; i++) {

            if(tiles[i].startsWith("[")){
                //remove [
                tiles[i] = tiles[i].substring(1);
            } else if (tiles[i].startsWith(" [")){
                tiles[i] = tiles[i].substring(2);
            }
            if(tiles[i].endsWith("]")){
                tiles[i] = tiles[i].substring(0, tiles[i].length()-1);
            }

        }
        System.out.println(Arrays.toString(tiles));
        int item_no = 0;
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                int x = Integer.parseInt(tiles[item_no].substring(0,1));
                int y = Integer.parseInt(tiles[item_no].substring(2,3));
                ChipType c = ChipType.valueOf(tiles[item_no].substring(4));

                this.board[row][col].setRow(x);
                this.board[row][col].setCol(y);
                this.board[row][col].setChip(c);

                item_no++;
            }
        }

    }


    //TODO: THIS IS PART OF DROP ANIMATION
    public void dropChipAnimation(int col, ChipType player) {
        int targetRow = getBottom(col);
        if (targetRow == -1) return;

        ImageView fallingChip = new ImageView( player == ChipType.RED ? red_chip : yellow_chip );
        fallingChip.toBack();
        fallingChip.setFitWidth(45);
        fallingChip.setFitHeight(45);

        double startX = gripPane.getLayoutX() + (col * 45)+10;
        double startY = 0;

        fallingChip.setLayoutX(startX);
        fallingChip.setLayoutY(startY);

        AnchorPane parent = (AnchorPane) gripPane.getParent();
        parent.getChildren().add(fallingChip);
        fallingChip.toBack();

        TranslateTransition drop = new TranslateTransition(Duration.millis(800), fallingChip);
        drop.setToY((targetRow * 45)+8 + gripPane.getLayoutY());

        int finalRow = targetRow;

        drop.setOnFinished(e -> {
            // lil bounce
            ScaleTransition bounce = new ScaleTransition(Duration.millis(150), fallingChip);
            bounce.setFromY(1.0);
            bounce.setToY(1.2);
            //resets scale to initial value so: 1.0 -> 1.2 -> 1.0
            bounce.setAutoReverse(true);
            //repeat animation twice
            bounce.setCycleCount(2);

            bounce.setOnFinished(ev -> {
                // rmv animated chip
                parent.getChildren().remove(fallingChip);
                // Place chip in tile
                board[finalRow][col].setChip(player);

            });

            bounce.play();
        });

        drop.play();
    }

    /***
     * Used to determine the lowest available row in a column
     * @param col column
     * @return row index of bottom or -1 column full.
     */
    //TODO: This works for default connect for but wont work with gravity chip since it from bottom to top, gravity req top to bottom approach.
    private int getBottom(int col) {
        for (int i = size-1; i >= 0 ; i--) {

            if(board[i][col].getChip() == ChipType.NONE){
                return i;
            }
        }
        return -1;
    }


    public void dropPiece(int col, ChipType chip){
        //TODO: Drop the chip in the specified column at the bottom-most open point
    }

    boolean isColumnFull(int col){
        return false;
        //TODO: Check if chosen column is full
    }

    private void setGravity(){
        //TODO:This method changes the gravity of the board ,meaning the ground of the board changes to any of the 4 edges.
        //TODO:(we can discuss special features in a team meeting)
    }

    protected boolean isValidMove(){
        return true;
        //TODO: return true if move is allowed
    }

    /***
     *
     * @param col board column
     * @param row board row
     * @return Tile
     */
    public Connect4Tile getTile(int row, int col){
        return board[row][col];
    }
    public int getBoardSize(){
        return this.size;
    }
    public Connect4Tile[][] getBoard(){
        return this.board;
    }
    public Action getAction(){return this.recent_action;}

    public void setCell(int row, int col,ChipType c) {

       Connect4Tile tile = getTile(row,col);
       tile.setChip(c);

    }

    /**
     * Handles placement of NON anti gravity chip in specified column.
     * Chip should fall to the lowest available position or stack directly on
     * of a gravity chip if present.
     * Special chips such as NOPE, EXPANSION, BOMB are treated like normal chips for placement purposes.
     *
     * @param col  the column index where the chip is to be dropped
     * @param chip the chip type to be dropped (normal or special)
     */
    private void handlePlacementNotGravityChip(int col, ChipType chip){
        //start from bottom of row going up (row 6 to 0)
        for (int row = ROWS - 1; row >= 0 ; row--) {
            if (board[row][col].isEmpty()) {
                //case 1: Column contains NO gravity Chip
                if (row == ROWS - 1 || board[row + 1][col].getChip() != ChipType.GRAVITY) {
                    board[row][col].setChip(chip);
                }
                //TODO: do i update board here??? (Ծ_Ծ
            } else if (board[row][col].getChip() == ChipType.GRAVITY) {
                //Case 2: gravity chip in column stack piece on top
                //check within board dimensions (ie gravity chip isnt in top row)
                //check piece above chip is empty
                if((row - 1) >= 0 && board[row - 1][col].isEmpty()){
                    //add chip above gravity piece
                    board[row - 1][col].setChip(chip);
                }
                //TODO : Update board?????? (Ծ_Ծ
            }
        }
    }

    /**
     * Handles placement of a GRAVITY chip (anti-gravity chip) in the specified column.
     * The gravity chip stays exactly on the tile the user clicks without falling.
     * If the selected tile is already occupied, the move is considered invalid.
     *
     * @param col  the column index where the chip is to be placed
     * @param chip Anti-Gravity Chip
     */
    public void handlePlacementGravityChip(int row, int col, ChipType chip){
        if (board[row][col].isEmpty()) {
            board[row][col].setChip(ChipType.GRAVITY);
        }
    }

    //TODO: temp name placeChip (i want to call it dropChip but do not want to remove Nicos work)
    //TODO: Name is different now feel free to change it.
    /**
     * Attempts to drop a chip into the given column following the Connect 4 rules.
     * The chip will fall to the lowest available position.
     * Returns true if the chip was successfully placed, false if the column is full.
     *
     * @param col  the column index where the chip is to be dropped
     * @param chip the chip type to be dropped (normal or special)
     * @return true if the chip was placed successfully, false otherwise
     */
    public boolean placeChip(int col, ChipType chip) {
        //TODO: HANDLE regular/special chips except gravity
        if(chip != ChipType.GRAVITY){
            handlePlacementNotGravityChip(col, chip);
            return true;
        }
        //TODO: add special chip triggers here ???
        return false;
    }
}