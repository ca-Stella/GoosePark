module project.app {
	requires javafx.controls;
	requires javafx.fxml;

	requires com.almasb.fxgl.all;
	requires java.desktop;
	requires java.net.http;
    requires javafx.media;

	exports project.app;
	opens project.app to javafx.fxml;

	exports project.app.authentication;
	opens project.app.authentication to javafx.fxml;

    exports project.app.games;
	opens project.app.games to javafx.fxml;

	exports project.app.games.chess;
	opens project.app.games.chess to javafx.fxml;

	exports project.app.games.tictactoe;
	opens project.app.games.tictactoe to javafx.fxml;

	exports project.app.leaderboard;
	opens project.app.leaderboard to javafx.fxml;

	exports project.app.profile;
	opens project.app.profile to javafx.fxml;

	exports project.app.games.connect_four;
	opens project.app.games.connect_four to javafx.fxml;
}