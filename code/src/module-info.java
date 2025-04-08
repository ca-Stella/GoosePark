module project.app {
	// Basic Java modules
	requires java.desktop;
	requires java.net.http;
    requires javafx.media;

	// JavaFX modules
	requires javafx.controls;
	requires javafx.fxml;

	// Firebase/Google Cloud modules
	requires firebase.admin;
	requires google.cloud.firestore;
	requires com.google.auth;
	requires google.cloud.core;
	requires com.google.auth.oauth2;

	// Other third-party modules
	requires jbcrypt;
	requires org.eclipse.angus.mail;
	requires jakarta.mail;
	requires com.almasb.fxgl.all;

	// API modules
	requires com.google.api.apicommon;

	// Export your packages
	exports project.app;
	exports project.app.authentication;
	exports project.app.games;
	exports project.app.games.chess;

	// Open packages to FXMLLoader
	opens project.app to javafx.fxml;
	opens project.app.authentication to javafx.fxml;
	opens project.app.games to javafx.fxml;
	opens project.app.games.chess to javafx.fxml;

	exports project.app.games.tictactoe;
	opens project.app.games.tictactoe to javafx.fxml;

	exports project.app.games.connect_four;
	opens project.app.games.connect_four to javafx.fxml;

	exports project.app.leaderboard;
	opens project.app.leaderboard to javafx.fxml;

	exports project.app.profile;
	opens project.app.profile to javafx.fxml;
}