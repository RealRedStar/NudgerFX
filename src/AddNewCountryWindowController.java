import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class AddNewCountryWindowController {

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
    private Button flag;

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

    public String getTagTXT() {
        return tagTXT.getText();
    }

    Country country;

    private GameDirectories directories;

    private ArrayList<State> ownedStates;

    private ArrayList<State> coreStates;

    public AddNewCountryWindowController() {
        directories = GameDirectories.getInstance();
        ownedStates = new ArrayList<>();
        coreStates = new ArrayList<>();
        country = new Country();
    }

    public void bindComponents() {
        tagTXT.textProperty().bindBidirectional(country.tagProperty());
        nameTXT.textProperty().bindBidirectional(country.nameProperty());
        colorNation.valueProperty().bindBidirectional(country.colorProperty());
    }

    public void addStateOwned(State state) {
        if (!ownedStates.contains(state)) {
            country.getOwnedStates().add(state);
        }
    }

    public void removeStateOwned(State state) {
        country.getOwnedStates().remove(state);
    }

    public void addStateCore(State state) {
        if (!coreStates.contains(state)) {
            country.getCoreStates().add(state);
        }
    }

    public void removeStateCore(State state) {
        country.getCoreStates().remove(state);
    }

//    public ArrayList<State> getOwnedStates() {
//        return ownedStates;
//    }
//
//    public ArrayList<State> getCoreStates() {
//        return coreStates;
//    }

    void initTable() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        stateColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        fileColumn.setCellValueFactory(new PropertyValueFactory<>("fileName"));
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

    void reloadStates(boolean showOnlyExisting) {
        ObservableList<State> states = FXCollections.observableArrayList();
        File[] files = new File(directories.getModDirPath() + "\\history\\states").listFiles();
        if (files != null && files.length > 0) {
            for (File file : files) {
                int stateId = getId(file);
                String stateName = getName(stateId, false);
                String owner = getOwner(file);
                ArrayList<String> cores = getCores(file);
                State state = new State(stateId, stateName, file, owner, cores);
                states.add(state);
            }
        }
        files = new File(directories.getWorkingDirPath() + "\\history\\states").listFiles();
        if (files != null && files.length > 0) {
            for (File file : files) {
                int stateId = getId(file);
                String stateName = getName(stateId, false);
                String owner = getOwner(file);
                ArrayList<String> cores = getCores(file);
                State state = new State(stateId, stateName, file, owner, cores);
                if (!states.contains(state))
                    states.add(state);
            }
        }
        if (!showOnlyExisting) {
            files = new File(directories.getGamePath() + "\\history\\states").listFiles();
            if (files != null && files.length > 0) {
                for (File file : files) {
                    int stateId = getId(file);
                    String stateName = getName(stateId, false);
                    String owner = getOwner(file);
                    ArrayList<String> cores = getCores(file);
                    State state = new State(stateId, stateName, file, owner, cores);
                    if (!states.contains(state))
                        states.add(state);
                }
            }
        }

        statesTableView.setItems(states);
        statesTableView.getSortOrder().add(idColumn);
        idColumn.setSortType(TableColumn.SortType.ASCENDING);
        statesTableView.sort();
    }

    private void saveStates() {
        try {
            String path = directories.getWorkingDirPath();
            if (!Files.exists(Path.of(path + "\\history"))) {
                Files.createDirectory(Path.of(path + "\\history"));
            }

            if (!Files.exists(Path.of(path + "\\history\\states"))) {
                Files.createDirectory(Path.of(path + "\\history\\states"));
            }

            path = directories.getWorkingDirPath() + "\\history\\states";

            for (State state : country.getOwnedStates()) {
                File newState = new File(path + "\\" + state.getFileName());
                BufferedWriter writer;
                List<String> lines;
                if (newState.exists()) {
                    lines = Files.readAllLines(newState.toPath());
                } else {
                    lines = Files.readAllLines(state.getFile().toPath());
                }

                writer = new BufferedWriter(new FileWriter(newState));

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
                            if (country.getCoreStates().contains(state)) {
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

    private ArrayList<String> getCores(File file) {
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

    private String getOwner(File file) {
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

    private String getName(int id, boolean fromWorkingDirectory) {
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
                bf.append("set_research_slots = 4");
            }
            bf.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean validateData() {
        /* Kontrola, zda Tag obsahuje přesně 3 znaky a zda není prázdný */
        if (tagTXT.getText().equals("") || tagTXT.getText().length() != 3)
            return false;

        /* Kontrola, zda název nového národa není prázdný */
        if (nameTXT.getText().equals(""))
            return false;

        /* Zkontroluje se, zda uživatel zadal ID státu, ze kterého bude potom vybráno hlavní město. Dále se provede kontrola, zda daný národ obsahuje takový stát */
        if (!capitalTXT.getText().equals("")) {
            /* Kontrola, zda je v TextFieldu pouze a jenom číslo (očekává se ID státu) */
            if (!capitalTXT.getText().matches("^[0-9]+$"))
                return false;

            /* Nyní se provede kontrola, zda nový národ vlastní stát s daným ID. */
            boolean found = false;
            for (State state : country.getOwnedStates()) {
                if (state.getId() == Integer.parseInt(capitalTXT.getText())) {
                    found = true;
                    break;
                }
            }

            if (!found)
                return false;
        }

        /* Kontrola, zda barva náhodou není null */
        if (colorNation.getValue() == null)
            return false;



        return true;
    }

    @FXML
    void cancel(ActionEvent event) {

    }

    @FXML
    void changeColor(ActionEvent event) {

    }

    @FXML
    void changeFlag(ActionEvent event) {

    }

    @FXML
    void showOnlyExistingStates(ActionEvent event) {
        reloadStates(onlyExistingStates.isSelected());
    }

}
