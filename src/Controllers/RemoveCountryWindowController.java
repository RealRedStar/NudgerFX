package Controllers;

import OtherClasses.Countries;
import Models.Country;
import OtherClasses.Translations;
import Windows.RemoveCountryWindow;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;

import java.util.Optional;

public class RemoveCountryWindowController {

    @FXML
    private ListView<Country> countriesList;

    @FXML
    private Button exitBtn;

    @FXML
    private Button removeBtn;

    private static final Translations translations = Translations.getInstance();

    public void reloadCountries() {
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
            nothingSelected.setTitle(translations.getText("nothingSelectedTitle"));
            nothingSelected.setHeaderText(translations.getText("nothingSelectedHeader"));
            nothingSelected.setContentText(translations.getText("nothingSelectedText"));
            nothingSelected.showAndWait();
            return;
        }


        Country toBeRemoved = countriesList.getSelectionModel().getSelectedItem();
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle(translations.getText("confirmRemoveTitle"));
        confirm.setHeaderText(translations.getText("confirmRemoveHeader"));
        confirm.setContentText(translations.getText("confirmRemoveText"));
        Optional<ButtonType> button = confirm.showAndWait();
        if (button.isPresent() && button.get() == ButtonType.OK) {
            Countries.remove(toBeRemoved);
        }
    }

}
