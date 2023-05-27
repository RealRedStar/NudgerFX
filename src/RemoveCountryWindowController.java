import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;

import java.util.List;
import java.util.Optional;

public class RemoveCountryWindowController {

    @FXML
    private ListView<Country> countriesList;

    @FXML
    private Button exitBtn;

    @FXML
    private Button removeBtn;

    void reloadCountries() {
        ObservableList<Country> list = FXCollections.observableArrayList();
        countriesList.setItems(Countries.getWorkCountries());
    }

    @FXML
    void exit(ActionEvent event) {
        RemoveCountryWindow.getInstance().hide();
    }

    @FXML
    void removeCountry(ActionEvent event) {
        if (countriesList.getSelectionModel().getSelectedItems().size() == 0) {
            Alert nothingSelected = new Alert(Alert.AlertType.WARNING);
            nothingSelected.setTitle("Nebyl vybrán žádný národ pro odstranění");
            nothingSelected.setHeaderText("Nebyl vybrán žádný národ pro odstranění");
            nothingSelected.setContentText("Vyberte prosím národ ze seznamu, který chcete odstranit!");
            nothingSelected.showAndWait();
            return;
        }


        Country toBeRemoved = countriesList.getSelectionModel().getSelectedItem();
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Potvrzení akce");
        confirm.setHeaderText("Opravdu chcete odstranit vybraný národ?");
        confirm.setContentText("Následující akce vymaže z pracovního adresáře všechny soubory spojené s vybraným národem. \nTato akce je nevratná!");
        Optional<ButtonType> button = confirm.showAndWait();
        if (button.isPresent() && button.get() == ButtonType.OK) {
            Countries.remove(toBeRemoved);
        }
    }

}
