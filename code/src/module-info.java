module project.app {
	requires javafx.controls;
	requires javafx.fxml;

	requires com.almasb.fxgl.all;
	requires java.desktop;
	requires java.net.http;

	exports project.app;
	opens project.app to javafx.fxml;

	exports project.app.authentication;
	opens project.app.authentication to javafx.fxml;

	exports project.app.games;
	opens project.app.games to javafx.fxml;

	exports project.app.games.chess;
	opens project.app.games.chess to javafx.fxml;
}