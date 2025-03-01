module project.app.example {
	requires javafx.controls;
	requires javafx.fxml;

	requires com.almasb.fxgl.all;

	opens project.app.example to javafx.fxml;
	exports project.app.example;
}