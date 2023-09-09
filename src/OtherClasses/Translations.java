package OtherClasses;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class Translations {
    private static Translations instance;

    private ResourceBundle texts;

    private static final String TEXT_FILE = "Lang.Text";

    private Translations() {
        texts = ResourceBundle.getBundle(TEXT_FILE);
    }

    public static Translations getInstance() {
        if (instance == null) {
            instance = new Translations();
        }
        return instance;
    }

    public void setLocale(Locale locale) {
        texts = ResourceBundle.getBundle(TEXT_FILE, locale);
    }

    public String getText(String key) {
        if (texts.containsKey(key)) {
            return texts.getString(key);
        }

        return "!" + key + "!";
    }

    public void changeLanguage() {
        for (Stage stage : Main.getActiveWindows()) {
            changeLanguage(stage);
        }
    }

    public void changeLanguage(Stage stage) {
        stage.setTitle(getText(stage.getClass().getSimpleName() + "Title"));
        Parent root = stage.getScene().getRoot();
        List<Node> components = root.lookupAll("*").stream().toList();
        changeLanguage(components);
    }

    public void changeLanguage(List<Node> components) {
        for (Node component : components) {
            if (component instanceof MenuBar) {
                MenuBar bar = (MenuBar) component;
                for (Menu menu : bar.getMenus()) {
                    if (menu.getId() != null) {
                        menu.setText(getText(menu.getId()));
                    }
                    for (MenuItem item : menu.getItems()) {
                        if (item.getId() != null)
                            item.setText(getText(item.getId()));
                    }

                }
            }
            if (component instanceof Labeled) {
                try {
                    Labeled current = (Labeled) component;
                    if (current.getId() == null)
                        continue;
                    current.setText(getText(current.getId()));
                } catch (Exception e) {

                }
            }
            if (component instanceof TableView<?>) {
                TableView<?> current = (TableView<?>) component;
                ObservableList<? extends TableColumn<?, ?>> columns = current.getColumns();
                for (TableColumn<?, ?> column : columns) {
                    if (column.getId() == null) {
                        continue;
                    }
                    column.setText(getText(column.getId()));
                }
                current.refresh();
            }
        }
    }


}
