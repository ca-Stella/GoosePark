module project.app.example {
	requires javafx.controls;
	requires javafx.fxml;

	requires com.almasb.fxgl.all;


	exports chess;
	opens chess to javafx.fxml;
}