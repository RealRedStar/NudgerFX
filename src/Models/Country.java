package Models;

import javafx.beans.property.*;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.Objects;

public class Country implements Comparable<Country> {
    private final StringProperty tag;
    private final StringProperty name;
    private final StringProperty capitalID;
    private final ObjectProperty<Color> color;
    private final ObjectProperty<Image> defaultFlag;
    private final ObjectProperty<Image> democraticFlag;
    private final ObjectProperty<Image> communistFlag;
    private final ObjectProperty<Image> fascistFlag;
    private final ObjectProperty<Image> neutralFlag;
    private final StringProperty defaultFlagPath;
    private final StringProperty democraticFlagPath;
    private final StringProperty communistFlagPath;
    private final StringProperty fascistFlagPath;
    private final StringProperty neutralFlagPath;
    private final ObjectProperty<ArrayList<State>> ownedStates;
    private final ObjectProperty<ArrayList<State>> coreStates;
    private final IntegerProperty democraticSupport;
    private final IntegerProperty communismSupport;
    private final IntegerProperty fascismSupport;
    private final IntegerProperty neutralitySupport;

    public Country() {
        this("", "", "", null, null);
    }

    public Country(String tag, String name, String capitalID, Color color, Image flag) {
        this(tag, name, capitalID, color, flag, null, null, null, null, "", "", "", "", "", 25, 25, 25, 25, new ArrayList<>(), new ArrayList<>());
    }

    public Country(String tag, String name, String capitalID, Color color, Image defaultFlag, Image democraticFlag, Image communistFlag, Image fascistFlag, Image neutralFlag, String defaultFlagPath, String democraticFlagPath, String communistFlagPath, String fascistFlagPath, String neutralFlagPath, int democraticSupport, int communismSupport, int fascismSupport, int neutralitySupport, ArrayList<State> ownedStates, ArrayList<State> coreStates) {
        this.tag = new SimpleStringProperty(tag);
        this.name = new SimpleStringProperty(name);
        this.capitalID = new SimpleStringProperty(String.valueOf(capitalID));
        this.color = new SimpleObjectProperty<>(color);
        this.defaultFlag = new SimpleObjectProperty<>(defaultFlag);
        this.democraticFlag = new SimpleObjectProperty<>(democraticFlag);
        this.communistFlag = new SimpleObjectProperty<>(communistFlag);
        this.fascistFlag = new SimpleObjectProperty<>(fascistFlag);
        this.neutralFlag = new SimpleObjectProperty<>(neutralFlag);
        this.defaultFlagPath = new SimpleStringProperty(defaultFlagPath);
        this.democraticFlagPath = new SimpleStringProperty(democraticFlagPath);
        this.communistFlagPath = new SimpleStringProperty(communistFlagPath);
        this.fascistFlagPath = new SimpleStringProperty(fascistFlagPath);
        this.neutralFlagPath = new SimpleStringProperty(neutralFlagPath);
        this.democraticSupport = new SimpleIntegerProperty(democraticSupport);
        this.communismSupport = new SimpleIntegerProperty(communismSupport);
        this.fascismSupport = new SimpleIntegerProperty(fascismSupport);
        this.neutralitySupport = new SimpleIntegerProperty(neutralitySupport);
        this.ownedStates = new SimpleObjectProperty<>(Objects.requireNonNullElseGet(ownedStates, ArrayList::new));
        this.coreStates = new SimpleObjectProperty<>(Objects.requireNonNullElseGet(coreStates, ArrayList::new));
    }

    public Country(String tag, String name, String capital, Color color, Image flag, String defaultFlagPath, ArrayList<State> ownedStates, ArrayList<State> coreStates) {
        this(tag, name, capital, color, flag, null, null, null, null, defaultFlagPath, "", "", "", "", 25, 25, 25, 25, ownedStates, coreStates);
    }

    public Image getDefaultFlag() {
        return defaultFlag.get();
    }

    public ObjectProperty<Image> defaultFlagProperty() {
        return defaultFlag;
    }

    public void setDefaultFlag(Image defaultFlag) {
        this.defaultFlag.set(defaultFlag);
    }

    public Image getDemocraticFlag() {
        return democraticFlag.get();
    }

    public ObjectProperty<Image> democraticFlagProperty() {
        return democraticFlag;
    }

    public void setDemocraticFlag(Image democraticFlag) {
        this.democraticFlag.set(democraticFlag);
    }

    public Image getCommunistFlag() {
        return communistFlag.get();
    }

    public ObjectProperty<Image> communistFlagProperty() {
        return communistFlag;
    }

    public void setCommunistFlag(Image communistFlag) {
        this.communistFlag.set(communistFlag);
    }

    public Image getFascistFlag() {
        return fascistFlag.get();
    }

    public ObjectProperty<Image> fascistFlagProperty() {
        return fascistFlag;
    }

    public void setFascistFlag(Image fascistFlag) {
        this.fascistFlag.set(fascistFlag);
    }

    public Image getNeutralFlag() {
        return neutralFlag.get();
    }

    public ObjectProperty<Image> neutralFlagProperty() {
        return neutralFlag;
    }

    public void setNeutralFlag(Image neutralFlag) {
        this.neutralFlag.set(neutralFlag);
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

    public String getCapitalID() {
        return capitalID.get();
    }

    public StringProperty capitalIDProperty() {
        return capitalID;
    }

    public void setCapitalID(String capitalID) {
        this.capitalID.set(capitalID);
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

    @Override
    public String toString() {
        return this.getName();
    }

    public int getDemocraticSupport() {
        return democraticSupport.get();
    }

    public IntegerProperty democraticSupportProperty() {
        return democraticSupport;
    }

    public void setDemocraticSupport(int democraticSupport) {
        this.democraticSupport.set(democraticSupport);
    }

    public int getCommunismSupport() {
        return communismSupport.get();
    }

    public IntegerProperty communismSupportProperty() {
        return communismSupport;
    }

    public void setCommunismSupport(int communismSupport) {
        this.communismSupport.set(communismSupport);
    }

    public int getFascismSupport() {
        return fascismSupport.get();
    }

    public IntegerProperty fascismSupportProperty() {
        return fascismSupport;
    }

    public void setFascismSupport(int fascismSupport) {
        this.fascismSupport.set(fascismSupport);
    }

    public int getNeutralitySupport() {
        return neutralitySupport.get();
    }

    public IntegerProperty neutralitySupportProperty() {
        return neutralitySupport;
    }

    public void setNeutralitySupport(int neutralitySupport) {
        this.neutralitySupport.set(neutralitySupport);
    }

    public String getDefaultFlagPath() {
        return defaultFlagPath.get();
    }

    public StringProperty defaultFlagPathProperty() {
        return defaultFlagPath;
    }

    public void setDefaultFlagPath(String defaultFlagPath) {
        this.defaultFlagPath.set(defaultFlagPath);
    }

    public String getDemocraticFlagPath() {
        return democraticFlagPath.get();
    }

    public StringProperty democraticFlagPathProperty() {
        return democraticFlagPath;
    }

    public void setDemocraticFlagPath(String democraticFlagPath) {
        this.democraticFlagPath.set(democraticFlagPath);
    }

    public String getCommunistFlagPath() {
        return communistFlagPath.get();
    }

    public StringProperty communistFlagPathProperty() {
        return communistFlagPath;
    }

    public void setCommunistFlagPath(String communistFlagPath) {
        this.communistFlagPath.set(communistFlagPath);
    }

    public String getFascistFlagPath() {
        return fascistFlagPath.get();
    }

    public StringProperty fascistFlagPathProperty() {
        return fascistFlagPath;
    }

    public void setFascistFlagPath(String fascistFlagPath) {
        this.fascistFlagPath.set(fascistFlagPath);
    }

    public String getNeutralFlagPath() {
        return neutralFlagPath.get();
    }

    public StringProperty neutralFlagPathProperty() {
        return neutralFlagPath;
    }

    public void setNeutralFlagPath(String neutralFlagPath) {
        this.neutralFlagPath.set(neutralFlagPath);
    }

    public Country createCopy() {
        return new Country(getTag(), getName(), getCapitalID(), getColor(), getDefaultFlag(), getDemocraticFlag(), getCommunistFlag(), getFascistFlag(), getNeutralFlag(), getDefaultFlagPath(), getDemocraticFlagPath(), getCommunistFlagPath(), getFascistFlagPath(), getNeutralFlagPath(), getDemocraticSupport(), getCommunismSupport(), getFascismSupport(), getNeutralitySupport(), getOwnedStates(), getCoreStates());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Country country = (Country) o;
        return Objects.equals(tag.get(), country.tag.get()) && Objects.equals(name.get(), country.name.get());
    }

    @Override
    public int hashCode() {
        return Objects.hash(tag.get(), name.get());
    }

    @Override
    public int compareTo(Country o) {
        return this.getName().compareTo(o.getName());
    }

    public enum FlagTypes {
        DEFAULT, DEMOCRATIC, COMMUNIST, FASCIST, NEUTRAL
    }
}
