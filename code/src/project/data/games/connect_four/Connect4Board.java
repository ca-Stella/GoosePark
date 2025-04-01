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
    private final int tile_size = 50;
    private final int size = 7;
    private final Connect4Tile[][] board = new Connect4Tile[size][size];
    private final int ROWS = size;
    private final int COLS = size;
    private ArrayList<Image> playerChips = new ArrayList<>();
    private ArrayList<Image> opponentChips = new ArrayList<>();
    private GridPane gripPane;
    private String recent_action;
    private Direction gravity_dir;

    public int getClk_row() {
        return clk_x;
    }

    public int getClk_col() {
        return clk_y;
    }

    //Mouse last click
    private int clk_x,clk_y;


    private ChipType player_chip;


    public Connect4Board(GridPane gp,ChipType player_chip){
        this.player_chip = player_chip;
        //load images
        //images follow same order for player and opponent plus the hollow chip.
        //player chip # = pc_#
        Image pc_1 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/GreenPlainC4Chip.png")));
        Image pc_2 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/GreenBombC4Chip.png")));
        Image pc_3 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/GreenGravityC4Chip.png")));
        Image pc_4 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/GreenNopeC4Chip.png")));
        Image pc_5 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/HollowC4Chip.png")));

        playerChips.addAll(Arrays.asList(pc_1,pc_2,pc_3,pc_4,pc_5));

        //opponent chip # = oc_#
        Image oc_1 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/RedPlainC4Chip.png")));
        Image oc_2 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/RedBombC4Chip.png")));
        Image oc_3 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/RedGravityC4Chip.png")));
        Image oc_4 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/RedNopeC4Chip.png")));

        opponentChips.addAll(Arrays.asList(oc_1,oc_2,oc_3,oc_4,pc_5));

        Image tile_img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/tile.png")));
        //end img load

        this.gripPane = gp;
        this.gravity_dir = Direction.DOWN;
        this.recent_action ="NONE";
        for (int i = 0; i < size ; i++) {
            for (int j = 0; j < size; j++) {
                this.board[i][j] = new Connect4Tile(i,j,playerChips,opponentChips,tile_img,player_chip);
                int x = i;
                int y = j;
                this.board[i][j].getStackPane().setOnMouseClicked(event -> storeOnClickCoordinates(x,y));
            }
        }
    }

    public ChipType getPlayer_chip() {
        return player_chip;
    }

    /***
     * Stores the coordinates of the oin click event
     * @param row
     * @param col
     */
    public void storeOnClickCoordinates(int row,int col){
        this.clk_x = row;
        this.clk_y = col;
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
     * Creates the string of the full board to be sent to the server it includes coordinates, chipType and type of action in the string
     * @return string of the board
     */
    public String packFullBoard(){
        return this.toString() + "," + this.recent_action.toString();
    }
    public void loadFullBoard(String board){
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

    /***
     * stores the latest move details. This is used to send the move to the server, and when we read from the server, we
     * can play the move on the opponent's screen and then enable him to play.
     * @param a  type of action, default chip drop, special chip drop, gravity, nothing
     * @param row
     * @param col
     */
    public void packLastMove(Action a,int row,int col){
        switch (a){
            case NONE -> {
                this.recent_action = a.toString();
            }
            case DEFAULT -> {
                this.recent_action = String.format("%s,%d", a.toString(),col);
            }
            case GRAVITY_CHANGE -> {
                this.recent_action = String.format("%s,%s",a.toString(),this.gravity_dir);
            }
            case GRAVITY_CHIP -> {
                this.recent_action = String.format("%s,%d,%d",a.toString(),row,col);
            }
            //TODO: UPDATE WITH OTHER SPECIAL MOVES... for now we will test this
        }
        System.out.println(recent_action);
    }

    /**
     * retrieves packedMove: which is the latest move done by player
     * @return latest move.
     */
    public String packedMove(){
        return this.recent_action;
    }

    /***
     * Interpretes different types of actions and triggers animations
     * @param move string containing Action + respective parameters for each action (i.e Gravity,Left -> meaning gravity
     * was changed to the left)
     */
    public void unpackMove(String move){
        //move conditions
        String[] move_con = move.split(",");
        Action a = Action.valueOf(move_con[0]);
        //possible parameters
        Direction g;
        int x;
        int y;

        switch (a){

            case GRAVITY_CHIP -> {

                x = Integer.parseInt(move_con[1]);//row
                y = Integer.parseInt(move_con[2]);//col

                handlePlacementGravityChip(x,y,ChipType.GRAVITY);
            }
            case DEFAULT -> {

                y = Integer.parseInt(move_con[1]);//col
                //TODO: we need a way to know the oponent player color: FOR NOW OPPONENT WILL BE RED
                //dropChipAnimation(y,ChipType.RED);
                dropChipAnimation(6,1,ChipType.RED);

            }
            case NONE -> {}
            case GRAVITY_CHANGE -> {
                g = Direction.valueOf(move_con[1]);
                //TODO: enable gravity
            }

        }


    }

    /***
     * Clumps all chips depending on gravity(UP, DOWN, RIGHT, LEFT).
     * @param dir Gravity Direction
     */
    public void applyGravity(Direction dir) {

        switch (dir){

            case UP -> {

                for (int col = 0; col < size; col++) {
                    int mtt = 0;  // Most top tile
                    for (int row = 0; row < size; row++) {
                        if (board[row][col].getChip() != ChipType.NONE) {
                            // Swap
                            if (mtt != row) {
                                board[mtt][col].setChip(board[row][col].getChip());
                                board[row][col].setChip(ChipType.NONE);
                            }
                            // Move mtt one position down after placing a chip
                            mtt++;
                        }
                    }
                }


            }
            case DOWN -> {

                for (int col = 0; col < size; col++) {
                    int mbt = size - 1;  // Most bottom tile
                    for (int row = size - 1; row >= 0; row--) {
                        if (board[row][col].getChip() != ChipType.NONE) {
                            if (mbt != row) {
                                board[mbt][col].setChip(board[row][col].getChip());
                                board[row][col].setChip(ChipType.NONE);
                            }
                            mbt--;
                        }
                    }
                }
            }
            case RIGHT -> {

                //SET GRAVITY: RIGHT
                for (int row = size-1; row >= 0; row--) {
                    int mrt = size-1;
                    for (int col= size-1; col >= 0 ; col--) {

                        if(board[row][col].getChip() != ChipType.NONE){
                            //swap
                            board[row][mrt].setChip(board[row][col].getChip());
                            board[row][col].setChip(ChipType.NONE);
                        }
                        mrt--;
                    }

                }

            }
            case LEFT -> {

                //SET GRAVITY: LEFT
                for (int row = size-1; row >= 0; row--) {
                    int mlt = 0;
                    for (int col= 0; col < size ; col++) {

                        if(board[row][col].getChip() != ChipType.NONE){
                            if(mlt != col){
                                //swap
                                board[row][mlt].setChip(board[row][col].getChip());
                                board[row][col].setChip(ChipType.NONE);
                            }
                            mlt++;
                        }
                    }
                }
            }
        }

    }


    //TODO: THIS IS PART OF DROP ANIMATION
    public void dropChipAnimation(int col, ChipType player) {
        //get starting location for the drop chip


        int targetRow = getBottom(col);
        if (targetRow == -1) return;

        ImageView fallingChip = new ImageView( player == ChipType.RED ? playerChips.getFirst() : opponentChips.getFirst() );
        fallingChip.toBack();
        fallingChip.setFitWidth(tile_size);
        fallingChip.setFitHeight(tile_size);

        double startX = gripPane.getLayoutX() + (col * tile_size)+10;
        double startY = 0;

        fallingChip.setLayoutX(startX);
        fallingChip.setLayoutY(startY);

        AnchorPane parent = (AnchorPane) gripPane.getParent();
        parent.getChildren().add(fallingChip);
        fallingChip.toBack();

        TranslateTransition drop = new TranslateTransition(Duration.millis(800), fallingChip);
        drop.setToY((targetRow * tile_size)+8 + gripPane.getLayoutY());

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

                //TODO: WHERE DO WE WNAT TRIGGER EVENTS FOR SPECIAL CHIPS
                triggerSpecialChip(finalRow, col, player);
            });

            bounce.play();
        });

        drop.play();
    }

    /***
     * This function creates an animation for any chip.
     * @param end_row   end row for the chip.
     * @param end_col   end col for the chip.
     * @param player    player chip type, this matters when animating opponent moves.
     */
    public void dropChipAnimation(int end_row,int end_col, ChipType player) {

        //create a container for the image and pass player img we assume red will always be player
        ImageView fallingChip = new ImageView( player == ChipType.RED ? playerChips.getFirst() : opponentChips.getFirst());

        fallingChip.toBack();
        fallingChip.setFitWidth(tile_size);
        fallingChip.setFitHeight(tile_size);

        //round to have perfect line up
        double startX = Math.round(gripPane.getLayoutX()) + (long) tile_size * end_col;
        //starting height same for all
        double startY = Math.round(gripPane.getLayoutY()) - tile_size;

        fallingChip.setLayoutX(startX);//25
        fallingChip.setLayoutY(startY);//-50
        //get parent container
        AnchorPane parent = (AnchorPane) gripPane.getParent();
        parent.getChildren().add(fallingChip);
        fallingChip.toBack();
        //init transition
        TranslateTransition drop = new TranslateTransition(Duration.millis(800), fallingChip);
        drop.setToY( tile_size + (end_row * tile_size) );
        System.out.println(String.format("%f",gripPane.getLayoutY()));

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
                //set chip
                board[end_row][end_col].setChip(player);

                //TODO: WHERE DO WE WNAT TRIGGER EVENTS FOR SPECIAL CHIPS
                triggerSpecialChip(end_row, end_col, player);
            });

            bounce.play();
        });

        drop.play();
    }

    public void dropChipAnimation(int col, int row, ChipType player, Direction direction) {
        int targetRow = row;
        int targetCol = col;

        // Calculate the target position based on the direction
        if (direction == Direction.DOWN) {
            targetRow = getBottom(col);
        } else if (direction == Direction.UP) {
            targetRow = getTop(col);
        } else if (direction == Direction.LEFT) {
            targetCol = getLeft(row);
        } else if (direction == Direction.RIGHT) {
            targetCol = getRight(row);
        }

        // If no valid target is found, return
        if (targetRow == -1 || targetCol == -1) {
            return;
        }

        // Create the falling chip image
        ImageView fallingChip = new ImageView(player == ChipType.RED ? playerChips.getFirst() : opponentChips.getFirst());
        fallingChip.toBack();
        fallingChip.setFitWidth(tile_size);
        fallingChip.setFitHeight(tile_size);

        // Initial position of the chip
        double startX = gripPane.getLayoutX() + (col * tile_size) + 10;
        double startY = gripPane.getLayoutY() + (row * tile_size) + 10;

        // Set the initial position based on the direction
        switch (direction) {
            case DOWN:
                startY = 0; // Start from the top
                break;
            case UP:
                startY = gripPane.getLayoutY() + 22.5 + (size - 2) * tile_size; // Start from the bottom
                break;
            case LEFT:
                startX = gripPane.getLayoutX() + (size - 2) * tile_size; // Start from the right
                break;
            case RIGHT:
                startX = 0; // Start from the left
                break;
        }

        // Set the calculated position
        fallingChip.setLayoutX(startX);
        fallingChip.setLayoutY(startY);

        // Add the chip to the parent container
        AnchorPane parent = (AnchorPane) gripPane.getParent();
        parent.getChildren().add(fallingChip);
        fallingChip.toBack();

        // Create the translation transition for the chip drop/move
        TranslateTransition drop = new TranslateTransition(Duration.millis(2000), fallingChip);
        switch (direction) {
            case DOWN:
                drop.setToY((targetRow * tile_size) + 8 + gripPane.getLayoutY());
                break;
            case UP:
                drop.setToY(-(targetRow * tile_size) + 8 + gripPane.getLayoutY());
                break;
            case LEFT:
                drop.setToX(-(tile_size*6));
                break;
            case RIGHT:
                drop.setToX((targetCol * tile_size) + 8 + gripPane.getLayoutX());
                break;
        }

        int finalRow = targetRow;
        int finalCol = targetCol;

        // Handle the drop completion with a bounce effect
        drop.setOnFinished(e -> {
            // Create a bounce effect when the chip lands
            ScaleTransition bounce = new ScaleTransition(Duration.millis(150), fallingChip);
            bounce.setFromY(1.0);
            bounce.setToY(1.2);
            bounce.setAutoReverse(true);
            bounce.setCycleCount(2);

            bounce.setOnFinished(ev -> {
                // Remove the animated chip and update the board state
                parent.getChildren().remove(fallingChip);
                board[finalRow][finalCol].setChip(player);

                //TODO: WHERE DO WE WNAT TRIGGER EVENTS FOR SPECIAL CHIPS
                triggerSpecialChip(finalRow, finalCol, player);
            });

            bounce.play();
        });

        // Play the drop animation
        drop.play();
    }

    /**
     * Used to determine the most-top row
     * @param col
     * @return row or -1 if column is full
     */
    private int getTop(int col) {
        for (int row = 0; row < size; row++) {
            if (board[row][col].getChip() == ChipType.NONE) {
                return row;
            }
        }
        return -1;  // No available space at the top
    }

    /**
     * Used to determine the most-right column
     * @param row
     * @return column or -1 if column is full
     */
    private int getRight(int row) {
        for (int col = size - 1; col >= 0; col--) {
            if (board[row][col].getChip() == ChipType.NONE) {
                return col;
            }
        }
        return -1;
    }

    /***
     * Used to determine the most-left column
     * @param row
     * @return column or -1 if column is full
     */
    private int getLeft(int row) {
        for (int col = 0; col < size; col++) {
            if (board[row][col].getChip() == ChipType.NONE) {
                return col;
            }
        }
        return -1;  // No available space on the left
    }
    /***
     * Used to determine the lowest available row in a column
     * @param col column
     * @return row index of bottom or -1 column full.
     */
    public int getBottom(int col) {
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
        //TODO: this will determine if a column is full when it returns -1, but it will have issues with gravity chips
        //TODO: IN CASE YOU WANT TO USE IT. ( ◐ o ◑ )
        int result = getBottom(col);
        return result == -1;
        //TODO: Check if chosen column is full
    }

    public void setGravity(Direction dir){
        this.gravity_dir = dir;
    }

    protected boolean isValidMove(){
        //TODO: this could be shown with UI since you are already implementing it just dont highlight columns that
        //TODO: are full.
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
    public String getAction(){return this.recent_action;}

    public void setTile(int row, int col,ChipType c) {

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
    public void handlePlacementNotGravityChip(int col, ChipType chip){
        //start from bottom of row going up (row 6 to 0)
        for (int row = ROWS - 1; row >= 0 ; row--) {
            //checks for empty tile
            if (board[row][col].isEmpty()) {
                //case 1: Column contains NO gravity Chip
                if (row == ROWS - 1 || board[row + 1][col].getChip() != ChipType.GRAVITY) {
                    dropChipAnimation(row,col,chip);
                    break;
                }
            } else if (board[row][col].getChip() == ChipType.GRAVITY) {
                //Case 2: gravity chip in column stack piece on top
                //check within board dimensions (ie gravity chip isnt in top row)
                //check piece above chip is empty
                if((row - 1) >= 0 && board[row - 1][col].isEmpty()){
                    //add chip above gravity piece
                    dropChipAnimation(row - 1,col,chip);
                    //TODO: reminder dropChipAni should work also for anti gravity chip
                }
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

    //TODO: Special chip EVENTS HERE

    /**
     * Triggers the Bomb Chip's special effect.
     *
     * When a Bomb chip is placed, it will:
     * 1. Remove (clear) all surrounding chips within a 1-tile radius,
     *    including diagonals (up to 8 tiles).
     * 2. After clearing, the Bomb chip will attempt to drop down by exactly
     *    one row if the tile directly below it is empty.
     *
     * @param bombRow the row index where the bomb chip is currently placed
     * @param bombCol the column index where the bomb chip is currently placed
     */

    public void triggerBomb(int bombRow, int bombCol){
        //1. handle explosion --> remove/clear chips in radius around bomb 3x3 area
        /*
        C N C       [-1 , -1] [-1, 0] [-1, 1]
        C B C       [0 , -1]  [0, 0]  [0, 1]
        C C C       [1 , -1]  [1, 0]  [1, 1]
         */

        //start from 1 row above bombRow go for 3 itertation -1 0 1
        for (int diffRow = -1; diffRow <= 1; diffRow++) {
            //start from 1 column left of bombCol
            for (int diffCol = -1; diffCol <= 1; diffCol++) {
                //get rows surrounding the bomb
                int row = bombRow + diffRow;
                //get columns surrounding bomb
                int col = bombCol + diffCol;

                //check with board dimensions
                if (row >= 0 && row < ROWS && col >= 0 && col < COLS ) {
                    //skip itself ie dont remove bomb
                    if (!(row == bombRow && col == bombCol)){
                        //replace with empty chip
                        board[row][col].setChip(ChipType.NONE);
                    }
                }
            }
        }

        //2. If possible move bomb chip down 1
        if (bombRow + 1 < ROWS) {
            if (board[bombRow + 1][bombCol].getChip() == ChipType.NONE) {
                //move bomb down
                board[bombRow][bombCol].setChip(ChipType.NONE);
                board[bombRow + 1][bombCol].setChip(ChipType.BOMB);
            }
        }
    }

    //TODO: BUGGGGGGG aftter bomb goes off...it doesnt allow placement of more chips on top(╥﹏╥) in the bomb radius
    //TODO : sides are okay BUT NOT TOP TT

    private void triggerSpecialChip(int row, int col, ChipType chip){
        //trigger bomb if placed chip was bomb
        if (chip == ChipType.BOMB) {
            triggerBomb(row, col);
        //if a bomb is placed ontop of another bomb ... make sure it removes the bomb AND they do not stack
        } else if (board[row + 1][col].getChip() == ChipType.BOMB) {
            triggerBomb(row, col);
        }

        //pull pieces down that mightve been affetced by bomb
        applyGravity(Direction.DOWN);
    }
}