package Controllers;

import OtherClasses.*;
import Windows.InitialWindow;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.DirectoryChooser;

import java.io.File;
import java.util.Locale;
import java.util.Objects;

public class InitialWindowController {

    @FXML
    public Button chooseDirBtn1;

    @FXML
    public Button chooseDirBtn2;

    @FXML
    public Button chooseDirBtn3;

    @FXML
    public ComboBox<Languages> languageBox;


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

    private final GameDirectories directories = GameDirectories.getInstance();

    private final static Translations translations = Translations.getInstance();

    private Languages language;

    @FXML
    void confirmDirectories(ActionEvent event) {
        if (!GameDirectories.checkValidity(mainDirectoryTXT.getText())) {
            Alert invalidGameDirectory = new Alert(Alert.AlertType.WARNING);
            invalidGameDirectory.setTitle(translations.getText("invalidGameDirectoryTitle"));
            invalidGameDirectory.setHeaderText(translations.getText("invalidGameDirectoryHeader"));
            invalidGameDirectory.setContentText(translations.getText("invalidGameDirectoryText"));
            invalidGameDirectory.showAndWait();
            return;
        }

        
        GameDirectories.setDirectories(mainDirectoryTXT.getText(), workingDirectoryTXT.getText(), modDirectoryTXT.getText());
        directories.setLanguage(language);
        GameDirectories.saveDirectories();
        States.reloadWorkStates();
        States.reloadGameStates();
        Countries.reloadWorkCountries();
        Countries.reloadGameCountries();
        InitialWindow.getInstance().close();
    }

    public void initLanguageBox() {
        languageBox.setItems(FXCollections.observableArrayList(Languages.values()));
        if (directories.getLanguage() != null) {
            languageBox.setValue(directories.getLanguage());
        } else {
            languageBox.setValue(Languages.ENGLISH);
        }

        setLanguage();
    }

    @FXML
    void setLanguage() {
        language = languageBox.getValue();
        switch (language) {
            case ENGLISH -> translations.setLocale(new Locale("en", "UK"));
            case CZECH -> translations.setLocale(new Locale("cs", "CZ"));
        }

        translations.changeLanguage();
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

    public void fillTextFields() {
        if (Objects.equals(directories.getGamePath(), "") && Objects.equals(directories.getWorkingDirPath(), "")) {
            mainDirectoryTXT.setText(GameDirectories.tryToGetDefaultGameDir());
            workingDirectoryTXT.setText(GameDirectories.tryToGetDefaultWorkingDir());
        } else {
            mainDirectoryTXT.setText(directories.getGamePath());
            workingDirectoryTXT.setText(directories.getWorkingDirPath());
            modDirectoryTXT.setText(directories.getModDirPath());
        }
    }

}
