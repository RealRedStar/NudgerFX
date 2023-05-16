import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainWindow extends Stage {
    MainWindowController controller;

    public MainWindow() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainWindow.class.getResource("MainWindow.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        this.setMinWidth(340);
        this.setMinHeight(440);
        this.setScene(scene);
        this.setTitle("NudgerFX");
        controller = fxmlLoader.getController();
    }

}
