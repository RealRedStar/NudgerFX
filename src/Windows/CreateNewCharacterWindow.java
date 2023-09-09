package Windows;

import Controllers.CreateNewCharacterController;
import OtherClasses.Main;
import OtherClasses.Translations;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Path;

public class CreateNewCharacterWindow extends Stage {

    private static CreateNewCharacterController controller;
    private static CreateNewCharacterWindow instance;
    private static final Translations translations = Translations.getInstance();


    public CreateNewCharacterWindow() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Path.of("Resources\\CreateNewCharacterWindow.fxml").toUri().toURL());
        Scene scene = new Scene(fxmlLoader.load());
        String css = "Resources\\Styles.css";
        scene.getStylesheets().clear();
        scene.getStylesheets().add(Path.of(css).toUri().toString());
        this.setMinWidth(450);
        this.setMinHeight(400);
        this.setScene(scene);
        this.setResizable(false);
        this.setTitle(translations.getText("CreateNewCharacterWindow"));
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
        controller = fxmlLoader.getController();
        instance = this;
        translations.changeLanguage(this);
    }

    public static CreateNewCharacterController getController() {
        return controller;
    }

    public static CreateNewCharacterWindow getInstance() {
        return instance;
    }
}
