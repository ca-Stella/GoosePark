package project.data.games.connect_four;

import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import project.data.authentication.User;

import java.util.Objects;

public class Connect4Tile {

    /***
     * container for overlapping images (helps with management of images)
     */
    private StackPane stackPane;
    /**
     * current tile img: this makes more sense to make flexible in case of special features implemented like special
     * chips which can change the color of the tile.
     */
    private ImageView tile_view;

    /**
     * current chip image for this tile.
     */
    private ImageView chip_view;
    //assets
    private Image red_chip_img;
    private Image yellow_chip_img;
    private Image tile_img;
    private int row;
    private int col;
    /***
     * Keeps track color of the chip.
     */
    private ChipType chip;

    public Connect4Tile(Image red_chip_img, Image yellow_chip_img, Image tile_img, ChipType player_chip){

        this.red_chip_img = red_chip_img;
        this.yellow_chip_img = yellow_chip_img;
        this.tile_img = tile_img;

        this.tile_view = new ImageView(tile_img);

        tile_view.setFitHeight(45);
        tile_view.setFitWidth(45);

        this.chip_view  = new ImageView();

        chip_view.setFitWidth(45);
        chip_view.setFitHeight(45);

        this.chip = ChipType.NONE;
        this.stackPane = new StackPane(tile_view,chip_view);
        stackPane.setOnMouseClicked(e -> onTileClicked(player_chip));



    }

    public void onTileClicked(ChipType color) {
        setChip(color);

    }

    /**
     *  Updates the board, render for player.
     * @param chip takes a chip color to update board with the respective chip.
     */
    public void updateBoard(ChipType chip){
        this.chip = chip;
    }

    /***
     * Return chip in a tile.
     * @return chip
     */
    public ChipType getChip() {
        return chip;
    }
    public void setChip(ChipType chip) {
        this.chip = chip;
        switch (chip){
            case RED-> chip_view.setImage(red_chip_img);
            case YELLOW -> chip_view.setImage(yellow_chip_img);
            case NONE -> chip_view.setImage(null);
        }
    }
    /***
     * Check for empty tile
     * @return confirmation T/F if empty
     */
    public boolean isEmpty(){
        return chip == ChipType.NONE;
    }


    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }
    public StackPane getStackPane() {
        return stackPane;
    }

}
