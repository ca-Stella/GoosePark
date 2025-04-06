package project.app.games.connect_four;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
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
    @FXML private ImageView boardImgView;
    @FXML private Button mybutt;
    @FXML private ChipType selectedChip;

    //Chips buttons
    @FXML private Button gravityChipButton;
    @FXML private Button bombChipButton;
    @FXML private Button defaultChipButton;
    @FXML private Button spinButton;

    //counter labels for special buttons
    @FXML private Label bombChipCounter;
    @FXML private Label gravityChipCounter;
    //counters amount for special buttons
    private int bombChipsLeft = 2;
    private int gravityChipsLeft = 1;


    //This controls ui enabled during turn.
    static private boolean ui_enabled;


    public Connect4Controller(Stage stage, Match match) {
        super(stage, "c4.fxml", match);
//        this.player = player;

	}

    @FXML
    public void generateGame() {
        c4GridPane.setVgap(0);
        c4GridPane.setHgap(0);
        c4GridPane.setPadding(Insets.EMPTY);
        board = new Connect4Board(c4GridPane,boardImgView);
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
                .append("1) Bomb: explodes surrounding chips when it falls.\n")
                .append("2) Gravity: ignores laws of physics.\n")
                .append("3) Nope: undos a move (EXPERIMENTAL):\n");

        //TODO: REMEMBER TO UPDATE THIS INITIAL STATE OF THE GAME TO THE CURRENT STARTING PLAYER FROM A MATCH.
        this.game = new Connect4GameLogic(board,rules.toString(),true);
        selectedChip = ChipType.GREEN;
        initGameControls();
        //disable ui
        ui_enabled = false;
        setUI(ui_enabled);
        game.playTurn();
    }

    @Override
    protected void initialize() {
        //init internal game requirements
        generateGame();

    }

    /****
     * This function initializes hover + click on the board
     */
    private void initGameControls() {

            for (int row = 0; row < board.getBoardSize(); row++) {
                for (int col = 0; col < board.getBoardSize(); col++) {
                    Connect4Tile tile = board.getTile(row, col);

                    int finalRow = row;
                    int finalCol = col;

                    tile.getStackPane().setOnMouseEntered(e -> {
                        if (ui_enabled) {
                            //show hover for non grav chips(bottom most row)
                            if (selectedChip != ChipType.GRAVITY) {
                                int dropRow = board.getDropRow(finalCol);
                                if (dropRow != -1) {
                                    board.getTile(dropRow, finalCol).setChip(ChipType.HOLLOW, true);
                                }
                            } else {
                                //hover for grav chip
                                if (tile.getChip() == ChipType.NONE) {
                                    tile.setChip(ChipType.HOLLOW, true);
                                }
                            }

                            //column highlight
                            for (int r = 0; r < board.getBoardSize(); r++) {
                                board.getTile(r, finalCol).getStackPane().setStyle("-fx-background-color: rgba(0,0,255,0.2)");
                            }
                        }
                    });

                    tile.getStackPane().setOnMouseExited(e -> {
                        if (ui_enabled) {
                            //clear hollow chips
                            for (int r = 0; r < board.getBoardSize(); r++) {
                                Connect4Tile t = board.getTile(r, finalCol);
                                if (t.getChip() == ChipType.HOLLOW) {
                                    t.setChip(ChipType.NONE, true);
                                }

                                //remove column highluigt
                                t.getStackPane().setStyle("-fx-background-color: transparent;");
                            }
                        }
                    });

                    //place grav chip or drop piece in column
                    tile.getStackPane().setOnMouseClicked(e -> {
                        if (ui_enabled) {
                            board.storeOnClickCoordinates(finalRow, finalCol);

                            if (selectedChip == ChipType.GRAVITY) {
                                setUI(false);
                                board.placeGravityChip(finalRow, finalCol, true);
                                gravityChipsLeft--;
                                gravityChipCounter.setText(String.valueOf(gravityChipsLeft));

                                if (gravityChipsLeft == 0) {
                                    gravityChipButton.setDisable(true);
                                    bombChipButton.getParent().requestFocus();
                                    selectedChip = ChipType.NONE;
                                }
                            } else {
                                if (selectedChip != ChipType.NONE) {
                                    setUI(false);
                                    board.dropPiece(finalCol, selectedChip, true);
                                    if (selectedChip == ChipType.BOMB) {
                                        bombChipsLeft--;
                                        bombChipCounter.setText(String.valueOf(bombChipsLeft));

                                        if (bombChipsLeft == 0) {
                                            bombChipButton.setDisable(true);
                                            bombChipButton.getParent().requestFocus();
                                            selectedChip = ChipType.NONE;
                                        }
                                    }
                                }
                            }
                        }

                    });

                    c4GridPane.add(tile.getStackPane(), col, row);
                }
            }

    }

    @FXML
    public void buttPressed(){
        //tests fake playing moves from "server"
        setUI(/*!ui_enabled*/true);
        board.unpackMove(board.packedMove());



    }
    @FXML
    public void buttPressed1(){

        //board.applyGravityRotation();
        board.dropChipAnimation(2,2,4,2,ChipType.RED,false,true);
        //board.dropChipAnimation(1,1,4,1,ChipType.RED,false,true);
        //board.dropChipAnimation(3,3,6,3,ChipType.RED,false,true);
        //board.dropChipAnimation(2,6,4,6,ChipType.RED,false,true);


    }
    @FXML
    public void printBoard(){
        System.out.println(board.packFullBoard());
    }

    public void gravityChipButtonPressed(){
        if (gravityChipsLeft > 0){
            selectedChip = ChipType.GRAVITY;
        }else {
            gravityChipButton.setDisable(false);
        }
    }
    @FXML
    public void bombChipButtonPressed(){
        boardImgView.setVisible(true);
        boardImgView.setImage(null);
        if (bombChipsLeft > 0) {
            selectedChip = ChipType.BOMB;
        } else {
            bombChipButton.setDisable(true);
        }
    }
    @FXML
    public void defaultChipButtonPressed(){
        selectedChip = ChipType.GREEN;
    }

    /***
     * Enable or Disable the ui this will be tracked by player turn
     * @param urTurn is it your turn?
     */
     public void setUI(boolean urTurn){
        ui_enabled = urTurn;
        //disable buttons
         gravityChipButton.setDisable(!urTurn);
         bombChipButton.setDisable(!urTurn);
         defaultChipButton.setDisable(!urTurn);
         spinButton.setDisable(!urTurn);

    }

    public void spinButtonPressed(){
        selectedChip = ChipType.NONE;
        board.setGravity(Direction.values()[(int) (Math.random() * 4)]);
        board.packLastMove(Action.GRAVITY_CHANGE,0,0);
        //TODO: run gravity animation.
    }



}
