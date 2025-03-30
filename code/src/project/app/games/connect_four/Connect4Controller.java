package project.app.games.connect_four;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import project.app.games.AbstractGameController;
import project.data.authentication.User;
import project.data.games.connect_four.ChipType;
import project.data.games.connect_four.Connect4Board;
import project.data.games.connect_four.Connect4GameLogic;
import project.data.games.connect_four.Connect4Tile;
import project.net.Server;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.scene.image.ImageView;

import java.util.Objects;

public class Connect4Controller extends AbstractGameController {
    private Connect4GameLogic game;
    private Connect4Board board;
    private User player;

    private Server server;

    @FXML private GridPane c4_gridPane;
    @FXML private Button mybutt;


	public Connect4Controller(User player, User opponent, Server server) {
		super(player,opponent,server,"c4.fxml");
        this.player = player;
	}

    public void generateGame() {

        board = new Connect4Board(c4_gridPane,ChipType.RED);
        String rulezz = "connect 4 rulezz";
        this.game = new Connect4GameLogic(board,rulezz);
    }

    @FXML
    public void initialize() {
        //init internal game requirements
        generateGame();
        //set up UI
        for (int row = 0; row < board.getBoardSize(); row++) {
            for (int col = 0; col < board.getBoardSize(); col++) {
                Connect4Tile t = board.getTile(row,col);
                c4_gridPane.add(t.getStackPane(), col, row);
            }
        }
        board.setCell(1,1,ChipType.YELLOW);

    }
    @FXML
    public void buttPressed(){

        //board.dropChipAnimation(3,ChipType.YELLOW);
        //board.loadBoard("[0,0,RED], [0,0,RED], [0,0,RED], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,YELLOW], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,NONE], [0,0,RED], [0,0,NONE], [0,0,RED], [0,0,RED], [0,0,RED], [0,0,NONE], [0,0,NONE], [0,0,NONE]");
        System.out.println(board.packBoard());

    }


}
