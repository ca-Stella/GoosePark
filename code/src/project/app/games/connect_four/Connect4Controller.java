package project.app.games.connect_four;

import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import project.app.games.AbstractGameController;
import project.data.authentication.User;
import project.data.games.connect_four.*;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import project.data.games.connect_four.Connect4GameLogic;
import project.data.matchmaking.Match;

import java.io.IOException;
import java.util.Map;

public class Connect4Controller extends AbstractGameController {
    private Connect4GameLogic game;
    private Connect4Board board;
    private User player;

    @FXML private GridPane c4GridPane;
    @FXML private Button mybutt;
    @FXML private Button mybutt1;
    @FXML private ChipType selectedChip;


    public Connect4Controller(Stage stage, Match match) {
        super(stage, "c4.fxml", match);
//        this.player = player;

	}

    @FXML
    public void generateGame() {

        board = new Connect4Board(c4GridPane);
        StringBuilder rules = new StringBuilder();
        rules.append("Rules:\n")
                .append("Win Goal: Be the first to connect 4 discs in a row (vertically, horizontally, or diagonally).\n\n")
                .append("Setup: Two players take turns dropping discs into a 7x6 grid.\n\n")
                .append("How to Play:\n")
                .append("- On your turn, drop a disc into any column.\n")
                .append("- The disc falls to the lowest empty spot in that column.\n\n")
                .append("Win: The first player to connect 4 in a row wins.\n")
                .append("Draw: If the grid is full and nobody has 4 in a row, it’s a draw.\n")
                .append("Special Chips:\n")
                .append("1) Bomb: explodes surrounding chips.\n")
                .append("2) Gravity: ignores laws of physics.\n")
                .append("3) Nope: undos a move (EXPERIMENTAL):\n");

        //TODO: REMEMBER TO UPDATE THIS INITIAL STATE OF THE GAME TO THE CURRENT STARTING PLAYER FROM A MATCH.
        this.game = new Connect4GameLogic(board,rules.toString(),true);
        game.playTurn();
    }

    @Override
    protected void initialize() {
        //init internal game requirements
        generateGame();


        //get selected type of chip
        //TODO: for when we make the lil chip menu thing at the bottom of the board
        selectedChip = ChipType.GREEN;

        for (int row = 0; row < board.getBoardSize(); row++){
            for (int col = 0; col < board.getBoardSize(); col++){
                Connect4Tile tile = board.getTile(row, col);

                int finalRow = row;
                int finalCol = col;

                tile.getStackPane().setOnMouseEntered(e -> {
                    //show hover for non grav chips(bottom most row)
                    if (selectedChip != ChipType.GRAVITY){
                        int dropRow = board.getDropRow(finalCol);
                        if (dropRow != -1){
                            board.getTile(dropRow, finalCol).setChip(ChipType.HOLLOW, true);
                        }
                    } else {
                        //hover for grav chip
                        if (tile.getChip() == ChipType.NONE){
                            tile.setChip(ChipType.HOLLOW, true);
                        }
                    }

                    //column highlight
                    for (int r = 0; r < board.getBoardSize(); r++){
                        board.getTile(r, finalCol).getStackPane().setStyle("-fx-background-color: rgba(0,0,255,0.2)");
                    }
                });

                tile.getStackPane().setOnMouseExited(e -> {
                   //clear hollow chips
                   for (int r = 0; r < board.getBoardSize(); r++){
                       Connect4Tile t = board.getTile(r, finalCol);
                       if (t.getChip() == ChipType.HOLLOW){
                           t.setChip(ChipType.NONE,true);
                       }

                       //remove column highluigt
                       t.getStackPane().setStyle("-fx-background-color: transparent;");
                   }
                });

                //place grav chip or drop piece in column
                tile.getStackPane().setOnMouseClicked(e -> {
                    board.storeOnClickCoordinates(finalRow, finalCol);

                    if (selectedChip == ChipType.GRAVITY){
                        board.placeGravityChip(finalRow, finalCol, true);
                    } else {
                        board.dropPiece(finalCol, selectedChip, true);
                    }
                });

                c4GridPane.add(tile.getStackPane(), col, row);
            }
        }
    }

    @FXML
    public void buttPressed(){

        //board.dropChipAnimation(3,ChipType.YELLOW);
//        System.out.println(board.packedMove());
//        board.packLastMove(Action.GRAVITY_CHIP,1,0);
//        board.packLastMove(Action.DEFAULT,1,0);
//        board.setGravity(Direction.LEFT);
//        board.packLastMove(Action.GRAVITY_CHANGE,1,0);

//        board.unpackMove("DEFAULT,4");
//        board.packLastMove(Action.DEFAULT,0,0);
//        board.unpackMove(board.packedMove());
//        board.getBoard()[1][6].setChip(ChipType.GREEN);

        //testing bomb implementation
        board.setTile(6,3,ChipType.RED,false);
        board.setTile(6,2,ChipType.GREEN,true);
        board.setTile(6,4,ChipType.GREEN,true);
        board.setTile(5,4,ChipType.RED,false);
        board.setTile(4,4,ChipType.RED,false);
        board.setTile(5,2,ChipType.RED,false);
        board.setTile(4,2,ChipType.RED,false);
        //board.handlePlacementNotGravityChip(3,ChipType.GREEN,true);


    }
    @FXML
    public void buttPressed1() {

        //board.applyGravity(Direction.LEFT);
        //board.dropChipAnimation(5,1,ChipType.RED,Direction.LEFT);

        //board.dropChipAnimation(3,3,ChipType.RED,Direction.UP);

        //testing bomb implementation

       // board.handlePlacementNotGravityChip(3,ChipType.RED,false);
        //board.handlePlacementNotGravityChip(3,ChipType.BOMB,false);
    }


    //creating buttons for button menu

    @FXML
    private Button gravityChipButton;
    @FXML
    public void gravityChipButtonPressed(){
        selectedChip = ChipType.GRAVITY;
    }

    @FXML
    private Button bombChipButton;
    @FXML
    public void bombChipButtonPressed(){
        selectedChip = ChipType.BOMB;
    }

    @FXML
    private Button nopeChipButton;
    @FXML
    public void nopeChipButtonPressed(){
        selectedChip = ChipType.NOPE;
    }


    //TODO: not sure how we are separating player vs opponent colour schemes
    @FXML
    private Button defaultChipButton;

    @FXML
    public void defaultChipButtonPressed(){
        selectedChip = ChipType.GREEN;
    }

}
