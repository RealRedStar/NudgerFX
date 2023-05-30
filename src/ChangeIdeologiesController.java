import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;

public class ChangeIdeologiesController {

    @FXML
    private Button cancelBtn;

    @FXML
    private Spinner<Integer> communistSpinner;

    @FXML
    private Button confirmBtn;

    @FXML
    private Spinner<Integer> democraticSpinner;

    @FXML
    private Spinner<Integer> fascistSpinner;

    @FXML
    private Spinner<Integer> neutralitySpinner;

    private Country country;

    void initSpinners() {
        democraticSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, country.getDemocraticSupport()));
        communistSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, country.getCommunismSupport()));
        fascistSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, country.getFascismSupport()));
        neutralitySpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, country.getNeutralitySupport()));
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    @FXML
    void cancel(ActionEvent event) {
        ChangeIdeologiesWindow.getInstance().close();
    }

    @FXML
    void confirm(ActionEvent event) {
        if (validateData()) {
            country.setDemocraticSupport(democraticSpinner.getValue());
            country.setCommunismSupport(communistSpinner.getValue());
            country.setFascismSupport(fascistSpinner.getValue());
            country.setNeutralitySupport(neutralitySpinner.getValue());
            ChangeIdeologiesWindow.getInstance().close();
        }
    }

    private boolean validateData() {
        int sum = democraticSpinner.getValue() + communistSpinner.getValue() + fascistSpinner.getValue() + neutralitySpinner.getValue();

        if (sum != 100) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Nesprávné hodnoty ideologiích");
            alert.setHeaderText("Nesprávné hodnoty ideologiích");
            alert.setContentText("Součet všech popularit jednotlivých ideologiích musí být přesně 100 %!");
            alert.showAndWait();
            return false;
        }

        return true;

    }

}
