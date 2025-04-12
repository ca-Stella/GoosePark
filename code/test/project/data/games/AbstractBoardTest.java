package project.data.games;

import javafx.scene.layout.GridPane;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AbstractBoardTest {

	static class Board extends AbstractBoard {

	}

	@Test
	void BOARD_SIZE() {
		Board board = new Board();
		board.setBOARD_SIZE(1);
		assertEquals(1, board.getBOARD_SIZE());
	}

	@Test
	void Grid() {
		Board board = new Board();
		GridPane pane = new GridPane();
		board.setGrid(pane);
		assertEquals(pane, board.getGrid());
	}

	@Test
	void setGrid() {
	}
}