import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;


public class InitialWindow extends Stage {

    private static InitialWindowController controller = null;

    private static InitialWindow instance = null;

    public InitialWindow() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(InitialWindow.class.getResource("InitialWindow.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 640, 280);
        controller = fxmlLoader.getController();
        controller.fillTextFields();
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
