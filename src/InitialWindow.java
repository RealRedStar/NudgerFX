import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Path;


public class InitialWindow extends Stage {

    private static InitialWindowController controller = null;

    private static InitialWindow instance = null;

    public InitialWindow() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Path.of("Resources\\InitialWindow.fxml").toUri().toURL());
        Scene scene = new Scene(fxmlLoader.load(), 640, 280);
        String css = "Resources\\Styles.css";
        scene.getStylesheets().clear();
        scene.getStylesheets().add(Path.of(css).toUri().toString());
        controller = fxmlLoader.getController();
        controller.fillTextFields();
        this.setMinWidth(660);
        this.setMinHeight(320);
        this.setOnCloseRequest(event -> {
            instance = null;
            controller = null;
        });
        this.setOnHiding(event -> {
            instance = null;
            controller = null;
        });
        this.setScene(scene);
        this.setTitle("Prvotní nastavení");
        instance = this;
    }

    public static InitialWindow getInstance() {
        return instance;
    }

    public static InitialWindowController getController() {
        return controller;
    }
}
