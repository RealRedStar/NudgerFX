package CustomComponents;

import Models.State;
import Windows.AddNewCountryWindow;
import Controllers.AddNewCountryWindowController;
import javafx.geometry.Pos;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TableCell;

public class OwnerTableCell extends TableCell<State, String> {

    CheckBox checkBox;
    State current;
    AddNewCountryWindowController controller;

    public OwnerTableCell() {
        this.checkBox = new CheckBox();
        this.checkBox.setOnAction(event -> setOwner());
        this.checkBox.setAlignment(Pos.CENTER);
        this.controller = AddNewCountryWindow.getController();
    }

    private void setOwner() {
        if (checkBox.isSelected()) {
            controller.addStateOwned(current);
        } else {
            controller.removeStateOwned(current);
        }

    }

    @Override
    protected void updateItem(String item, boolean empty) {
        super.updateItem(item, empty);
        if (empty || item == null) {
            setText(null);
            setGraphic(null);
        } else {
            this.current = getTableView().getItems().get(getIndex());
            if (controller.country.getOwnedStates() != null)
                checkBox.setSelected(controller.country.getOwnedStates().contains(current));
            else
                checkBox.setSelected(false);
            setText(null);
            setGraphic(checkBox);
        }

    }


}
