module project.app {
	requires jbcrypt;
	requires org.eclipse.angus.mail;
	requires jakarta.mail;

	requires javafx.controls;
	requires javafx.fxml;

	requires com.almasb.fxgl.all;
	requires java.desktop;
	requires com.google.auth.oauth2;
	requires google.cloud.firestore;
	requires firebase.admin;
	requires com.google.api.apicommon;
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