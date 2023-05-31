import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Path;

public class ExportWindow extends Stage {
    private static ExportWindowController controller;
    private static ExportWindow instance;


    public ExportWindow() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Path.of("Resources\\ExportWindow.fxml").toUri().toURL());
        Scene scene = new Scene(fxmlLoader.load());
        String css = "Resources\\Styles.css";
        scene.getStylesheets().clear();
        scene.getStylesheets().add(Path.of(css).toUri().toString());
        this.setMinWidth(650);
        this.setMinHeight(250);
        this.setScene(scene);
        this.setTitle("Exportovat soubory");
        this.setOnCloseRequest(event -> {
            instance = null;
            controller = null;
        });
        this.setOnHiding(event -> {
            instance = null;
            controller = null;
        });
        controller = fxmlLoader.getController();
        controller.fillTextFields();
        instance = this;
    }

    public static ExportWindowController getController() {
        return controller;
    }

    public static ExportWindow getInstance() {
        return instance;
    }
}
