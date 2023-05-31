import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Path;

public class AddNewCountryWindow extends Stage {

    private static AddNewCountryWindowController controller;

    private static AddNewCountryWindow instance = null;

    public AddNewCountryWindow() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Path.of("Resources\\AddNewCountryWindow.fxml").toUri().toURL());
        Scene scene = new Scene(fxmlLoader.load(), 820, 570);
        String css = "Resources\\Styles.css";
        scene.getStylesheets().clear();
        scene.getStylesheets().add(Path.of(css).toUri().toString());
        this.setScene(scene);
        this.setTitle("Vytvořit nový národ");
        this.setMinHeight(570);
        this.setMinWidth(820);
        this.setOnCloseRequest(event -> instance = null);
        this.setOnHiding(event -> instance = null);
        controller = fxmlLoader.getController();
        controller.reloadStates(false);
        controller.reloadCountries();
        controller.initTable();
        controller.bindComponents();
        instance = this;
    }

    public static AddNewCountryWindowController getController() {
        return controller;
    }

    public static AddNewCountryWindow getInstance() {
        return instance;
    }
}
