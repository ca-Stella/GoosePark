package project.data.games.connect_four;

import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import project.data.authentication.User;

import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

public class Connect4Tile {

    private Connect4Board board;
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
    private Map<ChipType,Image> player_imgs;
    private Map<ChipType,Image> opponent_imgs;
    private Image tile_img;
    private int row;
    private int col;
    /***
     * Keeps track color of the chip.
     */
    private ChipType chip;

    public Connect4Tile(int row, int col, Map<ChipType,Image> player_images, Map<ChipType,Image> opponent_images, Image tile_img, ChipType player_chip){
        this.row = row;
        this.col = col;

        this.player_imgs = player_images;
        this.opponent_imgs = opponent_images;

        this.tile_img = tile_img;

        this.tile_view = new ImageView(tile_img);

        tile_view.setFitHeight(50);
        tile_view.setFitWidth(50);
        tile_view.setPreserveRatio(false);

        this.chip_view  = new ImageView();

        chip_view.setFitWidth(50);
        chip_view.setFitHeight(50);
        chip_view.setPreserveRatio(false);

        this.chip = ChipType.NONE;
        this.stackPane = new StackPane(tile_view,chip_view);
        this.stackPane.setPadding(new Insets(0));

    }
    @Override
    public String toString(){
        return String.format("[%d,%d,%s]",this.row,this.col,this.getChip());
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
            case GREEN-> chip_view.setImage(player_imgs.get(ChipType.GREEN));
            case RED -> chip_view.setImage(opponent_imgs.get(ChipType.RED));
            case NONE -> chip_view.setImage(null);
            case BOMB -> chip_view.setImage(player_imgs.get(ChipType.BOMB));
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

    //getter for chip view for hover function
    public ImageView getChip_view() {
        return chip_view;
    }
    //getter to get hollow png from array list that is private here
    public Map<ChipType,Image> getPlayerImages() {
        return player_imgs;
    }
    /**
     * Handles the click event for placing a GRAVITY chip.
     * This method is called when the player clicks on a tile while holding a GRAVITY chip.
     * The gravity chip will be placed exactly on the clicked tile if it is empty.
     *
     * @param mouseEvent The mouse click event
     * @param chip The chip to place (must be GRAVITY)
     */
    //TODO: rough need the game board created first for this work and to expand on lol (ｏ´_｀ｏ)
    public void onTileClickedGravity(MouseEvent mouseEvent, ChipType chip) {
        if (chip == ChipType.GRAVITY) {
            board.handlePlacementGravityChip(row, col, chip);
        }
    }

    /**
     * Hover functionality for tiles.
     * When it is a players turn and they hover over a tile:
     * - For grav
     */



}
