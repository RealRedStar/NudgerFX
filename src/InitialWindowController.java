import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.DirectoryChooser;

import java.io.File;

public class InitialWindowController {

    @FXML
    public Button chooseDirBtn1;

    @FXML
    public Button chooseDirBtn2;

    @FXML
    public Button chooseDirBtn3;


    @FXML
    private Button confirmButton;

    @FXML
    private Button exitButton;

    @FXML
    private Label mainDirectoryLabel;

    @FXML
    private TextField mainDirectoryTXT;

    @FXML
    private Label modDirectoryLabel;

    @FXML
    private TextField modDirectoryTXT;

    @FXML
    private Label workingDirectoryLabel;

    @FXML
    private TextField workingDirectoryTXT;

    @FXML
    void confirmDirectories(ActionEvent event) {
        if (!GameDirectories.checkValidity(mainDirectoryTXT.getText())) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Nesprávná cesta hlavního adresáře hry.");
            alert.setHeaderText("Cesta k hlavnímu adresáři neobsahuje herní soubory.");
            alert.setContentText("Ujištěte se, zda je cesta správná a zda adresář obsahuje všechny herní soubory a složky.");
            alert.showAndWait();
            return;
        }

        GameDirectories.setDirectories(mainDirectoryTXT.getText(), workingDirectoryTXT.getText(), modDirectoryTXT.getText());
        GameDirectories.saveDirectories();
        Countries.reloadWorkCountries();
        Countries.reloadGameCountries();
        States.reloadWorkStates();
        States.reloadGameStates();
        InitialWindow.getInstance().close();
    }

    @FXML
    void exit(ActionEvent event) {
        InitialWindow.getInstance().close();
    }

    @FXML
    void loadFromFileChooser(ActionEvent event) {

        Button button = (Button) event.getSource();

        int number = Integer.parseInt(button.getId().split("Btn")[1]);

        DirectoryChooser directoryChooser = new DirectoryChooser();
        File dir = directoryChooser.showDialog(null);

        if (dir != null) {
            switch (number) {
                case 1 -> mainDirectoryTXT.setText(dir.getPath());
                case 2 -> workingDirectoryTXT.setText(dir.getPath());
                case 3 -> modDirectoryTXT.setText(dir.getPath());
            }
        }
    }

    void fillTextFields() {
        if (GameDirectories.getInstance() == null) {
            mainDirectoryTXT.setText(GameDirectories.tryToGetDefaultGameDir());
            workingDirectoryTXT.setText(GameDirectories.tryToGetDefaultWorkingDir());
        } else {
            GameDirectories directories = GameDirectories.getInstance();
            mainDirectoryTXT.setText(directories.getGamePath());
            workingDirectoryTXT.setText(directories.getWorkingDirPath());
            modDirectoryTXT.setText(directories.getModDirPath());
        }
    }

}
