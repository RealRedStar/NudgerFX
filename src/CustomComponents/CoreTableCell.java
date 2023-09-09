package CustomComponents;

import Models.State;
import Windows.AddNewCountryWindow;
import Controllers.AddNewCountryWindowController;
import javafx.geometry.Pos;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TableCell;

import java.util.ArrayList;

public class CoreTableCell extends TableCell<State, ArrayList<String>> {

    CheckBox checkBox;
    State current;
    AddNewCountryWindowController controller;

    public CoreTableCell() {
        this.checkBox = new CheckBox();
        this.checkBox.setOnAction(event -> setCore());
        this.checkBox.setAlignment(Pos.CENTER);
        this.controller = AddNewCountryWindow.getController();
    }

    @Override
    protected void updateItem(ArrayList<String> item, boolean empty) {
        super.updateItem(item, empty);
        if (empty || item == null) {
            setText(null);
            setGraphic(null);
        } else {
            this.current = getTableView().getItems().get(getIndex());
            if (controller.country.getCoreStates() != null)
                checkBox.setSelected(controller.country.getCoreStates().contains(current));
            else
                checkBox.setSelected(false);
            setText(null);
            setGraphic(checkBox);
        }
    }

    private void setCore() {
        if (checkBox.isSelected()) {
            controller.addStateCore(current);
        } else {
            controller.removeStateCore(current);
        }
    }
}
