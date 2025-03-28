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

    @FXML private GridPane c4_board;
    @FXML private ImageView img_1_test;


	public Connect4Controller(User player, User opponent, Server server) {
		super(player,opponent,server,"c4.fxml");
        this.player = player;
	}

    public void generateGame() {

        Image tile_img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/tile.png")));
        Image chip_red = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/chip_red.png")));
        Image chip_yellow = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/project/app/games/connect_four/resources/chip_yellow.png")));

        board = new Connect4Board(chip_red,chip_yellow,tile_img, ChipType.RED);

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
                c4_board.add(t.getStackPane(), col, row);
            }
        }

        board.setCell(1,1,ChipType.YELLOW);
    }


}
