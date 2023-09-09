package Controllers;

import Models.Country;
import OtherClasses.Translations;
import Windows.ChangeIdeologiesWindow;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.converter.IntegerStringConverter;

public class ChangeIdeologiesController {

    @FXML
    public TextField sumTXT;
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

    private static final Translations translations = Translations.getInstance();

    public void initSpinners() {
        democraticSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, country.getDemocraticSupport()));
        democraticSpinner.getValueFactory().setConverter(new SpinnerValidator());
        democraticSpinner.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                democraticSpinner.getValueFactory().setValue(oldValue);
            } else {
                democraticSpinner.getValueFactory().setValue(newValue);
            }
            calculateSum();
        });
        democraticSpinner.getValueFactory().setValue(null);
        communistSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, country.getCommunismSupport()));
        communistSpinner.getValueFactory().setConverter(new SpinnerValidator());
        communistSpinner.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                communistSpinner.getValueFactory().setValue(oldValue);
            } else {
                communistSpinner.getValueFactory().setValue(newValue);
            }
            calculateSum();
        });
        communistSpinner.getValueFactory().setValue(null);
        fascistSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, country.getFascismSupport()));
        fascistSpinner.getValueFactory().setConverter(new SpinnerValidator());
        fascistSpinner.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                fascistSpinner.getValueFactory().setValue(oldValue);
            } else {
                fascistSpinner.getValueFactory().setValue(newValue);
            }
            calculateSum();
        });
        fascistSpinner.getValueFactory().setValue(null);
        neutralitySpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, country.getNeutralitySupport()));
        neutralitySpinner.getValueFactory().setConverter(new SpinnerValidator());
        neutralitySpinner.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                neutralitySpinner.getValueFactory().setValue(oldValue);
            } else {
                neutralitySpinner.getValueFactory().setValue(newValue);
            }
            calculateSum();
        });
        neutralitySpinner.getValueFactory().setValue(null);
    }

    private void calculateSum() {
        try {
            int sum = democraticSpinner.getValue() + communistSpinner.getValue() + fascistSpinner.getValue() + neutralitySpinner.getValue();
            sumTXT.setText(sum + "%");
        } catch (NullPointerException e) {
            sumTXT.setText("0%");
        }
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    @FXML
    public void cancel() {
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
            Alert invalidSumAlert = new Alert(Alert.AlertType.WARNING);
            invalidSumAlert.setTitle(translations.getText("invalidSumAlertTitle"));
            invalidSumAlert.setHeaderText(translations.getText("invalidSumAlertHeader"));
            invalidSumAlert.setContentText(translations.getText("invalidSumAlertText"));
            invalidSumAlert.showAndWait();
            return false;
        }

        return true;

    }

    private static class SpinnerValidator extends IntegerStringConverter {

        @Override
        public String toString(Integer value) {
            return value + "%";
        }

        @Override
        public Integer fromString(String value) {
            try {
                String percentageValue = value.replace("%", "").replace(" ", "");
                return Integer.parseInt(percentageValue);
            } catch (NumberFormatException e) {
                return null;
            }
        }
    }

}
