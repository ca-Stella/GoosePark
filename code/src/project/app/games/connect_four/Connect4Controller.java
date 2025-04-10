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
import project.data.games.WinState;
import project.data.games.connect_four.*;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import project.data.games.connect_four.Connect4GameLogic;
import project.data.matchmaking.Match;
import project.net.Client;
import project.net.Message;
import project.net.MessageType;
import project.net.Server;

import javax.xml.transform.Source;
import java.io.IOException;
import java.util.Map;

public class Connect4Controller extends AbstractGameController {
    private Connect4GameLogic game;

    private User player;

    private Match match;

    @FXML private GridPane c4GridPane;
    @FXML private ImageView boardImgView;
    @FXML private ChipType selectedChip;
    @FXML private Label player_lbl;

    //Chips buttons
    @FXML private Button gravityChipButton;
    @FXML private Button bombChipButton;
    @FXML private Button defaultChipButton;
    @FXML private Button spinButton;
    //testing button

    @FXML private Button mybutt;

    //counter labels for special buttons
    @FXML private Label bombChipCounter;
    @FXML private Label gravityChipCounter;
    //counters amount for special buttons
    private int bombChipsLeft = 2;
    private int gravityChipsLeft = 1;

    private String packet;//mover from server


    //This controls ui enabled during turn.
    static private boolean ui_enabled;


    public Connect4Controller(Stage stage, Match match) {
        super(stage, "c4.fxml", match);
        this.match = match;
        Client.addObserver(this);
        //maybe add piece: but so far it shoudnt be necessary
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

        this.game = new Connect4GameLogic(!match.getStartingPlayer().equals(super.getOpponent()));
	}

    @FXML
    public void generateGame() {
        c4GridPane.setVgap(0);
        c4GridPane.setHgap(0);
        c4GridPane.setPadding(Insets.EMPTY);
        selectedChip = ChipType.GREEN;
        initGameControls();

        //disable ui... Wait until p1 completes turn
        setUI(isPlayersTurn());

        System.out.println("Opponent: " + getOpponent());
        System.out.println("Player: " + isPlayersTurn());
        //start gane logic
        game.startGame();
        startGame();
    }

    private void startGame(){



    }
    //@Override
    protected void initialize(){
        //fxml done being init.
        game.getBoard().setGridPane(c4GridPane);
        game.getBoard().setBoardImgView(boardImgView);
        player_lbl.setText(Client.getUser().getUsername());
        mybutt.setVisible(false);//testing UI
        generateGame();
    }

    /****
     * This function initializes hover + click on the board
     */
    private void initGameControls() {

            for (int row = 0; row < game.getBoard().getBoardSize(); row++) {
                for (int col = 0; col < game.getBoard().getBoardSize(); col++) {
                    Connect4Tile tile = game.getBoard().getTile(row, col);

                    int finalRow = row;
                    int finalCol = col;

                    tile.getStackPane().setOnMouseEntered(e -> {
                        if (ui_enabled) {
                            //show hover for non grav chips(bottom most row)
                            if (selectedChip != ChipType.GRAVITY) {
                                int dropRow = game.getBoard().getDropRow(finalCol);
                                if (dropRow != -1) {
                                    game.getBoard().getTile(dropRow, finalCol).setChip(ChipType.HOLLOW, null);
                                }
                            } else {
                                //hover for grav chip
                                if (tile.getChip() == ChipType.NONE) {
                                    tile.setChip(ChipType.HOLLOW, null);
                                }
                            }

                            //column highlight
                            for (int r = 0; r < game.getBoard().getBoardSize(); r++) {
                                game.getBoard().getTile(r, finalCol).getStackPane().setStyle("-fx-background-color: rgba(0,0,255,0.2)");
                            }
                        }
                    });

                    tile.getStackPane().setOnMouseExited(e -> {
                        if (ui_enabled) {
                            //clear hollow chips
                            for (int r = 0; r < game.getBoard().getBoardSize(); r++) {
                                Connect4Tile t = game.getBoard().getTile(r, finalCol);
                                if (t.getChip() == ChipType.HOLLOW) {
                                    t.setChip(ChipType.NONE, null);
                                }

                                //remove column highlight
                                t.getStackPane().setStyle("-fx-background-color: transparent;");
                            }
                        }
                    });

                    //place grav chip or drop piece in column
                    tile.getStackPane().setOnMouseClicked(e -> {
                        if (ui_enabled) {
                            game.getBoard().storeOnClickCoordinates(finalRow, finalCol);

                            if (selectedChip == ChipType.GRAVITY) {
                                setUI(false);
                                game.getBoard().placeGravityChip(finalRow, finalCol, true,()->chekEndGame(false));
                                //special case: when checking end game is not from an unpacked move
                                setUI(false);
                                Client.sendMove(game.getBoard().packedMove());
                                switchTurn();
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
                                    game.getBoard().dropPiece(finalCol, selectedChip, true, ()-> chekEndGame(false));
                                    switchTurn();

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

    /***
     * Instead fo playing a chip, gravity is changed, if gravity is not "DOWN" animation will be played.
     */
    public void spinButtonPressed(){
        selectedChip = ChipType.NONE;
        int gravity =(int) (Math.random() * 4);
        game.getBoard().setGravity(Direction.LEFT/*Direction.values()[gravity]*/);
        game.getBoard().packLastMove(Action.GRAVITY_CHANGE,0,0);
        game.getBoard().applyGravityRotation(Direction.LEFT/*Direction.values()[gravity]*/,()->chekEndGame(false));
        //send packed move to server
        Client.sendMove(game.getBoard().packedMove());
        setUI(false);
        //update current player turn
        switchTurn();

    }

    public void chekEndGame(boolean isUnpacked) {
        //this check on chip might be extra steps, since we can just do Boolean handle player/opp and null tie
        ChipType chip = game.checkWin();
        User u = null;

        if (chip == ChipType.GREEN) {
            u = Client.getUser();
        } else if (chip == ChipType.RED) {
            u = getOpponent();
        }

        switch (game.getGameEndState()) {
            case WIN -> {
                //if this check is not from an unpacked move then we can end game.
                if (!isUnpacked) {
                    endGame(u);
                }
                setUI(false);
            }
            case LOSE -> {

                setUI(false);

            }
            case TIE -> {
                setUI(false);
                /*endGame(null);*/
            }
            case NONE -> {
                //its unpacked and not win then continue
                if (isUnpacked) {
                    setUI(true);
                } else {
                    //disable since turn just played
                    setUI(false);
                }
            }

        }
        System.out.println(String.format("User:%s + End Game type: %s", Client.getUser().getUsername(),game.getGameEndState().toString()));

    }
    @FXML
    public void testing(){

        System.out.println("Player Board:");
        System.out.println(game.getBoard().playerPerTile());
        System.out.println("Visibility Board:");
        System.out.println(game.getBoard().visibilityPerTile());
        System.out.println("Chip Board:");
        System.out.println(game.getBoard().printBoard());

    }



    @Override
    public void update(Message message){
        setUI(false);
         super.update(message);
         if(message.type == MessageType.RECEIVE_MOVE){

             String packet = String.valueOf(message.data);
             //play the move received
             game.getBoard().unpackMove(packet, ()-> chekEndGame(true));

         }


    }



}
