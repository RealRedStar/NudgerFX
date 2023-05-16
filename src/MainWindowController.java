import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.io.IOException;

public class MainWindowController {

    @FXML
    private Button createCountryBtn;

    @FXML
    void openNewCountryWin(ActionEvent event) {
        try {
            AddNewCountryWindow countryWindow = new AddNewCountryWindow();
            countryWindow.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
