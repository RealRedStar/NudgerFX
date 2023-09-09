package OtherClasses;

import Windows.InitialWindow;
import Windows.MainWindow;
import javafx.application.Application;
import javafx.stage.Stage;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Objects;


public class Main extends Application {

    Stage initialWindow;

    Stage mainWindow;

    GameDirectories gameDirectories;

    private static final ArrayList<Stage> activeWindows = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) throws Exception {
        if (!Files.exists(Path.of(System.getenv("APPDATA") + "\\NudgerFX")) || !GameDirectories.initDirectories()) {
            initialWindow = new InitialWindow();
            initialWindow.setMinWidth(640);
            initialWindow.setMinHeight(280);
            initialWindow.showAndWait();
        }

        gameDirectories = GameDirectories.getInstance();
        if (Objects.equals(gameDirectories.getGamePath(), "") && Objects.equals(gameDirectories.getWorkingDirPath(), "")) {
            return;
        }

        mainWindow = new MainWindow();
        mainWindow.showAndWait();

    }

    public static ArrayList<Stage> getActiveWindows() {
        return activeWindows;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
