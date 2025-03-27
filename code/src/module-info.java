module project.app {
	requires javafx.controls;
	requires javafx.fxml;

	requires com.almasb.fxgl.all;
	requires java.desktop;

	exports project.app.games;
	opens project.app.games to javafx.fxml;

	exports project.app.games.chess;
	opens project.app.games.chess to javafx.fxml;

	exports project.app.games.tictactoe;
	opens project.app.games.tictactoe to javafx.fxml;
}