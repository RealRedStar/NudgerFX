import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import javax.swing.text.StyledEditorKit;
import java.io.IOException;
import java.util.ArrayList;

public class AddNewCountryWindow extends Stage {

    private static AddNewCountryWindowController controller;

    public AddNewCountryWindow() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(AddNewCountryWindow.class.getResource("AddNewCountryWindow.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 820, 570);
        this.setScene(scene);
        this.setTitle("Vytvořit nový národ");
        this.setMinHeight(570);
        this.setMinWidth(820);
        controller = fxmlLoader.getController();
        controller.reloadStates(false);
        controller.initTable();
        controller.bindComponents();
    }

    public static AddNewCountryWindowController getController() {
        return controller;
    }

}
