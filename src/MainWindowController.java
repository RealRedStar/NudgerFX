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
        info.setTitle("O aplikaci");
        info.setHeaderText("NudgerFX");
        info.setContentText("NudgerFX je aplikace určená pro tvorbu modifikací do hry Hearts of Iron IV. \n" +
                "Aplikaci vytvořil student Fakulty aplikovaných věd Západočeské univerzity v Plzni Ondřej Moravcsík.");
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
