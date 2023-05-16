import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

import java.io.File;
import java.util.ArrayList;

public class Country {
    private StringProperty tag;
    private StringProperty name;
    private int capitalID;
    private ObjectProperty<Color> color;
    private ObjectProperty<Image> flag;
    private ObjectProperty<ArrayList<State>> ownedStates;
    private ObjectProperty<ArrayList<State>> coreStates;

    public Country() {
        this("", "", -1, null, null);
    }

    public Country(String tag, String name, int capitalID, Color color, Image flag) {
        this.tag = new SimpleStringProperty(tag);
        this.name = new SimpleStringProperty(name);
        this.capitalID = capitalID;
        this.color = new SimpleObjectProperty<>(color);
        this.flag = new SimpleObjectProperty<>(flag);
        ownedStates = new SimpleObjectProperty<>(new ArrayList<State>());
        coreStates = new SimpleObjectProperty<>(new ArrayList<State>());
    }

    public String getTag() {
        return tag.get();
    }

    public StringProperty tagProperty() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag.set(tag);
    }

    public String getName() {
        return name.get();
    }

    public StringProperty nameProperty() {
        return name;
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public int getCapitalID() {
        return capitalID;
    }

    public void setCapitalID(int capitalID) {
        this.capitalID = capitalID;
    }

    public Color getColor() {
        return color.get();
    }

    public ObjectProperty<Color> colorProperty() {
        return color;
    }

    public void setColor(Color color) {
        this.color.set(color);
    }

    public Image getFlag() {
        return flag.get();
    }

    public ObjectProperty<Image> flagProperty() {
        return flag;
    }

    public void setFlag(Image flag) {
        this.flag.set(flag);
    }

    public ArrayList<State> getOwnedStates() {
        return ownedStates.get();
    }

    public ObjectProperty<ArrayList<State>> ownedStatesProperty() {
        return ownedStates;
    }

    public void setOwnedStates(ArrayList<State> ownedStates) {
        this.ownedStates.set(ownedStates);
    }

    public ArrayList<State> getCoreStates() {
        return coreStates.get();
    }

    public ObjectProperty<ArrayList<State>> coreStatesProperty() {
        return coreStates;
    }

    public void setCoreStates(ArrayList<State> coreStates) {
        this.coreStates.set(coreStates);
    }
}
