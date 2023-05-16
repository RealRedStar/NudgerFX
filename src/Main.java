import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class Main extends Application {

    Stage initialWindow;

    Stage newCountryWindow;

    Stage mainWindow;

    GameDirectories gameDirectories;

    @Override
    public void start(Stage primaryStage) throws Exception {
        if (!GameDirectories.initDirectories()) {
            initialWindow = new InitialWindow();
            initialWindow.setMinWidth(640);
            initialWindow.setMinHeight(280);
            initialWindow.showAndWait();
        }

        gameDirectories = GameDirectories.getInstance();
        if (gameDirectories == null) {
            return;
        }

        mainWindow = new MainWindow();
        mainWindow.showAndWait();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
