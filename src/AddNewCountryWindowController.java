import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.embed.swing.SwingFXUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.List;

public class AddNewCountryWindowController {

    @FXML
    public Button flagBtn;

    @FXML
    public ImageView flagView;

    @FXML
    public ComboBox<Country> presetComboBox;

    @FXML
    public Label presetLabel;

    public CustomComponents.FlagChooser flagChooser;

    @FXML
    private Button cancelButton;

    @FXML
    private TextField capitalTXT;

    @FXML
    private ColorPicker colorNation;

    @FXML
    private Button confirmButton;

    @FXML
    private TableColumn<State, ArrayList<String>> coreColumn;

    @FXML
    private TableColumn<State, String> fileColumn;

    @FXML
    private TableColumn<State, Integer> idColumn;

    @FXML
    private TextField nameTXT;

    @FXML
    private CheckBox onlyExistingStates;

    @FXML
    private TableColumn<State, String> ownerColumn;

    @FXML
    private TableColumn<State, String> stateColumn;

    @FXML
    private TableView<State> statesTableView;

    @FXML
    private TextField tagTXT;

    Country country;

    private final GameDirectories directories;

    private static ObservableList<State> allOwnedStates;

    private static ObservableList<State> workDirOwnedStates;

    private static Hashtable<String, ArrayList<State>> countriesOwnedStates;

    private static Hashtable<String, ArrayList<State>> countriesCoreStates;

    private static ObservableList<Country> countries;


    public AddNewCountryWindowController() {
        directories = GameDirectories.getInstance();
        countriesOwnedStates = new Hashtable<>();
        countriesCoreStates = new Hashtable<>();
    }

    public void initComboBox() {
        if (presetComboBox != null) {
            presetComboBox.getItems().add(new Country());
        }
    }


    public void bindComponents() {
        Country selectedCountry = new Country();
        if (presetComboBox != null) {
            if (presetComboBox.getValue() != null) {
                selectedCountry = presetComboBox.getValue();
            } else {
                selectedCountry = presetComboBox.getItems().get(0);
            }
        }

        country = new Country(selectedCountry.getTag(), selectedCountry.getName(), selectedCountry.getCapitalID(), selectedCountry.getColor(),
                selectedCountry.getDefaultFlag(), selectedCountry.getDemocraticFlag(), selectedCountry.getCommunistFlag(), selectedCountry.getFascistFlag(), selectedCountry.getNeutralFlag(),
                selectedCountry.getOwnedStates(), selectedCountry.getCoreStates());

        tagTXT.textProperty().bindBidirectional(country.tagProperty());
        nameTXT.textProperty().bindBidirectional(country.nameProperty());
        capitalTXT.textProperty().bindBidirectional(country.capitalIDProperty());
        colorNation.valueProperty().bindBidirectional(country.colorProperty());
        flagChooser.getDefaultFlagView().imageProperty().bindBidirectional(country.defaultFlagProperty());
        flagChooser.getCommunistFlagView().imageProperty().bindBidirectional(country.communistFlagProperty());
        flagChooser.getDemocraticFlagView().imageProperty().bindBidirectional(country.democraticFlagProperty());
        flagChooser.getFascistFlagView().imageProperty().bindBidirectional(country.fascistFlagProperty());
        flagChooser.getNeutralFlagView().imageProperty().bindBidirectional(country.neutralFlagProperty());
    }

    public void addStateOwned(State state) {
        if (!country.getOwnedStates().contains(state)) {
            country.getOwnedStates().add(state);
        }
    }

    public void removeStateOwned(State state) {
        country.getOwnedStates().remove(state);
    }

    public void addStateCore(State state) {
        if (!country.getCoreStates().contains(state)) {
            country.getCoreStates().add(state);
        }
    }

    public void removeStateCore(State state) {
        country.getCoreStates().remove(state);
    }


    void initTable() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        stateColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        fileColumn.setCellValueFactory(new PropertyValueFactory<>("fileDirectory"));
        ownerColumn.setCellValueFactory(new PropertyValueFactory<>("owner"));
        ownerColumn.setCellFactory(column -> {
            OwnerTableCell cell = new OwnerTableCell();
            cell.setAlignment(Pos.CENTER);
            return cell;
        });
        coreColumn.setCellValueFactory(new PropertyValueFactory<>("cores"));
        coreColumn.setCellFactory(column -> {
            CoreTableCell cell = new CoreTableCell();
            cell.setAlignment(Pos.CENTER);
            return cell;
        });

        statesTableView.getSortOrder().add(idColumn);
        idColumn.setSortType(TableColumn.SortType.ASCENDING);
        statesTableView.sort();
    }

    void reloadStates(boolean showOnlyFromWorkDir) {
        ObservableList<State> states = FXCollections.observableArrayList();

        if (workDirOwnedStates == null) {
            workDirOwnedStates = FXCollections.observableArrayList();

            File[] files = new File(directories.getWorkingDirPath() + "\\history\\states").listFiles();
            if (files != null && files.length > 0) {
                for (File file : files) {
                    int stateId = getId(file);
                    String stateName = getStateName(stateId, false);
                    String owner = getStateOwner(file);
                    ArrayList<String> cores = getStateCores(file);
                    State state = new State(stateId, stateName, file, owner, cores);
                    workDirOwnedStates.add(state);
                    if (!countriesOwnedStates.containsKey(owner))
                        countriesOwnedStates.put(owner, new ArrayList<>());

                    countriesOwnedStates.get(owner).add(state);

                    for (String core : cores) {
                        if (!countriesCoreStates.containsKey(core))
                            countriesCoreStates.put(core, new ArrayList<>());
                        countriesCoreStates.get(core).add(state);
                    }
                }
            }
        }

        states.addAll(workDirOwnedStates);


        if (!showOnlyFromWorkDir) {
            if (allOwnedStates == null) {
                allOwnedStates = FXCollections.observableArrayList();

                File[] files = new File(directories.getGamePath() + "\\history\\states").listFiles();
                if (files != null && files.length > 0) {
                    for (File file : files) {
                        int stateId = getId(file);
                        String stateName = getStateName(stateId, false);
                        String owner = getStateOwner(file);
                        ArrayList<String> cores = getStateCores(file);
                        State state = new State(stateId, stateName, file, owner, cores);
                        if (!workDirOwnedStates.contains(state))
                            allOwnedStates.add(state);

                        if (!countriesOwnedStates.containsKey(owner))
                            countriesOwnedStates.put(owner, new ArrayList<>());

                        countriesOwnedStates.get(owner).add(state);

                        for (String core : cores) {
                            if (!countriesCoreStates.containsKey(core))
                                countriesCoreStates.put(core, new ArrayList<>());
                            countriesCoreStates.get(core).add(state);
                        }
                    }
                }
            }
            states.addAll(allOwnedStates);
        }

        statesTableView.setItems(states);
        statesTableView.getSortOrder().add(idColumn);
        idColumn.setSortType(TableColumn.SortType.ASCENDING);
        statesTableView.sort();
    }

    public void reloadCountries() {
        if (countries == null) {
            countries = FXCollections.observableArrayList();
            countries.add(new Country());

            File[] files = new File(directories.getWorkingDirPath() + "\\history\\countries").listFiles();
            if (files != null && files.length > 0) {
                for (File file : files) {
                    String tag = file.getName().split(" - ")[0];
                    String name = file.getName().split(" - ")[1].split("\\.")[0];
                    String capital = getCountryCapital(file);
                    Color color = getCountryColor(getCountryPath(tag));
                    ArrayList<State> ownedStates = countriesOwnedStates.get(tag);
                    ArrayList<State> coreStates = countriesCoreStates.get(tag);
                    Image defaultFlag = getCountryFlag(tag, Country.FlagTypes.DEFAULT);
                    Image democraticFlag = getCountryFlag(tag, Country.FlagTypes.DEMOCRATIC);
                    Image communistFlag = getCountryFlag(tag, Country.FlagTypes.COMMUNIST);
                    Image fascistFlag = getCountryFlag(tag, Country.FlagTypes.FASCIST);
                    Image neutralFlag = getCountryFlag(tag, Country.FlagTypes.NEUTRAL);
                    Country country = new Country(tag, name, capital, color, defaultFlag, democraticFlag, communistFlag, fascistFlag, neutralFlag, ownedStates, coreStates);
                    countries.add(country);
                }
            }

            files = new File(directories.getGamePath() + "\\history\\countries").listFiles();
            if (files != null && files.length > 0) {
                for (File file : files) {
                    String tag = file.getName().split(" - ")[0];
                    String name = file.getName().split(" - ")[1].split("\\.")[0];
                    String capital = getCountryCapital(file);
                    Color color = getCountryColor(getCountryPath(tag));
                    ArrayList<State> ownedStates = countriesOwnedStates.get(tag);
                    ArrayList<State> coreStates = countriesCoreStates.get(tag);
                    Image defaultFlag = getCountryFlag(tag, Country.FlagTypes.DEFAULT);
                    Image democraticFlag = getCountryFlag(tag, Country.FlagTypes.DEMOCRATIC);
                    Image communistFlag = getCountryFlag(tag, Country.FlagTypes.COMMUNIST);
                    Image fascistFlag = getCountryFlag(tag, Country.FlagTypes.FASCIST);
                    Image neutralFlag = getCountryFlag(tag, Country.FlagTypes.NEUTRAL);
                    Country country = new Country(tag, name, capital, color, defaultFlag, democraticFlag, communistFlag, fascistFlag, neutralFlag, ownedStates, coreStates);
                    if (!countries.contains(country))
                        countries.add(country);
                }
            }
        }

        presetComboBox.setItems(countries);
        presetComboBox.getItems().sort(Comparator.naturalOrder());
    }

    private String getCountryPath(String tag) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(directories.getGamePath() + "\\common\\country_tags\\00_countries.txt"));

            String line = reader.readLine();
            while (line != null) {
                if (line.contains(tag)) {
                    line = line.split("\"")[1];
                    line = line.split("/")[1];
                    return directories.getGamePath() + "\\common\\countries\\" + line;
                }
                line = reader.readLine();
            }
            reader.close();

            reader = new BufferedReader(new FileReader(directories.getGamePath() + "\\common\\country_tags\\01_countries.txt"));

            line = reader.readLine();
            while (line != null) {
                if (line.contains(tag)) {
                    line = line.split("\"")[1];
                    line = line.split("/")[1];
                    return directories.getGamePath() + "\\common\\countries\\" + line;
                }
                line = reader.readLine();
            }

            reader.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        if (Files.exists(Path.of(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt"))) {
            try {
                BufferedReader reader = new BufferedReader(new FileReader(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt"));

                String line = reader.readLine();
                while (line != null) {
                    if (line.contains(tag)) {
                        line = line.split("\"")[1];
                        line = line.split("/")[1];
                        return directories.getWorkingDirPath() + "\\common\\countries\\" + line;
                    }
                    line = reader.readLine();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return "";
    }

//    private Color getCountryColor(String tag, String name) {
//        try {
//            BufferedReader reader = new BufferedReader(new FileReader(directories.getGamePath() + "\\common\\countries\\" + name + ".txt"));
//
//            String line = reader.readLine();
//            while (line != null) {
//                if (line.contains("color")) {
//                    line = line.substring(line.indexOf("{") + 1, line.indexOf("}")).trim();
//                    String[] colors = line.split("\\s+");
//                    Color color = Color.rgb(Integer.parseInt(colors[0]), Integer.parseInt(colors[1]), Integer.parseInt(colors[2]));
//                    return color;
//                }
//                line = reader.readLine();
//            }
//
//
//        } catch (FileNotFoundException e) {
//            return getCountryColor(getCountryPath(tag));
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//        return null;
//    }

    private Color getCountryColor(String path) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(path));

            String line = reader.readLine();
            while (line != null) {
                if (line.contains("color")) {
                    line = line.substring(line.indexOf("{") + 1, line.indexOf("}")).trim();
                    String[] colors = line.split("\\s+");
                    Color color = Color.rgb(Integer.parseInt(colors[0]), Integer.parseInt(colors[1]), Integer.parseInt(colors[2]));
                    return color;
                }
                line = reader.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return null;
    }

    private String getCountryCapital(File file) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line = reader.readLine();
            while (line != null) {
                if (line.contains("capital=") || line.contains("capital =")) {
                    if (line.contains("capital")) {
                        return line.replaceAll("\\s", "").split("=")[1].split("#")[0];
                    }
                }
                line = reader.readLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return "";
    }

    private void saveStates() {
        try {
//            if (!Files.exists(Path.of(path + "\\history"))) {
//                Files.createDirectory(Path.of(path + "\\history"));
//            }
//
//            if (!Files.exists(Path.of(path + "\\history\\states"))) {
//                Files.createDirectory(Path.of(path + "\\history\\states"));
//            }

            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\history\\states"));

            String path = directories.getWorkingDirPath() + "\\history\\states";

            for (State state : country.getOwnedStates()) {
                File newState = new File(path + "\\" + state.getFile().getName());
                BufferedWriter writer;
                List<String> lines;
                if (newState.exists()) {
                    lines = Files.readAllLines(newState.toPath());
                } else {
                    lines = Files.readAllLines(state.getFile().toPath());
                }

                writer = new BufferedWriter(new FileWriter(newState));


                boolean alreadyCored = false;

                if (lines.contains("add_core_of = " + tagTXT.getText())) {
                    alreadyCored = true;
                }

                boolean foundHistoryTag = false;
                boolean insideHistoryGap = false;
                for (String line : lines) {
                    if (!line.contains("owner")) {
                        writer.append(line).append("\n");

                        if (line.contains("history") || foundHistoryTag) {
                            foundHistoryTag = true;
                            if (line.contains("{"))
                                insideHistoryGap = true;
                        }

                        if (insideHistoryGap) {
                            writer.append("owner = ").append(tagTXT.getText()).append("\n");
                            if (country.getCoreStates().contains(state) && !alreadyCored) {
                                writer.append("add_core_of = ").append(tagTXT.getText()).append("\n");
                            }
                            insideHistoryGap = false;
                            foundHistoryTag = false;
                        }
                    }
                }
                writer.close();

            }


        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private ArrayList<String> getStateCores(File file) {
        ArrayList<String> cores = new ArrayList<>();

        try {
            BufferedReader bf = new BufferedReader(new FileReader(file));
            String line = bf.readLine();
            while (line != null) {
                if (line.contains("add_core_of =")) {
                    cores.add(line.split("= ")[1]);
                }
                line = bf.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return cores;

    }

    private String getStateOwner(File file) {
        try {
            BufferedReader bf = new BufferedReader(new FileReader(file));
            String line = bf.readLine();
            while (line != null) {
                if (line.contains("owner =")) {
                    return line.split("= ")[1];
                }
                line = bf.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }

    private int getId(File file) {
        try {
            BufferedReader bf = new BufferedReader(new FileReader(file));
            String line = bf.readLine();
            while (line != null) {
                if (line.contains("id=")) {
                    return Integer.parseInt(line.split("=")[1]);
                } else if (line.contains("id = ")) {
                    try {
                        return Integer.parseInt(line.trim().split(" ")[2]);
                    } catch (Exception e) {
                        System.out.println(file.getName());
                    }
                }
                line = bf.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return -1;
    }

    private String getStateName(int id, boolean fromWorkingDirectory) {
        try {
            BufferedReader bf;
            if (!fromWorkingDirectory)
                bf = new BufferedReader(new FileReader(directories.getGamePath() + "\\localisation\\english\\state_names_l_english.yml"));
            else
                bf = new BufferedReader(new FileReader(directories.getWorkingDirPath() + "\\localisation\\english\\state_names_l_english.yml"));

            String line = bf.readLine();
            while (line != null) {
                if (line.contains("STATE_" + id + ":0") || line.contains("STATE_" + id + ":1") || line.contains("STATE_" + id + ":2")) {
                    return line.split("\"")[1];
                }
                line = bf.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }


    @FXML
    void addNewCountry(ActionEvent event) {
        if (validateData()) {
            saveStates();
            createCountry();
            saveFlag();
        }
    }

    private Image getCountryFlag(String tag, Country.FlagTypes flagType) {
        Image flag;
        try {
            File fileFromWorkDir = null;
            File fileFromGameDir = null;
            switch (flagType) {
                case DEFAULT -> {
                    fileFromWorkDir = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\" + tag + ".tga");
                    fileFromGameDir = new File(directories.getGamePath() + "\\gfx\\flags\\" + tag + ".tga");
                }
                case DEMOCRATIC -> {
                    fileFromWorkDir = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\" + tag + "_democratic.tga");
                    fileFromGameDir = new File(directories.getGamePath() + "\\gfx\\flags\\" + tag + "_democratic.tga");
                }
                case COMMUNIST -> {
                    fileFromWorkDir = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\" + tag + "_communism.tga");
                    fileFromGameDir = new File(directories.getGamePath() + "\\gfx\\flags\\" + tag + "_communism.tga");
                }
                case FASCIST -> {
                    fileFromWorkDir = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\" + tag + "_fascism.tga");
                    fileFromGameDir = new File(directories.getGamePath() + "\\gfx\\flags\\" + tag + "_fascism.tga");
                }
                case NEUTRAL -> {
                    fileFromWorkDir = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\" + tag + "_neutrality.tga");
                    fileFromGameDir = new File(directories.getGamePath() + "\\gfx\\flags\\" + tag + "_neutrality.tga");
                }
            }

            if (fileFromWorkDir.exists()) {
                flag = SwingFXUtils.toFXImage(ImageIO.read(fileFromWorkDir), null);
                return flag;
            }

            if (fileFromGameDir.exists()) {
                flag = SwingFXUtils.toFXImage(ImageIO.read(fileFromGameDir), null);
                return flag;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private void saveFlag() {
        if (country.getDefaultFlag() == null)
            return;

        try {
            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags"));
            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\medium"));
            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\small"));

            BufferedImage flag = SwingFXUtils.fromFXImage(country.getDefaultFlag(), null);
            BufferedImage bigFlag = new BufferedImage(82, 52, BufferedImage.TYPE_INT_ARGB);
            BufferedImage mediumFlag = new BufferedImage(41, 26, BufferedImage.TYPE_INT_ARGB);
            BufferedImage smallFlag = new BufferedImage(10, 7, BufferedImage.TYPE_INT_ARGB);

            Graphics2D g = bigFlag.createGraphics();
            g.drawImage(flag, 0, 0, 82, 52, null);
            g.dispose();

            g = mediumFlag.createGraphics();
            g.drawImage(flag, 0, 0, 41, 26, null);
            g.dispose();

            g = smallFlag.createGraphics();
            g.drawImage(flag, 0, 0, 10, 7, null);
            g.dispose();

            File bigFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\" + country.getTag() + ".tga");
            File mediumFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\medium\\" + country.getTag() + ".tga");
            File smallFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\small\\" + country.getTag() + ".tga");

            ImageIO.write(bigFlag, "TGA", bigFlagFile);
            ImageIO.write(mediumFlag, "TGA", mediumFlagFile);
            ImageIO.write(smallFlag, "TGA", smallFlagFile);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void createCountry() {
        try {
            List<String> tagFile;
            BufferedWriter bf;
            if (Files.exists(Path.of(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt"))) {
                tagFile = Files.readAllLines(Path.of(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt"));
                bf = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt"));
            } else {
                Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt").getParent());
                Files.createFile(Path.of(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt"));
                tagFile = Files.readAllLines(Path.of(directories.getGamePath() + "\\common\\country_tags\\00_countries.txt"));
                bf = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt"));
            }
            bf.append(tagTXT.getText()).append(" = \"countries/").append(nameTXT.getText()).append(".txt\"").append("\n");
            for (String s : tagFile) {
                bf.append(s).append("\n");
            }
            bf.close();

            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\common\\countries\\" + nameTXT.getText() + ".txt").getParent());
            bf = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\common\\countries\\" + nameTXT.getText() + ".txt"));

            bf.append("graphical_culture = eastern_european_gfx\n");
            bf.append("graphical_culture_2d = eastern_european_2d\n\n");
            bf.append(String.format("color = { %d  %d  %d }", (int) (colorNation.getValue().getRed() * 255), (int) (colorNation.getValue().getGreen() * 255), (int) (colorNation.getValue().getBlue() * 255)));
            bf.close();

            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\history\\countries\\" + tagTXT.getText() + " - " + nameTXT.getText() + ".txt").getParent());
            bf = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\history\\countries\\" + tagTXT.getText() + " - " + nameTXT.getText() + ".txt"));

            if (!capitalTXT.getText().equals("")) {
                bf.append("capital = ").append(capitalTXT.getText()).append("\n");
            }
            bf.append("set_research_slots = 4").append("\n");
            bf.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean validateData() {
        /* Kontrola, zda Tag obsahuje přesně 3 znaky a zda není prázdný */
        if (!tagTXT.getText().matches("^[a-zA-Z]{3}$")) {
            Alert wrongTag = new Alert(Alert.AlertType.WARNING);
            wrongTag.setTitle("Špatně formátovaný tag");
            wrongTag.setHeaderText("Tag nesplňuje požadavky");
            wrongTag.setContentText("Tag se musí skládat ze 3 písmen a nesmí obsahovat žádné číslice, a nebo speciální znaky!");
            wrongTag.showAndWait();
            return false;
        }

        /* Kontrola, zda daná země s tímto tagem neexistuje, pokud ano, je o tom uživatel obeznámen */
        for (Country country : countries) {
            if (Objects.equals(country.getTag(), tagTXT.getText())) {
                Alert similarTag = new Alert(Alert.AlertType.CONFIRMATION);
                similarTag.setTitle("Národ s daným tagem již existuje");
                similarTag.setHeaderText("Národ s daným tagem již existuje");
                similarTag.setContentText("Vytvoří se nové soubory s existujícím národem v pracovním adresáři. Pokud se již národ v adresáři nachází, přepíše se. \nChcete pokračovat?");
                Optional<ButtonType> button = similarTag.showAndWait();
                if (button.isPresent() && button.get() != ButtonType.OK) {
                    return false;
                }
                break;
            }
        }


        /* Kontrola, zda název nového národa není prázdný */
        if (!nameTXT.getText().matches("^[a-zA-Z]+$")) {
            Alert wrongName = new Alert(Alert.AlertType.WARNING);
            wrongName.setTitle("Špatně formátovaný název národa");
            wrongName.setHeaderText("Název nesplňuje požadavky");
            wrongName.setContentText("Název se musí skládat pouze z velkých a malých písmen a nesmí být prázdný!");
            wrongName.showAndWait();
            return false;
        }

        /* Zkontroluje se, zda uživatel zadal ID státu, ze kterého bude potom vybráno hlavní město. Dále se provede kontrola, zda daný národ obsahuje takový stát */
        if (!capitalTXT.getText().equals("")) {
            /* Kontrola, zda je v TextFieldu pouze a jenom číslo (očekává se ID státu) */
            if (!capitalTXT.getText().matches("^[0-9]+$")) {
                Alert wrongCapital = new Alert(Alert.AlertType.WARNING);
                wrongCapital.setTitle("Špatně formátovaný ID hlavního města");
                wrongCapital.setHeaderText("ID hlavního města nesplňuje požadavky");
                wrongCapital.setContentText("ID musí být celočíselný údaj indikující číslo státu, který bude použit jako hlavní město národa!");
                wrongCapital.showAndWait();
                return false;
            }
            /* Nyní se provede kontrola, zda nový národ vlastní stát s daným ID. */
            boolean found = false;
            for (State state : country.getOwnedStates()) {
                if (state.getId() == Integer.parseInt(capitalTXT.getText())) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                Alert capitalNotFound = new Alert(Alert.AlertType.WARNING);
                capitalNotFound.setTitle("Národ vybraný stát nevlastní");
                capitalNotFound.setHeaderText("Národ vybraný stát nevlastní");
                capitalNotFound.setContentText("Národ nevlastní stát dle vybraného ID, nebo stát s vybraným ID neexistuje!");
                capitalNotFound.showAndWait();
                return false;
            }
        }

        /* Kontrola, zda barva náhodou není null */
        if (colorNation.getValue() == null) {
            Alert wrongColor = new Alert(Alert.AlertType.WARNING);
            wrongColor.setTitle("Nesprávná barva");
            wrongColor.setHeaderText("Nesprávná barva");
            wrongColor.setContentText("Barva nesmí být prázdná!");
            wrongColor.showAndWait();
            return false;
        }

        return true;
    }

    @FXML
    void cancel(ActionEvent event) {
        AddNewCountryWindow.getInstance().close();
    }

    @FXML
    void changeColor(ActionEvent event) {

    }

    @FXML
    void changeFlag(ActionEvent event) {
        System.out.println("here");
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("obrázky", "*.BMP", "*.JPEG", "*.PNG"));
        try {
            File imageFile = fileChooser.showOpenDialog(null);
            if (imageFile != null) {
                BufferedImage bfImage = ImageIO.read(imageFile);
                Image image = SwingFXUtils.toFXImage(bfImage, null);
                flagView.setImage(image);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void showOnlyExistingStates(ActionEvent event) {
        reloadStates(onlyExistingStates.isSelected());
    }

}
