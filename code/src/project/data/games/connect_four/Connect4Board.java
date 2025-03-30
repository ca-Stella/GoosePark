package project.data.games.connect_four;

import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;

import project.data.games.AbstractBoard;

import java.util.Objects;

public class Connect4Board extends AbstractBoard {
    private final int size = 7;
    private final Connect4Tile[][] board = new Connect4Tile[size][size];

    private Image red_chip;
    private Image yellow_chip;

    private GridPane gripPane;


    public Connect4Board(GridPane gp,ChipType player_chip){

        Image tile_img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/tile.png")));
        this.red_chip = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/chip_red.png")));;
        this.yellow_chip = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/chip_yellow.png")));;
        this.gripPane = gp;
        for (int i = 0; i < size ; i++) {
            for (int j = 0; j < size; j++) {
                this.board[i][j] = new Connect4Tile(red_chip,yellow_chip,tile_img,player_chip);
            }
        }
    }

    public void dropChip(int col, ChipType player) {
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
        return this.size;//this.getBOARD_SIZE();
    }
    public Connect4Tile[][] getBoard(){
        return this.board;
    }

    public void setCell(int row, int col,ChipType c) {

       Connect4Tile tile = getTile(row,col);
       tile.setChip(c);

    }


    //TODO: temp name placeChip (i want to call it dropChip but do not want to remove Nicos work)
    /**
     * Attempts to drop a chip into the given column following the Connect 4 rules.
     * The chip will fall to the lowest available position or stack on top of a gravity chip.
     * Returns true if the chip was successfully placed, false if the column is full.
     *
     * @param col  the column index where the chip is to be dropped
     * @param chip the chip type to be dropped (normal or special)
     * @return true if the chip was placed successfully, false otherwise
     */

    public boolean placeChip(int col, ChipType chip) {
        // TODO: Implement actual drop logic
        return false;
    }
}
