package project.app;

import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class TestController extends AbstractController {
	static String FILE_HEAD =
"""
<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.layout.*?>
<AnchorPane xmlns="http://javafx.com/javafx">
""";
	static String FILE_TAIL =
"""
</AnchorPane>
""";
	public TestController(Stage stage, String fxmlPath) {
		super(stage, fxmlPath);
	}

	public TestController(Stage stage, String fxmlPath, Class<? extends AbstractController> controllerClass) {
		super(stage, fxmlPath, controllerClass);
	}

	@Override
	protected void connect() throws IOException {}

	public static void createFXML(String filename) throws IOException {
		createFXML(filename, "");
	}

	public static void createFXML(String filename, String insertion) throws IOException {
		Files.write(Path.of("target/classes/project/app/" + filename), List.of(FILE_HEAD + insertion + FILE_TAIL),
			StandardOpenOption.CREATE,
			StandardOpenOption.TRUNCATE_EXISTING);
	}

	public static void deleteFXML(String filename) throws IOException {
		Files.delete(Path.of("target/classes/project/app/" + filename));
	}
}
