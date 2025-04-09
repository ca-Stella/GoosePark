package project.app.games.chess;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import project.app.games.AbstractGameController;
import project.data.authentication.User;
import project.data.games.WinState;
import project.data.games.chess.ChessBoard;
import project.data.games.chess.ChessTile;
import project.data.games.chess.PieceType;
import project.data.matchmaking.Match;
import project.net.*;

import java.util.Arrays;
import java.util.Optional;

public class ChessController extends AbstractGameController {
	@FXML private Pane gamePane;
	private ChessBoard board;
	private Match match;
	private Stage stage;
	private boolean white;
	private Button gamblePawnButton;
	private Label tokenCount;
	private GridPane topGrid;
	private GridPane bottomGrid;
	private GridPane chessGrid;


	/**
	 * Create a chess controller.
	 * @param stage The stage the application is running on.
	 * @param match The match for this game
	 */
	public ChessController(Stage stage, Match match) {
		super(stage, "chess-view.fxml", match);
		this.match = match;
		this.stage = stage;
		this.white = Client.getUser().getUserID().equals(match.getStartingPlayer().getUserID());

		Client.addObserver(this);

	}

	@Override
	protected void initialize() {
		System.out.println("ChessController initialize() called.");

		// Create a new GridPane for the chess board.
		chessGrid = new GridPane();
		// Optionally, set preferred size, style, etc.
		chessGrid.setPrefSize(400, 400);

		chessGrid.layoutXProperty().bind(gamePane.widthProperty().subtract(chessGrid.widthProperty()).divide(2));
		chessGrid.layoutYProperty().bind(gamePane.heightProperty().subtract(chessGrid.heightProperty()).divide(2));
		// Add the chess grid to the gamePane (which is your background Pane)
		gamePane.getChildren().add(chessGrid);

		// now I want to add 2 grid panes, one above and one below our chess grid, each each one row 16 columns
		topGrid = new GridPane();
		bottomGrid = new GridPane();

		topGrid.setPrefSize(400, 25);
		bottomGrid.setPrefSize(400, 25);
		topGrid.layoutXProperty().bind(gamePane.widthProperty().subtract(topGrid.widthProperty()).divide(2));
		topGrid.layoutYProperty().bind(chessGrid.layoutYProperty().subtract(topGrid.heightProperty()));

		bottomGrid.layoutXProperty().bind(gamePane.widthProperty().subtract(bottomGrid.widthProperty()).divide(2));
		bottomGrid.layoutYProperty().bind(chessGrid.layoutYProperty().add(chessGrid.heightProperty()));
		// Add the top and bottom grids to the gamePane
		gamePane.getChildren().add(topGrid);
		gamePane.getChildren().add(bottomGrid);
		initializeCapturePiecesGrids(topGrid, bottomGrid);
		// Now pass the chessGrid to your ChessBoard so it can add tiles to it.
		gamblePawnButton = new Button("Gamble Pawn");
		gamePane.getChildren().add(gamblePawnButton);

		gamblePawnButton.setVisible(false);

		gamblePawnButton.setOnAction(event -> {
			board.gamblePawn(board.selectedPiece);
		});

		gamblePawnButton.layoutXProperty().bind(bottomGrid.layoutXProperty().add(bottomGrid.widthProperty().divide(2)).subtract(gamblePawnButton.widthProperty().divide(2))
		);
// Place the button just a bit below the bottomGrid (adjust the "10" for more/less spacing).
		gamblePawnButton.layoutYProperty().bind(bottomGrid.layoutYProperty().add(bottomGrid.heightProperty()).add(2)  // 10px margin below the grid
		);
		VBox tokenVBox = new VBox();
		tokenVBox.setAlignment(Pos.CENTER);
		Label tokenCountLabel = new Label("Tokens");
		tokenCount = new Label("0");
		tokenVBox.getChildren().addAll(tokenCountLabel, tokenCount);
		gamePane.getChildren().add(tokenVBox);
		tokenVBox.layoutXProperty().bind(gamePane.widthProperty().subtract(tokenVBox.widthProperty()).subtract(10) // margin from the right edge
		);
		tokenVBox.layoutYProperty().bind(gamePane.heightProperty().subtract(tokenVBox.heightProperty()).subtract(0) // margin from the bottom edge
		);
		board = new ChessBoard(chessGrid, this.white, topGrid, bottomGrid, gamblePawnButton, tokenCount, match);
		board.initializePieces();
		if(!white) {
			board.flipBoard();
		}
	}

	@Override
	public void update(Message message) {
		super.update(message);
		if (message.type == MessageType.RECEIVE_MOVE) {
			ChessBoard.ChessMove move = (ChessBoard.ChessMove) message.data;
			board.receiveMove(move);
		}
	}

	private void initializeCapturePiecesGrids(GridPane topGrid, GridPane bottomGrid) {
		//initialize top grid with 1 row 16 columns and fill it with chess tiles
		topGrid.setGridLinesVisible(true);
		topGrid.setStyle("-fx-background-color: #582; -fx-border-color: #582; -fx-border-width: 2px;");
		bottomGrid.setGridLinesVisible(true);
		bottomGrid.setStyle("-fx-background-color: #582; -fx-border-color: #582; -fx-border-width: 2px;");
		for (int i = 0; i < 1; i++) { // rows
			for (int j = 0; j < 16; j++) { // columns
				ChessTile tile = new ChessTile(i, j); // create a new tile
				topGrid.add(tile, j, i); // add the tile to the grid
			}
		}
		for (int i = 0; i < 1; i++) { // rows
			for (int j = 0; j < 16; j++) { // columns
				ChessTile tile = new ChessTile(i, j); // create a new tile
				bottomGrid.add(tile, j, i); // add the tile to the grid
			}
		}
	}
	private void populateChessGridWithTiles(GridPane chessGrid) {

	}

}