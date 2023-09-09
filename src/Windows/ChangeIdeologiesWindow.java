package Windows;

import Controllers.ChangeIdeologiesController;
import Models.Country;
import OtherClasses.Main;
import OtherClasses.Translations;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Path;

public class ChangeIdeologiesWindow extends Stage {

    private static ChangeIdeologiesWindow instance = null;

    private static ChangeIdeologiesController controller = null;

    private static final Translations translations = Translations.getInstance();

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
            Main.getActiveWindows().remove(instance);
            instance = null;
            controller = null;
        });
        this.setOnHiding(event -> {
            Main.getActiveWindows().remove(instance);
            instance = null;
            controller = null;
        });
        this.setOnShown(event -> Main.getActiveWindows().add(this));
        this.setScene(scene);
        this.setTitle(translations.getText("ChangeIdeologiesWindowTitle"));
        controller.setCountry(country);
        controller.initSpinners();
        instance = this;
        translations.changeLanguage(this);
    }

    public static ChangeIdeologiesWindow getInstance() {
        return instance;
    }

    public static ChangeIdeologiesController getController() {
        return controller;
    }
}
