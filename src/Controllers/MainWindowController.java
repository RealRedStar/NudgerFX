package Controllers;

import OtherClasses.Translations;
import Windows.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

import java.io.IOException;

public class MainWindowController {

    @FXML
    public Button removeCountryBtn;
    @FXML
    private Button createCountryBtn;

    private static final Translations translations = Translations.getInstance();

    @FXML
    void openNewCountryWin(ActionEvent event) {
        try {
            if (AddNewCountryWindow.getInstance() == null) {
                AddNewCountryWindow countryWindow = new AddNewCountryWindow();
                countryWindow.showAndWait();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void openCreateCharacterWin(ActionEvent event) {
        try {
            if (CreateNewCharacterWindow.getInstance() == null) {
                CreateNewCharacterWindow window = new CreateNewCharacterWindow();
                window.showAndWait();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }




    public void exportFiles(ActionEvent event) {
        try {
            if (ExportWindow.getInstance() == null) {
                ExportWindow exportWindow = new ExportWindow();
                exportWindow.showAndWait();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void exit(ActionEvent event) {
        MainWindow.getInstance().hide();
    }

    public void aboutApp(ActionEvent event) {
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setTitle(translations.getText("infoTitle"));
        info.setHeaderText(translations.getText("infoHeader"));
        info.setContentText(translations.getText("infoText"));
        info.showAndWait();
    }

    public void openRemoveCountryWin(ActionEvent event) {
        try {
            if (RemoveCountryWindow.getInstance() == null) {
                RemoveCountryWindow countryWindow = new RemoveCountryWindow();
                countryWindow.showAndWait();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void openSettings(ActionEvent event) {
        try {
            if (InitialWindow.getInstance() == null) {
                InitialWindow settings = new InitialWindow();
                settings.showAndWait();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
