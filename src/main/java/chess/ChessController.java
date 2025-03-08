package chess;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;

public class ChessController {
	@FXML
	GridPane grid;
	private ChessBoard chessBoard;
	@FXML
	private void initialize() {
		chessBoard = new ChessBoard(grid);
		chessBoard.initializePieces();
	}

}