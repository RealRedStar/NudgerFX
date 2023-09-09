package Models;

import javafx.beans.property.*;

import java.io.File;
import java.util.ArrayList;
import java.util.Objects;

public class State {
    private IntegerProperty id;
    private StringProperty name;
    private ObjectProperty<File> file;
    private StringProperty fileDirectory;
    private StringProperty owner;
    private ObjectProperty<ArrayList<String>> cores;


    public State(int id, String name, File file, String owner, ArrayList<String> cores) {
        this.id = new SimpleIntegerProperty(id);
        this.name = new SimpleStringProperty(name);
        this.file = new SimpleObjectProperty<>(file);
        this.fileDirectory = new SimpleStringProperty(file.getParentFile().getParentFile().getParentFile().getName());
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

    public String getFileDirectory() {
        return fileDirectory.get();
    }

    public StringProperty fileDirectoryProperty() {
        return fileDirectory;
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
        return getName();
    }

    public void setId(int id) {
        this.id.set(id);
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public void setFile(File file) {
        this.file.set(file);
    }

    public void setFileDirectory(String fileDirectory) {
        this.fileDirectory.set(fileDirectory);
    }

    public void setOwner(String owner) {
        this.owner.set(owner);
    }

    public void setCores(ArrayList<String> cores) {
        this.cores.set(cores);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        State state = (State) o;
        return Objects.equals(getId(), state.getId()) && Objects.equals(getName(), state.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName(), getFileDirectory());
    }

    public State createCopy() {
        return new State(getId(), getName(), getFile(), getOwner(), getCores());
    }
}
