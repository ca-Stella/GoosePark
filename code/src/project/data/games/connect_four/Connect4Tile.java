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

/***
 * This class will handle all of the information required by a tile;
 * 1. Coordinates of "this" tile
 * 2. Image View
 * 3. Tile View
 * 4. Chip: current chip on the tile.
 * 5. Player: player or opponent;
 */
public class Connect4Tile {

    private Connect4Board board;
    private StackPane stackPane;
    private ImageView tile_view;
    private ImageView chip_view;
    //assets
    private Map<ChipType,Image> player_imgs;
    private Map<ChipType,Image> opponent_imgs;
    private Image tile_img; //in case we are changing tile images
    private int row;
    private int col;
    private ChipType chip; //current chip on this tile
    private Boolean isPlayer; //player or opponent?

    public Connect4Tile(int row, int col, Map<ChipType,Image> player_images, Map<ChipType,Image> opponent_images, Image tile_img){
        isPlayer = null;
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

    /**
     *
     * @return true for this is player, false for is opponent;
     */
    public Boolean getPlayer() {
        return isPlayer;
    }

    /***
     * gets most important info from tile and presents it as a string
     * @return String "[row,col,ChipType]"
     */
    @Override
    public String toString(){
        return String.format("[%d,%d,%s]",this.row,this.col,this.getChip());
    }

    /***
     * Return chip in this tile.
     * @return chip
     */
    public ChipType getChip() {
        return chip;
    }

    /**
     * Assigns a chip to this tile.
     * @param chip Chip kind.
     * @param isPlayer determines if we access player assets or opponent assets.
     */
    public void setChip(ChipType chip,Boolean isPlayer) {
        //keep player updated whenever you set a piece
        this.isPlayer = isPlayer;
        //select the collection of images to be used.
        Map<ChipType, Image> catalog = isPlayer == true ? catalog = player_imgs : opponent_imgs;
        this.chip = chip;
        if(isPlayer) {
            switch (chip) {
                case GREEN -> chip_view.setImage(catalog.get(ChipType.GREEN));
                case BOMB -> chip_view.setImage(catalog.get(ChipType.BOMB));
                case GRAVITY -> chip_view.setImage(catalog.get(ChipType.GRAVITY));
                case NOPE -> chip_view.setImage(catalog.get(ChipType.NOPE));
                case HOLLOW -> chip_view.setImage(catalog.get(ChipType.HOLLOW));
                case NONE -> this.chip_view.setImage(null);
            }
        } else {
            switch (chip) {
                case RED -> chip_view.setImage(catalog.get(ChipType.RED));
                case BOMB -> chip_view.setImage(catalog.get(ChipType.BOMB));
                case GRAVITY -> chip_view.setImage(catalog.get(ChipType.GRAVITY));
                case NOPE -> chip_view.setImage(catalog.get(ChipType.NOPE));
                case HOLLOW -> chip_view.setImage(catalog.get(ChipType.HOLLOW));
                case NONE -> this.chip_view.setImage(null);
            }
        }

    }
    /***
     * Check for empty tile
     * @return confirmation T/F if empty
     */
    public boolean isEmpty(){
        return chip == ChipType.NONE || chip == ChipType.HOLLOW;
    }

    /***
     *
     * @return row of this tile
     */
    public int getRow() {
        return row;
    }

    /***
     *
     * @return column of this tile
     */
    public int getCol() {
        return col;
    }

    /****
     *
     * @return Stackpane that holds tile and chip;
     */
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



}
