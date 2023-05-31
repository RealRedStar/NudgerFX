import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.util.Scanner;

public class ChangeIdeologiesWindow extends Stage {

    private static ChangeIdeologiesWindow instance = null;

    private static ChangeIdeologiesController controller = null;

    public ChangeIdeologiesWindow(Country country) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Path.of("Resources\\ChangeIdeologiesWindow.fxml").toUri().toURL());
        Scene scene = new Scene(fxmlLoader.load(), 580, 290);
        String css = "Resources\\Styles.css";
        scene.getStylesheets().clear();
        scene.getStylesheets().add(Path.of(css).toUri().toString());
        this.setMinWidth(600);
        this.setMinHeight(330);
        controller = fxmlLoader.getController();
        this.setOnCloseRequest(event -> {
            instance = null;
            controller = null;
        });
        this.setOnHiding(event -> {
            instance = null;
            controller = null;
        });
        this.setScene(scene);
        this.setTitle("Upravit popularitu ideologiích");
        controller.setCountry(country);
        controller.initSpinners();
        instance = this;
    }

    public static ChangeIdeologiesWindow getInstance() {
        return instance;
    }

    public static ChangeIdeologiesController getController() {
        return controller;
    }
}
