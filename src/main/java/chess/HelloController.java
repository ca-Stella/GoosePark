package chess;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

public class HelloController {
	@FXML
	GridPane grid;
	private ChessBoard chessBoard;
	@FXML
	private void initialize() {
		chessBoard = new ChessBoard(grid);
		chessBoard.initializePieces();
	}

}