import javafx.beans.property.*;

import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Objects;

public class State {
    private IntegerProperty id;
    private StringProperty name;
    private ObjectProperty<File> file;
    private StringProperty fileName;
    private StringProperty owner;
    private ObjectProperty<ArrayList<String>> cores;


    public State(int id, String name, File file, String owner, ArrayList<String> cores) {
        this.id = new SimpleIntegerProperty(id);
        this.name = new SimpleStringProperty(name);
        this.file = new SimpleObjectProperty<>(file);
        this.fileName = new SimpleStringProperty(file.getName());
        this.owner = new SimpleStringProperty(owner);
        this.cores = new SimpleObjectProperty<>(cores);
    }

    public int getId() {
        return id.get();
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public String getName() {
        return name.get();
    }

    public StringProperty nameProperty() {
        return name;
    }

    public File getFile() {
        return file.get();
    }

    public ObjectProperty<File> fileProperty() {
        return file;
    }

    public String getFileName() {
        return fileName.get();
    }

    public StringProperty fileNameProperty() {
        return fileName;
    }

    public String getOwner() {
        return owner.get();
    }

    public StringProperty ownerProperty() {
        return owner;
    }

    public ArrayList<String> getCores() {
        return cores.get();
    }

    public ObjectProperty<ArrayList<String>> coresProperty() {
        return cores;
    }

    @Override
    public String toString() {
        return getFileName();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        State state = (State) o;
        return Objects.equals(getId(), state.getId()) && Objects.equals(getName(), state.getName()) && Objects.equals(getFileName(), state.getFileName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName(), getFileName());
    }
}
