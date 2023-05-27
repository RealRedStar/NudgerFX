import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainWindow extends Stage {

    private static MainWindowController controller;
    private static MainWindow instance;

    private void initData() {
        States.reloadWorkStates();
        States.reloadGameStates();
        Countries.reloadWorkCountries();
        Countries.reloadGameCountries();
        Countries.reloadTags();
    }

    public MainWindow() throws IOException {
        initData();
        FXMLLoader fxmlLoader = new FXMLLoader(MainWindow.class.getResource("MainWindow.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        this.setMinWidth(340);
        this.setMinHeight(440);
        this.setScene(scene);
        this.setTitle("NudgerFX");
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
    }

    public static MainWindowController getController() {
        return controller;
    }

    public static MainWindow getInstance() {
        return instance;
    }
}
