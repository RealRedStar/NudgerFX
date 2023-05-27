import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class RemoveCountryWindow extends Stage {

    private static RemoveCountryWindow instance = null;
    private static RemoveCountryWindowController controller = null;

    public RemoveCountryWindow() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainWindow.class.getResource("RemoveCountryWindow.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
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
