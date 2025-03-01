module rw.app.demo1 {
	requires javafx.controls;
	requires javafx.fxml;

	requires com.almasb.fxgl.all;

	opens rw.app.demo1 to javafx.fxml;
	exports rw.app.demo1;
}