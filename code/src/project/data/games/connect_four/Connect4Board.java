package project.data.games.connect_four;

import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.SnapshotParameters;
import javafx.scene.SnapshotResult;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import project.data.games.AbstractBoard;
import project.net.Client;

import java.util.*;

public class Connect4Board extends AbstractBoard {
    private final int tile_size = 50;
    private final int size = 7;
    private final Connect4Tile[][] board = new Connect4Tile[size][size];

    private Connect4Tile[][] helper;
    private final int ROWS = size;
    private final int COLS = size;

    //TODO this is not being used so consider deleting
    public Map<ChipType, Image> getPlayerChips() {
        return playerChips;
    }

    private final Map<ChipType,Image> playerChips = new HashMap<ChipType, Image>();

    //TODO this is not being used so consider deleting
    public Map<ChipType, Image> getOpponentChips() {
        return opponentChips;
    }

    private final Map<ChipType,Image> opponentChips = new HashMap<>();

    //TODO this is not being used so consider deleting
    public GridPane getGridPane() {
        return gridPane;
    }

    public void setGridPane(GridPane gridPane) {
        this.gridPane = gridPane;
    }

    private GridPane gridPane;

    //TODO this is not being used so consider deleting
    public ImageView getBoardImgView() {
        return boardImgView;
    }

    public void setBoardImgView(ImageView boardImgView) {
        this.boardImgView = boardImgView;
    }

    private  ImageView boardImgView;
    private String recent_action;
    private Direction gravity_dir;
    private boolean isTesting = false;

    public int getClk_row() {
        return clk_x;
    }

    public int getClk_col() {
        return clk_y;
    }

    //Mouse last click
    private int clk_x,clk_y;


    private ChipType player_chip;


    public Connect4Board(){

        //local player is always green
        this.player_chip = ChipType.GREEN;//player_chip;
        //load images
        //images follow same order for player and opponent plus the hollow chip.
        //player chip # = pc_#
        Image pc_1 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/GreenPlainC4Chip.png")));
        Image pc_2 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/GreenBombC4Chip.png")));
        Image pc_3 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/GreenGravityC4Chip.png")));
        Image pc_4 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/GreenNopeC4Chip.png")));
        Image pc_5 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/HollowC4Chip.png")));
        playerChips.put(ChipType.GREEN,pc_1);
        playerChips.put(ChipType.BOMB,pc_2);
        playerChips.put(ChipType.GRAVITY,pc_3);
        playerChips.put(ChipType.HOLLOW,pc_5);
        playerChips.put(ChipType.NONE,null);

        //opponent chip # = oc_#
        Image oc_1 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/RedPlainC4Chip.png")));
        Image oc_2 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/RedBombC4Chip.png")));
        Image oc_3 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/RedGravityC4Chip.png")));
        Image oc_4 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/RedNopeC4Chip.png")));

        opponentChips.put(ChipType.RED,oc_1);
        opponentChips.put(ChipType.BOMB,oc_2);
        opponentChips.put(ChipType.GRAVITY,oc_3);
        opponentChips.put(ChipType.HOLLOW,pc_5);
        opponentChips.put(ChipType.NONE,null);

        Image tile_img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/tile_2.png")));
        //end img load

//        this.gridPane = gp;
//        this.boardImgView = iv;
        this.gravity_dir = Direction.DOWN;
        this.recent_action ="NONE";
        for (int i = 0; i < size ; i++) {
            for (int j = 0; j < size; j++) {
                this.board[i][j] = new Connect4Tile(i,j,playerChips,opponentChips,tile_img);
                int x = i;
                int y = j;
                this.board[i][j].getStackPane().setOnMouseClicked(event -> storeOnClickCoordinates(x,y));
                this.board[i][j].getStackPane().setPadding(Insets.EMPTY);
            }
        }


    }
    //TODO this is not being used so consider deleting
    public ChipType getPlayer_chip() {
        return player_chip;
    }

    /***
     * Stores the coordinates of the on click event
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
        StringBuilder sb = new StringBuilder();
        for (Connect4Tile[] tiles : board) {
            for (Connect4Tile tile : tiles) {
                if (tile.getChip() == ChipType.GREEN) {
                    sb.append("  GREEN  ");
                }
                else if (tile.getChip() == ChipType.RED){
                    sb.append("   RED   ");
                }
                else if (tile.getChip() == ChipType.BOMB){
                    sb.append("  BOMB   ");
                } else if (tile.getChip() == ChipType.GRAVITY) {
                    sb.append(" GRAVITY ");
                }
                else {
                    sb.append(" ------- ");
                }
            }
            sb.append("\n");
        }

        return sb.toString();
    }

    /**
     * This method returns the board with each tile being a boolean value from the player's perspective.
     * @return returns the board.
     */
    public String playerPerTile(){
        StringBuilder sb = new StringBuilder();
        for (Connect4Tile[] tiles : board) {
            for (Connect4Tile tile : tiles) {
                if (tile.getPlayer() == null){
                    sb.append(" --NULL-- ");
                }
                else if (tile.getPlayer()) {
                    sb.append(" --TRUE-- ");
                }
                else if (!tile.getPlayer()){
                    sb.append(" --FALSE- ");
                }
                else {sb.append(" --ERROR- ");}  //TODO this is not needed as .getPlayer() can only return null true false
            }
            sb.append("\n");
        }

        return sb.toString();
    }

    /**
     * This method returns the board but each tile is the visibility of the player.
     * @return returns the board.
     */
    public String visibilityPerTile(){
        StringBuilder sb = new StringBuilder();
        for (Connect4Tile[] tiles : board) {
            for (Connect4Tile tile : tiles) {
                if (tile.getStackPane().getChildren().get(1).isVisible()){
                    sb.append(" --TRUE-- ");
                }
                else {sb.append(" --FALSE- ");}
            }
            sb.append("\n");
        }

        return sb.toString();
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
            case DEFAULT, BOMB -> {
                this.recent_action = String.format("%s,%d", a.toString(),col);
            }
            case GRAVITY_CHANGE -> {
                this.recent_action = String.format("%s,%s",a.toString(),this.gravity_dir);
            }
            case GRAVITY_CHIP -> {
                this.recent_action = String.format("%s,%d,%d",a.toString(),row,col);
            }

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
    public void unpackMove(String move,Runnable function){
        //move conditions
        String[] move_con = move.split(",");
        Action a = Action.valueOf(move_con[0]);
        //possible parameters                       //TODO this would be a controller test because it doesn't return
        Direction g;                                //TODO anything and it just runs an animation which I can't test
        int x;
        int y;

        switch (a){
            case GRAVITY_CHIP -> {
                x = Integer.parseInt(move_con[1]);//row
                y = Integer.parseInt(move_con[2]);//col
                placeGravityChip(x,y,false,function);
            }
            case DEFAULT -> {
                y = Integer.parseInt(move_con[1]);//col
                if(!isColumnFull(y)) {
                    dropChipAnimation(y, ChipType.RED, false,true,function);
                }
            }
            case BOMB -> {
                y = Integer.parseInt(move_con[1]);//col
                if(!isColumnFull(y)) {
                    dropChipAnimation(y, ChipType.BOMB, false,true,function);
                }
            }
            case NONE -> {}
            case GRAVITY_CHANGE -> {
                g = Direction.valueOf(move_con[1]);
                setGravity(g);
                applyGravityRotation(g, function);
            }
        }
    }

    /***
     * Clumps all chips depending on gravity(UP, DOWN, RIGHT, LEFT).
     * @param dir Gravity Direction
     */
    public void applyGravity(Direction dir) {


        //Only Up/Down support gravity chip
        switch (dir){

            case UP -> {

                    for (int col = 0; col < size; col++) {
                        int mtt = 0;  // Most top tile

                        for (int row = 0; row < size; row++) {
                            // Gravity chip itself never moves
                            if (board[row][col].getChip() == ChipType.GRAVITY) {
                                mtt = row + 1;  // Skip gravity chip
                                continue;
                            }

                            // If the current chip is not NONE
                            if (board[row][col].getChip() != ChipType.NONE) {
                                // Move as far up as possible unless blocked by a gravity chip
                                if (mtt != row) {
                                    board[mtt][col].setChip(board[row][col].getChip(), board[row][col].getPlayer());
                                    board[row][col].setChip(ChipType.NONE, null);
                                }

                                // If we move a chip to a position and the next position is a gravity chip, stop
                                if (mtt + 1 < size && board[mtt + 1][col].getChip() == ChipType.GRAVITY) {
                                    mtt = row + 1;  // Move mtt to the position just below the gravity chip
                                } else {
                                    mtt++;  // Move mtt one position down after placing the chip
                                }
                            }
                        }
                    }

            }
            case DOWN -> {
                for (int col = 0; col < size; col++) {
                    int mbb = size - 1;  // Most bottom tile

                    for (int row = size - 1; row >= 0; row--) {
                        // Gravity chip itself never moves
                        if (board[row][col].getChip() == ChipType.GRAVITY) {
                            mbb = row - 1;  // Skip gravity chip
                            continue;
                        }

                        // If the current chip is not NONE
                        if (board[row][col].getChip() != ChipType.NONE) {
                            // Move as far down as possible unless blocked by a gravity chip
                            if (mbb != row) {
                                board[mbb][col].setChip(board[row][col].getChip(), board[row][col].getPlayer());
                                board[row][col].setChip(ChipType.NONE, null);
                            }

                            // If we move a chip to a position and the next position is a gravity chip, stop moving further
                            if (mbb - 1 >= 0 && board[mbb - 1][col].getChip() == ChipType.GRAVITY) {
                                mbb = row - 1;  // Move mbb to the position just above the gravity chip
                            } else {
                                mbb--;  // Move mbb one position up after placing the chip
                            }
                        }
                    }
                }
            }

            case RIGHT -> {

                //SET GRAVITY: RIGHT
                for (int row = size-1; row >= 0; row--) {
                    int mrt = size-1;
                    for (int col= size-1; col >= 0 ; col--) {

                        if(board[row][col].getChip() != ChipType.NONE &&board[row][col].getChip() != ChipType.GRAVITY){
                            //swap
                            if (mrt != col) {
                                board[row][mrt].setChip(board[row][col].getChip(),board[row][col].getPlayer());
                                board[row][col].setChip(ChipType.NONE,null);
                            }
                            mrt--;
                        }
                    }

                }

            }
            case LEFT -> {

                //SET GRAVITY: LEFT
                for (int row = size-1; row >= 0; row--) {
                    int mlt = 0;
                    for (int col= 0; col < size ; col++) {

                        if(board[row][col].getChip() != ChipType.NONE &&board[row][col].getChip() != ChipType.GRAVITY){
                            if(mlt != col){
                                //swap
                                board[row][mlt].setChip(board[row][col].getChip(),board[row][col].getPlayer());
                                board[row][col].setChip(ChipType.NONE,null);
                            }
                            mlt++;
                        }
                    }
                }
            }
        }


    }

    /***
     * after gravity is set it rotates the board so that the
     */
    public void applyGravityRotation(Direction dir, Runnable function){
        if(dir != Direction.DOWN) {
            //create snapshot
            SnapshotParameters param = new SnapshotParameters();
            //transparent background
            param.setFill(Color.TRANSPARENT);       //TODO controller test because it uses fxml stuff
            gridPane.setVisible(true);
            gridPane.layout();
            Platform.runLater(() -> {
                WritableImage snapshot = gridPane.snapshot(param, null);
                gridPane.setVisible(false);
                boardImgView.setImage(snapshot);

                switch (dir) {
                    case RIGHT -> {
                        rotateBoardClockwise(90);
                        animateRotation(boardImgView, 90.0,function);

                    }
                    case LEFT -> {
                        rotateBoardClockwise(270);
                        animateRotation(boardImgView, -90.0,function);

                    }
                    case DOWN -> {
                        //boardImgView.setImage(null);
                        //animateGravityDown();
                    }//no rotation
                    case UP -> {
                        rotateBoardClockwise(180);
                        animateRotation(boardImgView, 180.0,function);

                    }
                }
            });

        } else {
            //gravity is down so skip rotations and continue turn
            function.run();
        }

    }

    /***
     * This is a Back-End function which updates the chips of the board by an angle 90,180 or 270
     * @param angle
     */
    public void rotateBoardClockwise(int angle) {

            Connect4Tile[][] rotatedBoard = new Connect4Tile[size][size];
            // Initialize the rotated board with empty tiles
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    rotatedBoard[row][col] = new Connect4Tile(row, col, playerChips, opponentChips, null);
                    rotatedBoard[row][col].setChip(ChipType.NONE, null); // Initialize with NONE
                }
            }



            // Normalize the angle to be between 0 and 360
            angle = angle % 360;
            if (angle < 0) {
                angle += 360;
            }

            // Determine the new positions based on the angle
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    int newRow = row;
                    int newCol = col;

                    // Apply rotation logic
                    switch (angle) {
                        case 90: // Clockwise 90 degrees
                            newRow = col;
                            newCol = size - 1 - row;
                            break;
                        case 180: // Clockwise 180 degrees
                            newRow = size - 1 - row;
                            newCol = size - 1 - col;
                            break;
                        case 270: // Clockwise 270 degrees or -90
                            newRow = size - 1 - col;
                            newCol = row;
                            break;
                        case 0: // No rotation
                            newRow = row;
                            newCol = col;
                            break;
                        default:
                            throw new IllegalArgumentException("Unsupported angle: " + angle);
                    }

                    // Copy the chip and player to the new position
                    ChipType chip = getTile(row, col).getChip();
                    Boolean isPlayer = getTile(row, col).getPlayer();

                    rotatedBoard[newRow][newCol].setChip(chip, isPlayer);
                }
            }
        //keep a copy of the helper boar for start locations
        this.helper = rotatedBoard;
            // Update the original board with the rotated board
        Boolean isPlayer;
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    ChipType chip = rotatedBoard[row][col].getChip();
                    // Set the chip to the new position
                    setTile(row, col, chip, rotatedBoard[row][col].getPlayer());

                    //make chip invisible
                    if(rotatedBoard[row][col].getChip() != ChipType.NONE) {
                        //getTile(row, col).getStackPane().getChildren().get(1).setVisible(false);
                    }
                    if(rotatedBoard[row][col].getChip() == ChipType.GRAVITY /*|| (rotatedBoard[row][col].getChip() != ChipType.NONE && row == 6)*/){
                        //always visible
                        getTile(row, col).getStackPane().getChildren().get(1).setVisible(true);
                    }

                }
            }

        //pull everything down end locations found!
        applyGravity(Direction.DOWN);
        //hide everything that will be animated
        for (int row = size - 1; row >= 0; row--) {
            for (int col = 0; col < size; col++) {
                //hide anything that will be animated
                if (board[row][col].getChip() != ChipType.NONE && board[row][col].getChip() != ChipType.HOLLOW && board[row][col].getChip() != ChipType.GRAVITY) {
                    board[row][col].getStackPane().getChildren().get(1).setVisible(false);
                }
            }
        }
        System.out.println();
    }

    public String printBoard(){
        return this.toString() + "," + this.recent_action;
    }

    /**
     * Rotates the given ImageView by the specified angle with animation.
     * @param imageView The ImageView to be rotated.
     * @param angle The angle to rotate by (positive for clockwise).
     */
    private void animateRotation(ImageView imageView, double angle,Runnable function) {

        gridPane.setVisible(false);

        RotateTransition rotateTransition = new RotateTransition(Duration.seconds(1), imageView);
        rotateTransition.setByAngle(angle);
        rotateTransition.setCycleCount(1);
        rotateTransition.setAutoReverse(false);         //TODO controller test
        rotateTransition.setOnFinished(e -> {

            gridPane.setVisible(true);
            imageView.setImage(null);
            //reset image view rotation for a new rotation
            imageView.setRotate(0);
            animateGravityDown(function);
        });

        //start animation
        rotateTransition.play();
    }


    private void animateGravityDown(Runnable function){
        //Bottom up always
        for (int col = size-1; col >= 0; col--) {
            int found = 0;
            for (int row = size-1; row >=0; row--) {            //TODO controller test

                if(helper[row][col].getChip() != ChipType.NONE && helper[row][col].getChip() != ChipType.GRAVITY){
                    //check if it can actually move


                    int end_row = getDropRowGravity(row,col,true) - found;

                    //int end_row = getDropRow(row,col);
                    //ensure chips that will go against physics or outside of board are never animated
                    if(end_row <= 0){
                        end_row = row;
                    }
                    //can get this from board since its just invisible but there!
                    ChipType ct = helper[row][col].getChip();
                    Boolean player = helper[row][col].getPlayer();

                    //do not animate chips which are already at the bottom
                    if(row < end_row) {
                        int finalEnd_row = end_row;
                        int finalCol = col;
                        dropChipAnimation(row, col, end_row, col, ct, player, true,false,()-> enableVisibilityTile(finalEnd_row, finalCol));
                        found++; // chips found
                    }
                    else{board[end_row][col].getStackPane().getChildren().get(1).setVisible(true);}

                }

            }

        }
        //this has worked since for gravity we don't need to wait for all to finish animating;
        function.run();
    }

    /***
     * Helper function to enable tiles, used in Gravity animations since tiles are invisible.
     * @param row
     * @param col
     */
    private void enableVisibilityTile(int row, int col){
        board[row][col].getStackPane().getChildren().get(1).setVisible(true);   //TODO controller test
    }


    /***
     * variant that supports function call.
     * @param col
     * @param chipType
     * @param isPlayer
     * @param isUnpack
     * @param function
     */
    //TODO controller test
    public void dropChipAnimation(int col,ChipType chipType,Boolean isPlayer,boolean isUnpack, Runnable function){
        int row = getDropRow(col);
        dropChipAnimation(-1,-1,row,col,chipType,isPlayer,false,isUnpack,function);
    }

    //TODO this is not being used so consider deleting
    public void dropChipAnimation(int col,ChipType chipType,Boolean isPlayer,boolean isUnpack){
        int row = getDropRow(col);
        dropChipAnimation(-1,-1,row,col,chipType,isPlayer,false,isUnpack,null);
    }
    /***
     * drop chip animation for adding newchips to the board aka: animates from outside the board
     * @param end_row
     * @param end_col
     * @param chipType
     * @param isPlayer
     */
    //TODO controller test another drop chip animation?
    public void dropChipAnimation(int end_row,int end_col, ChipType  chipType, Boolean isPlayer,Runnable function){
        dropChipAnimation(-1,-1,end_row,end_col,chipType,isPlayer,false,false,function);
    }
    /***
     * drop chip animation for adding newchips to the board aka: animates from outside the board
     * @param end_row
     * @param end_col
     * @param chipType          //TODO this is not being used so consider deleting
     * @param isPlayer
     */
    public void dropChipAnimation(int end_row,int end_col, ChipType  chipType, Boolean isPlayer){
        dropChipAnimation(-1,-1,end_row,end_col,chipType,isPlayer,false,false,null);
    }
    /***
     * Animate Chip from start to end location.
     * @param str_row   start row of chip.
     * @param str_col   start column of chip.
     * @param end_row   end row for the chip.
     * @param end_col   end col for the chip.
     * @param chipType  type of chip.(if chip is not special, then chip type must match the color of player)
     * @param isPlayer  enables player resources, if false enables opponent resources.
     * @param isGravityAnimation used to disable pakcing of Actions.
     */
    //TODO controller test another another drop chip animation?
    private void dropChipAnimation(int str_row,int str_col,int end_row,int end_col, ChipType  chipType, Boolean isPlayer,boolean isGravityAnimation, boolean isUnpack, Runnable onAnimationEnd) {
        ImageView fallingChip;
        if(isPlayer == null){
            return;
        }
        else if (isPlayer) {
            //create a container for the image and pass player img we assume red will always be player
            fallingChip = new ImageView(playerChips.get(chipType));
        }
        else {
            fallingChip = new ImageView(opponentChips.get(chipType));
        }

        fallingChip.toBack();
        fallingChip.setFitWidth(tile_size);
        fallingChip.setFitHeight(tile_size);
        double startX,startY;
        //spawning new chips for the board
        if (str_row == -1 && str_col == -1) {
            //round to have perfect line up
            startX = Math.round(gridPane.getLayoutX()) + (long) tile_size * end_col;
            //starting height same for all
            startY = Math.round(gridPane.getLayoutY()) - tile_size;
        }
        //when you know start and end.
        else {

            startX = Math.round(gridPane.getLayoutX()) + (long) tile_size * end_col;
            startY = Math.round(gridPane.getLayoutY()) + (long) tile_size * str_row;
        }

        fallingChip.setLayoutX(startX);//25
        fallingChip.setLayoutY(startY);//-50
        //get parent container
        AnchorPane parent = (AnchorPane) gridPane.getParent();
        parent.getChildren().add(fallingChip);
        fallingChip.toBack();
        //calculate distance and correct time to apply gravity

        double distance_2 = Math.abs((end_row *tile_size)-tile_size - (str_row * tile_size)-tile_size);
        double acceleration = 9.81*tile_size;
        double time = Math.sqrt((2*distance_2) / acceleration);

        //init transition
        TranslateTransition drop = new TranslateTransition(Duration.seconds(time), fallingChip);
        if (str_row == -1 && str_col == -1) {
            drop.setToY(tile_size + (end_row * tile_size));
        } else {
            drop.setToY(((end_row-str_row) * tile_size));
        }


        drop.setOnFinished(e -> {

            TranslateTransition bounceUpwards = new TranslateTransition(Duration.seconds((time/4) ), fallingChip);
            double bounce_distance = distance_2 - (distance_2 / ((end_row-str_row) * tile_size)-90);
            if((end_row-str_row) < 2){
                bounce_distance = distance_2 - (distance_2 / ((end_row-str_row) * tile_size));
            }
            bounceUpwards.setToY(bounce_distance);      // Ending Y position
            bounceUpwards.setCycleCount(2);  // Run only once
            bounceUpwards.setAutoReverse(true);  // No reverse motion


            bounceUpwards.setOnFinished(e_b -> {
                    // rmv animated chip
                    parent.getChildren().remove(fallingChip);

                    if (!isGravityAnimation && !isUnpack) {
                        //set chip
                        board[end_row][end_col].setChip(chipType, isPlayer);
                        Action a = Action.DEFAULT;
                        switch (chipType) {
                            case BOMB -> {
                                a = Action.BOMB;
                                packLastMove(a, end_row, end_col);
                                Client.sendMove(packedMove());
                            }
                            case GRAVITY -> {
                                a = Action.GRAVITY_CHIP;
                                packLastMove(a, end_row, end_col);
                                Client.sendMove(packedMove());
                            }
                            case HOLLOW -> {
                            }
                            default -> {
                                a = Action.DEFAULT;
                                packLastMove(a, end_row, end_col);
                                Client.sendMove(packedMove());
                            }
                        }

                        switch (chipType) {
                            case BOMB -> {
                                triggerSpecialChip(end_row, end_col, chipType, isPlayer);
                            }
                        }

                    } else if(isGravityAnimation) {
                        //after gravity animation make chips visible
                        board[end_row][end_col].getStackPane().getChildren().get(1).setVisible(true);
                        //set chip
                        //board[end_row][end_col].setChip(chipType, isPlayer);
                    }
                    if(isUnpack) {
                        //set chip after unpack
                        board[end_row][end_col].setChip(chipType, isPlayer);
                        //ALL SPECIAL CHIPS CAN GO HERE
                        switch (chipType) {
                            case BOMB -> {
                                triggerSpecialChip(end_row, end_col, chipType, isPlayer);
                            }
                        }
                    }
                    //callback function: allows us to better control things from game;
                    if(onAnimationEnd != null){
                    onAnimationEnd.run();
                    }

            });
            bounceUpwards.play();
        });

        drop.play();
    }


    /**
     * Gets the row index where a chip can be dropped in the specified column.
     * Takes into account gravity chips. If a gravity chip exists in the column,
     * the chip will be placed above the gravity chip if space is available.
     *
     * @param col the column index to check
     * @return the row index where the chip can be placed, or -1 if the column is full
     */
    public int getDropRow(int col) {
       return getDropRow(-1,col);
    }
    /**
     * Gets the row index where a chip can be dropped in the specified column.
     * Takes into account gravity chips. If a gravity chip exists in the column,
     * the chip will be placed above the gravity chip if space is available.
     * if the chip is below the gravity chip, it will just fall.
     * @param starting_row from which the chip is falling from.
     * @param col the column index to check
     * @return the row index where the chip can be placed, or -1 if the column is full
     */
    //TODO: UPDATE UNDO CHANGES HERE
    public int getDropRow(int starting_row,int col) {
        int topmostGravity = -1;

        //find the highest gravity chip in the column
        for (int row = ROWS - 1; row >= 0; row--) {
            ChipType chip = board[row][col].getChip();

            if (chip == ChipType.GRAVITY ) {
                //get highest most grav chip
                topmostGravity = row;
            }
        }

        // at least one grav chip in column
        if ((topmostGravity != -1 ) && (starting_row < topmostGravity)) {
            for (int above = topmostGravity - 1; above >= 0; above--) {
                if (board[above][col].isEmpty()) {
                    return above;
                }
            }
            // nothing above the gravity chip is empty
            return -1;
        }

        // No gravity chips found — fall to lowest open spot
        for (int row = ROWS - 1; row >= 0; row--) {
            ChipType chip = board[row][col].getChip();
            if (chip == ChipType.NONE || chip == ChipType.HOLLOW) {
                return row;
            }
        }
        // column full
        return -1;
    }

    //TODO test cases for this but I have no idea how this runs
    public int getDropRowGravity(int starting_row,int col,boolean ignoreInvisible) {
        int topmostGravity = -1;

        //find the highest gravity chip in the column
        for (int row = ROWS - 1; row >= 0; row--) {
            ChipType chip = board[row][col].getChip();

            if (chip == ChipType.GRAVITY) {
                //get highest most grav chip
                topmostGravity = row;               //TODO should this not break the loop? just a question
            }
        }

        // at least one grav chip in column
        if ((topmostGravity != -1 ) && (starting_row < topmostGravity)) {
            for (int above = topmostGravity - 1; above >= 0; above--) {
                ChipType chip = board[above][col].getChip();
                if (chip == ChipType.NONE || chip == ChipType.HOLLOW ) {
                    return above;
                }
                if (ignoreInvisible && !board[above][col].getStackPane().getChildren().get(1).isVisible()) {
                    return above;
                }
            }
            // nothing above the gravity chip is empty
            return -1;
        }
        //normal grav and ignore invisible
        for (int row = ROWS - 1; row >= 0; row--) {
            ChipType chip = board[row][col].getChip();
            if (chip == ChipType.NONE) {
                return row;
            }
            if (ignoreInvisible && !board[row][col].getStackPane().getChildren().get(1).isVisible()) {
                return row;
            }
        }
        // column full
        return -1;
    }


    /**
     * Sets the testing mode for the board.
     * When enabled, bypasses animations for chip placement during tests.
     * literally just for drop piece since i call dropchipanimation
     *
     * @param testing true to enable testing mode, false otherwise
     */
    public void setTesting(boolean testing){
        this.isTesting = testing;
    }


    /**
     * Drops a chip into the specified column according to Connect 4 gravity rules.
     * If in testing mode, it directly sets the chip without animation.
     *
     * @param col      the column index where the chip should be dropped
     * @param chip     the type of chip being dropped
     * @param isPlayer true if the chip belongs to the player; false if opponent
     */
    public void dropPiece(int col, ChipType chip, Boolean isPlayer,Runnable function){
        if (chip != ChipType.GRAVITY) {
            int row = getDropRow(col);
            if (row != -1) {
                if (isTesting){
                    setTile(row, col, chip, isPlayer);
                }else {
                    dropChipAnimation(row, col, chip, isPlayer,function);
                }
            }
        }
    }


    /**
     * Places a gravity chip at the specified location if the tile is empty.
     * Also updates the stored coordinates and packs the move for network sending.
     *
     * @param row      the row index to place the gravity chip
     * @param col      the column index to place the gravity chip
     * @param isPlayer true if the chip belongs to the player; false if opponent
     */
    public void placeGravityChip(int row, int col, Boolean isPlayer,Runnable function){
        if (getTile(row, col).isEmpty()) {
            setTile(row, col, ChipType.GRAVITY, isPlayer);
            packLastMove(Action.GRAVITY_CHIP, row, col);
            storeOnClickCoordinates(row, col);
            if (function != null) {     //required for testing
                function.run();
            }
        }
    }


    /**
     * Checks if the specified column is full.
     *
     * @param col the column index to check
     * @return true if the column is full; false otherwise
     */
    boolean isColumnFull(int col){
        if (board[0][col].isEmpty()){
            return false;
        }
        return true;
    }

    public void setGravity(Direction dir){
        this.gravity_dir = dir;
    }

    public Direction getGravity(){
        return this.gravity_dir;
    }

    public int getBoardSize(){
        return this.size;
    }
    public Connect4Tile[][] getBoard(){
        return this.board;
    }
    public String getAction(){return this.recent_action;}
    /***
     * Helper function for setTile();
     * @param col board column
     * @param row board row
     * @return Tile
     */
    public Connect4Tile getTile(int row, int col){
        return board[row][col];
    }
    /***
     * sets the value of the tile.
     * @param row
     * @param col
     * @param c chipType
     * @param isPlayer  player or opponent?
     */
    public void setTile(int row, int col,ChipType c,Boolean isPlayer) {

       Connect4Tile tile = getTile(row,col);
       tile.setChip(c,isPlayer);

    }

    /**Special chip EVENTS HERE
     * (,,>ヮ<,,)!
     * ♡⸜(˶˃ ᵕ ˂˶)⸝♡
     */


    /**
     * Applies vertical gravity to a specific column, causing all non-empty,
     * non-gravity chips to fall to the lowest available positions in the column.
     *
     * Gravity chips remain fixed in their positions and act as barriers — chips
     * cannot pass through or move past them. Hollow and empty tiles are ignored.
     *
     * @param col the index of the column on which gravity should be applied
     */
    public void applyGravityToColumn(int col){
        int writeRow = ROWS - 1;
        for (int readRow = ROWS - 1; readRow >= 0; readRow--) {
            ChipType chip = board[readRow][col].getChip();
            Boolean player = board[readRow][col].getPlayer();

            //move all chips down EXCEPT gravity and empty ones
            if (chip != ChipType.GRAVITY && chip != ChipType.HOLLOW && chip != ChipType.NONE) {
                if (writeRow != readRow) {
                    setTile(writeRow, col, chip, player);
                    //clear position of old tile
                    setTile(readRow, col, ChipType.NONE, true);
                }
                writeRow--;
            } else if (chip == ChipType.GRAVITY) {
                writeRow = readRow - 1;
            }
        }
    }


    /**
     * Triggers the Bomb Chip's special effect.
     * When a Bomb chip is placed, it will:
     * 1. Remove (clear) all surrounding chips within a 1-tile radius,
     *    including diagonals (up to 8 tiles).
     * 2. After clearing, the Bomb chip will attempt to drop down by exactly
     *    one row if the tile directly below it is empty.
     *
     * @param bombRow the row index where the bomb chip is currently placed
     * @param bombCol the column index where the bomb chip is currently placed
     */

    public void triggerBomb(int bombRow, int bombCol,Boolean isPlayer){
        //1. handle explosion --> remove/clear chips in radius around bomb 3x3 area
        /*
        C N C       [-1 , -1] [-1, 0] [-1, 1]
        C B C       [0 , -1]  [0, 0]  [0, 1]
        C C C       [1 , -1]  [1, 0]  [1, 1]
         */

        //start from 1 row above bombRow go for 3 itertations -1 0 1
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
                        board[row][col].setChip(ChipType.NONE, null);
                    }
                }
            }
        }
        //bomb falls if empty tile below it
        if (bombRow + 1 < ROWS && getTile(bombRow + 1, bombCol).isEmpty()){
            board[bombRow][bombCol].setChip(ChipType.NONE, null);
            board[bombRow + 1][bombCol].setChip(ChipType.BOMB, isPlayer);

        }

        //pull down chips affected by bomb
        for (int c = bombCol - 1; c <= bombCol + 1; c++){
            if (c >= 0 && c < COLS){
                applyGravityToColumn(c);
            }
        }
    }

    /**
     * Triggers a special effect when a special chip is placed.
     *
     * If the chip is a bomb, it explodes.
     * If placed on top of a bomb, it also triggers the bomb.
     *
     * @param row the row where the chip was placed
     * @param col the column where the chip was placed
     * @param chip the type of chip placed
     * @param isPlayer true if placed by the player, false if by opponent
     */
    protected void triggerSpecialChip(int row, int col, ChipType chip, Boolean isPlayer){
        //trigger bomb if placed chip was bomb
        if (chip == ChipType.BOMB) {
            triggerBomb(row, col, isPlayer);
            //if a bomb is placed on top of another bomb ... make sure it removes the bomb AND they do not stack
        } else if (board[row + 1][col].getChip() == ChipType.BOMB) {
            triggerBomb(row, col, isPlayer);
        }

    }

}