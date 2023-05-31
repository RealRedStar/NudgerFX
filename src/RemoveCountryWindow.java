import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Path;

public class RemoveCountryWindow extends Stage {

    private static RemoveCountryWindow instance = null;
    private static RemoveCountryWindowController controller = null;

    public RemoveCountryWindow() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Path.of("Resources\\RemoveCountryWindow.fxml").toUri().toURL());
        Scene scene = new Scene(fxmlLoader.load());
        String css = "Resources\\Styles.css";
        scene.getStylesheets().clear();
        scene.getStylesheets().add(Path.of(css).toUri().toString());
        this.setMinWidth(450);
        this.setMinHeight(450);
        this.setScene(scene);
        this.setTitle("Smazat národ");
        this.setOnCloseRequest(event -> {
            instance = null;
            controller = null;
        });
        this.setOnHiding(event -> {
            instance = null;
            controller = null;
        });
        controller = fxmlLoader.getController();
        instance = this;
        controller.reloadCountries();
    }

    public static RemoveCountryWindow getInstance() {
        return instance;
    }

    public static RemoveCountryWindowController getController() {
        return controller;
    }
}
