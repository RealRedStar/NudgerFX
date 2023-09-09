package Windows;

import Controllers.MainWindowController;
import OtherClasses.Countries;
import OtherClasses.Main;
import OtherClasses.States;
import OtherClasses.Translations;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Path;

public class MainWindow extends Stage {

    private static MainWindowController controller;
    private static MainWindow instance;
    private static final Translations translations = Translations.getInstance();

    private void initData() {
        States.reloadWorkStates();
        States.reloadGameStates();
        Countries.reloadWorkCountries();
        Countries.reloadGameCountries();
    }


    public MainWindow() throws IOException {
        initData();
        FXMLLoader fxmlLoader = new FXMLLoader(Path.of("Resources\\MainWindow.fxml").toUri().toURL());
        Scene scene = new Scene(fxmlLoader.load());
        String css = "Resources\\Styles.css";
        scene.getStylesheets().clear();
        scene.getStylesheets().add(Path.of(css).toUri().toString());
        this.setMinWidth(450);
        this.setMinHeight(400);
        this.setScene(scene);
        this.setResizable(false);
        this.setTitle(translations.getText("MainWindowTitle"));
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

    public static MainWindowController getController() {
        return controller;
    }

    public static MainWindow getInstance() {
        return instance;
    }
}
