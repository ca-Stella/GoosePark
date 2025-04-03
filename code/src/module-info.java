module project.app {
	// Basic Java modules
	requires java.desktop;
	requires java.net.http;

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
}
