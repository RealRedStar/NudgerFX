package Controllers;

import CustomComponents.CoreTableCell;
import CustomComponents.OwnerTableCell;
import Models.*;
import OtherClasses.Countries;
import OtherClasses.GameDirectories;
import OtherClasses.States;
import OtherClasses.Translations;
import Windows.AddNewCountryWindow;
import Windows.ChangeIdeologiesWindow;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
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

    public Country country;

    private final GameDirectories directories;

    Translations translations = Translations.getInstance();


    public AddNewCountryWindowController() {
        directories = GameDirectories.getInstance();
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

        country = selectedCountry.createCopy();

        tagTXT.textProperty().bindBidirectional(country.tagProperty());
        nameTXT.textProperty().bindBidirectional(country.nameProperty());
        capitalTXT.textProperty().bindBidirectional(country.capitalIDProperty());
        colorNation.valueProperty().bindBidirectional(country.colorProperty());
        flagChooser.getDefaultFlagView().imageProperty().bindBidirectional(country.defaultFlagProperty());
        flagChooser.getCommunistFlagView().imageProperty().bindBidirectional(country.communistFlagProperty());
        flagChooser.getDemocraticFlagView().imageProperty().bindBidirectional(country.democraticFlagProperty());
        flagChooser.getFascistFlagView().imageProperty().bindBidirectional(country.fascistFlagProperty());
        flagChooser.getNeutralFlagView().imageProperty().bindBidirectional(country.neutralFlagProperty());

        flagChooser.defaultFlagPathProperty().bindBidirectional(country.defaultFlagPathProperty());
        flagChooser.democraticFlagPathProperty().bindBidirectional(country.democraticFlagPathProperty());
        flagChooser.communistFlagPathProperty().bindBidirectional(country.communistFlagPathProperty());
        flagChooser.fascistFlagPathProperty().bindBidirectional(country.fascistFlagPathProperty());
        flagChooser.neutralFlagPathProperty().bindBidirectional(country.neutralFlagPathProperty());

        if (colorNation.getValue() == null) {
            colorNation.valueProperty().setValue(Color.BLACK);
        }
//        for (int columnIndex = 0; columnIndex < flagChooser.getColumnCount(); columnIndex++) {
//            ColumnConstraints columnConstraints = new ColumnConstraints();
//            columnConstraints.setHgrow(Priority.NEVER); // Nastavení, aby se sloupec neroztahoval
//            flagChooser.getColumnConstraints().add(columnConstraints);
//        }
        statesTableView.refresh();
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


    public void initTable() {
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

    public void reloadStates(boolean showOnlyFromWorkDir) {
        ObservableList<State> states = FXCollections.observableArrayList();


        states.addAll(States.getWorkStates());


        if (!showOnlyFromWorkDir) {
            states.addAll(States.getGameStates());
        }

        statesTableView.setItems(states);
        statesTableView.getSortOrder().add(idColumn);
        idColumn.setSortType(TableColumn.SortType.ASCENDING);
        statesTableView.sort();
        statesTableView.refresh();
    }

    public void reloadCountries() {
        ObservableList<Country> countries = FXCollections.observableArrayList();
        countries.add(new Country());
        countries.addAll(Countries.getAllUniqueCountries());

        presetComboBox.setItems(countries);
        presetComboBox.getItems().sort(Comparator.naturalOrder());
    }

    private void saveStates() {
        try {
//            if (!Files.exists(Path.of(path + "\\history"))) {
//                Files.createDirectory(Path.of(path + "\\history"));
//            }
//
//            if (!Files.exists(Path.of(path + S"\\history\\states"))) {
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
                    lines = Files.readAllLines(Path.of(directories.getGamePath() + "\\history\\states\\" + state.getFile().getName()));
                }

                writer = new BufferedWriter(new FileWriter(newState));


                boolean alreadyCored = false;

                if (lines.contains("\t\tadd_core_of = " + tagTXT.getText())) {
                    alreadyCored = true;
                }

                if (!States.getWorkStates().contains(state)) {
                    State tmp = state.createCopy();
                    tmp.setFileDirectory(new File(directories.getWorkingDirPath()).getName());
                    States.getWorkStates().add(tmp);
                }

                if (!States.getCountriesOwnedStates().containsKey(country.getTag()))
                    States.getCountriesOwnedStates().put(country.getTag(), new ArrayList<>());

                if (!States.getCountriesOwnedStates().get(country.getTag()).contains(state))
                    States.getCountriesOwnedStates().get(country.getTag()).add(state);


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
                            writer.append("\t\towner = ").append(tagTXT.getText()).append("\n");
                            if (country.getCoreStates().contains(state) && !alreadyCored) {
                                writer.append("\t\tadd_core_of = ").append(tagTXT.getText()).append("\n");
                                if (!States.getWorkStates().contains(state))
                                    States.getWorkStates().add(state);

                                if (!States.getCountriesCoreStates().containsKey(country.getTag()))
                                    States.getCountriesCoreStates().put(country.getTag(), new ArrayList<>());

                                if (!States.getCountriesCoreStates().get(country.getTag()).contains(state))
                                    States.getCountriesCoreStates().get(country.getTag()).add(state);

                            }
                            insideHistoryGap = false;
                            foundHistoryTag = false;
                        }
                    }
                }
                writer.close();

            }

            reloadStates(onlyExistingStates.isSelected());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    void addNewCountry(ActionEvent event) {
        if (validateData()) {
            saveStates();
            createCountry();
            saveFlag();
        }
    }

    private void saveFlag() {

        try {
            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags"));
            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\medium"));
            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\small"));
            String flagsPath = directories.getWorkingDirPath() + "\\gfx\\flags";
            String command;
            Process process;

            if (country.getDefaultFlag() != null && !flagChooser.isDefaultEmpty()) {
//                BufferedImage flag = SwingFXUtils.fromFXImage(country.getDefaultFlag(), null);


                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 82x52! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getDefaultFlagPath(), flagsPath + "\\" + country.getTag() + ".tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();
                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 41x26! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getDefaultFlagPath(), flagsPath + "\\medium\\" + country.getTag() + ".tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();
                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 10x7! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getDefaultFlagPath(), flagsPath + "\\small\\" + country.getTag() + ".tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();
//
//
//                BufferedImage bigFlag = new BufferedImage(82, 52, BufferedImage.TYPE_INT_ARGB);
//                BufferedImage mediumFlag = new BufferedImage(41, 26, BufferedImage.TYPE_INT_ARGB);
//                BufferedImage smallFlag = new BufferedImage(10, 7, BufferedImage.TYPE_INT_ARGB);
//
//                Graphics2D g = bigFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 82, 52, null);
//                g.dispose();
//
//                g = mediumFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 41, 26, null);
//                g.dispose();
//
//                g = smallFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 10, 7, null);
//                g.dispose();
//
//                File bigFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\" + country.getTag() + ".tga");
//                File mediumFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\medium\\" + country.getTag() + ".tga");
//                File smallFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\small\\" + country.getTag() + ".tga");
//
//                ImageIO.write(bigFlag, "TGA", bigFlagFile);
//                ImageIO.write(mediumFlag, "TGA", mediumFlagFile);
//                ImageIO.write(smallFlag, "TGA", smallFlagFile);
            }

            if (country.getDemocraticFlag() != null && !flagChooser.isDemocraticEmpty()) {

                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 82x52! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getDemocraticFlagPath(), flagsPath + "\\" + country.getTag() + "_democratic.tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();
                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 41x26! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getDemocraticFlagPath(), flagsPath + "\\medium\\" + country.getTag() + "_democratic.tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();
                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 10x7! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getDemocraticFlagPath(), flagsPath + "\\small\\" + country.getTag() + "_democratic.tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();


//                BufferedImage flag = SwingFXUtils.fromFXImage(country.getDemocraticFlag(), null);
//                BufferedImage bigFlag = new BufferedImage(82, 52, BufferedImage.TYPE_INT_ARGB);
//                BufferedImage mediumFlag = new BufferedImage(41, 26, BufferedImage.TYPE_INT_ARGB);
//                BufferedImage smallFlag = new BufferedImage(10, 7, BufferedImage.TYPE_INT_ARGB);
//
//                Graphics2D g = bigFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 82, 52, null);
//                g.dispose();
//
//                g = mediumFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 41, 26, null);
//                g.dispose();
//
//                g = smallFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 10, 7, null);
//                g.dispose();
//
//                File bigFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\" + country.getTag() + "_democratic.tga");
//                File mediumFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\medium\\" + country.getTag() + "_democratic.tga");
//                File smallFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\small\\" + country.getTag() + "_democratic.tga");
//
//                ImageIO.write(bigFlag, "TGA", bigFlagFile);
//                ImageIO.write(mediumFlag, "TGA", mediumFlagFile);
//                ImageIO.write(smallFlag, "TGA", smallFlagFile);
            }

            if (country.getCommunistFlag() != null && !flagChooser.isCommunistEmpty()) {

                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 82x52! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getCommunistFlagPath(), flagsPath + "\\" + country.getTag() + "_communism.tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();
                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 41x26! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getCommunistFlagPath(), flagsPath + "\\medium\\" + country.getTag() + "_communism.tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();
                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 10x7! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getCommunistFlagPath(), flagsPath + "\\small\\" + country.getTag() + "_communism.tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();

//                BufferedImage flag = SwingFXUtils.fromFXImage(country.getCommunistFlag(), null);
//                BufferedImage bigFlag = new BufferedImage(82, 52, BufferedImage.TYPE_INT_ARGB);
//                BufferedImage mediumFlag = new BufferedImage(41, 26, BufferedImage.TYPE_INT_ARGB);
//                BufferedImage smallFlag = new BufferedImage(10, 7, BufferedImage.TYPE_INT_ARGB);
//
//                Graphics2D g = bigFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 82, 52, null);
//                g.dispose();
//
//                g = mediumFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 41, 26, null);
//                g.dispose();
//
//                g = smallFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 10, 7, null);
//                g.dispose();
//
//                File bigFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\" + country.getTag() + "_communism.tga");
//                File mediumFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\medium\\" + country.getTag() + "_communism.tga");
//                File smallFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\small\\" + country.getTag() + "_communism.tga");
//
//                ImageIO.write(bigFlag, "TGA", bigFlagFile);
//                ImageIO.write(mediumFlag, "TGA", mediumFlagFile);
//                ImageIO.write(smallFlag, "TGA", smallFlagFile);
            }

            if (country.getFascistFlag() != null && !flagChooser.isFascistEmpty()) {

                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 82x52! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getFascistFlagPath(), flagsPath + "\\" + country.getTag() + "_fascism.tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();
                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 41x26! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getFascistFlagPath(), flagsPath + "\\medium\\" + country.getTag() + "_fascism.tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();
                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 10x7! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getFascistFlagPath(), flagsPath + "\\small\\" + country.getTag() + "_fascism.tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();

//                BufferedImage flag = SwingFXUtils.fromFXImage(country.getFascistFlag(), null);
//                BufferedImage bigFlag = new BufferedImage(82, 52, BufferedImage.TYPE_INT_ARGB);
//                BufferedImage mediumFlag = new BufferedImage(41, 26, BufferedImage.TYPE_INT_ARGB);
//                BufferedImage smallFlag = new BufferedImage(10, 7, BufferedImage.TYPE_INT_ARGB);
//
//                Graphics2D g = bigFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 82, 52, null);
//                g.dispose();
//
//                g = mediumFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 41, 26, null);
//                g.dispose();
//
//                g = smallFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 10, 7, null);
//                g.dispose();
//
//                File bigFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\" + country.getTag() + "_fascism.tga");
//                File mediumFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\medium\\" + country.getTag() + "_fascism.tga");
//                File smallFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\small\\" + country.getTag() + "_fascism.tga");
//
//                ImageIO.write(bigFlag, "TGA", bigFlagFile);
//                ImageIO.write(mediumFlag, "TGA", mediumFlagFile);
//                ImageIO.write(smallFlag, "TGA", smallFlagFile);
            }

            if (country.getNeutralFlag() != null && !flagChooser.isNeutralEmpty()) {

                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 82x52! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getNeutralFlagPath(), flagsPath + "\\" + country.getTag() + "_neutrality.tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();
                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 41x26! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getNeutralFlagPath(), flagsPath + "\\medium\\" + country.getTag() + "_neutrality.tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();
                command = String.format("GraphicsMagick\\gm.exe convert \"%s\" -resize 10x7! -depth 8 -type TrueColorMatte -compress None \"%s\"", flagChooser.getNeutralFlagPath(), flagsPath + "\\small\\" + country.getTag() + "_neutrality.tga");
                process = Runtime.getRuntime().exec(command);
                process.waitFor();

//                BufferedImage flag = SwingFXUtils.fromFXImage(country.getNeutralFlag(), null);
//                BufferedImage bigFlag = new BufferedImage(82, 52, BufferedImage.TYPE_INT_ARGB);
//                BufferedImage mediumFlag = new BufferedImage(41, 26, BufferedImage.TYPE_INT_ARGB);
//                BufferedImage smallFlag = new BufferedImage(10, 7, BufferedImage.TYPE_INT_ARGB);
//
//                Graphics2D g = bigFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 82, 52, null);
//                g.dispose();
//
//                g = mediumFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 41, 26, null);
//                g.dispose();
//
//                g = smallFlag.createGraphics();
//                g.drawImage(flag, 0, 0, 10, 7, null);
//                g.dispose();
//
//                File bigFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\" + country.getTag() + "_neutrality.tga");
//                File mediumFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\medium\\" + country.getTag() + "_neutrality.tga");
//                File smallFlagFile = new File(directories.getWorkingDirPath() + "\\gfx\\flags\\small\\" + country.getTag() + "_neutrality.tga");
//
//                ImageIO.write(bigFlag, "TGA", bigFlagFile);
//                ImageIO.write(mediumFlag, "TGA", mediumFlagFile);
//                ImageIO.write(smallFlag, "TGA", smallFlagFile);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createCountry() {
        try {
            /* Zahrnutí tagu nového národa do souboru 00_countries.txt */
            List<String> tagFile = new ArrayList<>();
            if (Files.exists(Path.of(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt")))
                tagFile = Files.readAllLines(Path.of(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt"));
            else if (Files.exists(Path.of(directories.getGamePath() + "\\common\\country_tags\\00_countries.txt")))
                tagFile = Files.readAllLines(Path.of(directories.getGamePath() + "\\common\\country_tags\\00_countries.txt"));

            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt").getParent());

            BufferedWriter bf = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt", false));

            if (!Countries.getTags().contains(country.getTag())) {
                bf.append(country.getTag()).append(" = \"countries/").append(country.getName()).append(".txt\"").append("\n");
            }

            for (String line : tagFile) {
                bf.append(line).append("\n");
            }

            bf.close();

            /* Uložení barvy národa ve složce countries */
            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\common\\countries\\" + nameTXT.getText() + ".txt").getParent());
            bf = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\common\\countries\\" + nameTXT.getText() + ".txt", false));

            bf.append("graphical_culture = eastern_european_gfx\n");
            bf.append("graphical_culture_2d = eastern_european_2d\n\n");
            bf.append(String.format("color = { %d  %d  %d }", (int) (colorNation.getValue().getRed() * 255), (int) (colorNation.getValue().getGreen() * 255), (int) (colorNation.getValue().getBlue() * 255)));
            bf.close();

            /* Uložení barvy národa do souboru colors.txt */
            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\common\\countries\\colors.txt").getParent());

            List<String> colorFile = new ArrayList<>();

            if (Files.exists(Path.of(directories.getWorkingDirPath() + "\\common\\countries\\colors.txt"))) {
                colorFile = Files.readAllLines(Path.of(directories.getWorkingDirPath() + "\\common\\countries\\colors.txt"));
            } else if (Files.exists(Path.of(directories.getGamePath() + "\\common\\countries\\colors.txt"))) {
                colorFile = Files.readAllLines(Path.of(directories.getGamePath() + "\\common\\countries\\colors.txt"));
            }

            bf = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\common\\countries\\colors.txt", false));

            if (colorFile.get(0).contains("#reload countrycolors")) {
                bf.append(colorFile.get(0)).append("\n");
            }
            int red = (int) (country.getColor().getRed() * 255);
            int green = (int) (country.getColor().getGreen() * 255);
            int blue = (int) (country.getColor().getBlue() * 255);
            bf.append(String.format("""
                    %s = {
                    \tcolor = rgb { %d %d %d }
                    \tcolor_ui = rgb { %d %d %d }
                    }
                    """, country.getTag(), red, green, blue, red, green, blue));


            for (int i = 0; i < colorFile.size(); i++) {
                if (colorFile.get(i).contains(country.getTag())) {
                    i = i + 4;
                }
                if (colorFile.get(i).contains("#reload countrycolors")) {
                    i++;
                }
                bf.append(colorFile.get(i)).append("\n");
            }
            bf.close();

            /* Tvorba TAG - název.txt souboru v history/countries */
            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\history\\countries\\" + tagTXT.getText() + " - " + nameTXT.getText() + ".txt").getParent());

            List<String> lines = new ArrayList<>();
            if (Files.exists(Path.of(directories.getWorkingDirPath() + "\\history\\countries\\" + country.getTag() + " - " + country.getName() + ".txt"))) {
                lines = Files.readAllLines(Path.of(directories.getWorkingDirPath() + "\\history\\countries\\" + country.getTag() + " - " + country.getName() + ".txt"));
            } else if (Files.exists(Path.of(directories.getGamePath() + "\\history\\countries\\" + country.getTag() + " - " + country.getName() + ".txt"))) {
                lines = Files.readAllLines(Path.of(directories.getGamePath() + "\\history\\countries\\" + country.getTag() + " - " + country.getName() + ".txt"));
            }

            bf = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\history\\countries\\" + country.getTag() + " - " + country.getName() + ".txt", false));

            boolean containsCapital = false;
            if (!country.getCapitalID().equals("")) {
                bf.append("capital = ").append(country.getCapitalID()).append("\n");
                containsCapital = true;
            }

            for (String line : lines) {
                if ((line.contains("capital =") || line.contains("capital=")) && containsCapital)
                    continue;

                bf.append(line).append("\n");
            }

            bf.close();

            /* Přidání ideologií do souboru TAG - název.txt */
            List<String> countryFile = Files.readAllLines(Path.of(directories.getWorkingDirPath() + "\\history\\countries\\" + country.getTag() + " - " + country.getName() + ".txt"));

            bf = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\history\\countries\\" + country.getTag() + " - " + country.getName() + ".txt", false));


            boolean containsPopularities = false;
            for (String line : countryFile) {
                if (line.contains("set_popularities")) {
                    containsPopularities = true;
                    break;
                }
            }

            if (containsPopularities) {
                boolean insidePopularities = false;
                boolean done = false;
                for (String line : countryFile) {
                    if (line.contains("set_popularities") && !done) {
                        insidePopularities = true;
                    }

                    if (insidePopularities) {
                        if (!done) {
                            bf.append("set_popularities = {\n");
                            bf.append("\tdemocratic = " + country.getDemocraticSupport() + "\n");
                            bf.append("\tneutrality = " + country.getNeutralitySupport() + "\n");
                            bf.append("\tfascism = " + country.getFascismSupport() + "\n");
                            bf.append("\tcommunism = " + country.getCommunismSupport() + "\n");
                            bf.append("}\n\n");
                            done = true;
                        }
                    } else {
                        bf.append(line + "\n");
                    }

                    if (insidePopularities && line.contains("}")) {
                        insidePopularities = false;
                    }
                }
                bf.close();
            } else {
                bf.append("set_popularities = {\n");
                bf.append("\tdemocratic = " + country.getDemocraticSupport() + "\n");
                bf.append("\tneutrality = " + country.getNeutralitySupport() + "\n");
                bf.append("\tfascism = " + country.getFascismSupport() + "\n");
                bf.append("\tcommunism = " + country.getCommunismSupport() + "\n");
                bf.append("}\n\n");

                for (String line : countryFile) {
                    bf.append(line + "\n");
                }
                bf.close();
            }

            countryFile = Files.readAllLines(Path.of(directories.getWorkingDirPath() + "\\history\\countries\\" + country.getTag() + " - " + country.getName() + ".txt"));

            bf = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\history\\countries\\" + country.getTag() + " - " + country.getName() + ".txt", false));

            String rulingParty = "democratic";
            String electionsAllowed = "yes";

            int max = country.getDemocraticSupport();

            if (max < country.getCommunismSupport()) {
                max = country.getCommunismSupport();
                rulingParty = "communism";
                electionsAllowed = "no";
            }
            if (max < country.getFascismSupport()) {
                max = country.getFascismSupport();
                rulingParty = "fascism";
                electionsAllowed = "no";
            }
            if (max < country.getNeutralitySupport()) {
                max = country.getNeutralitySupport();
                rulingParty = "neutrality";
                electionsAllowed = "no";
            }


            boolean containsPolitics = false;
            for (String line : countryFile) {
                if (line.contains("set_politics")) {
                    containsPolitics = true;
                    break;
                }
            }

            if (containsPolitics) {
                boolean insidePolitics = false;
                boolean done = false;
                for (String line : countryFile) {
                    if (line.contains("set_politics") && !done) {
                        insidePolitics = true;
                    }

                    if (insidePolitics) {
                        if (!done) {
                            bf.append("set_politics = {\n");
                            bf.append("\truling_party = " + rulingParty + "\n");
                            bf.append("\tlast_election = \"1935.5.19\"\n");
                            bf.append("\telection_frequency = 60\n");
                            bf.append("\telections_allowed = " + electionsAllowed + "\n");
                            bf.append("}\n\n");
                            done = true;
                        }
                    } else {
                        bf.append(line + "\n");
                    }

                    if (insidePolitics && line.contains("}")) {
                        insidePolitics = false;
                    }
                }
                bf.close();
            } else {
                bf.append("set_politics = {\n");
                bf.append("\truling_party = " + rulingParty + "\n");
                bf.append("\tlast_election = \"1935.5.19\"\n");
                bf.append("\telection_frequency = 60\n");
                bf.append("\telections_allowed = " + electionsAllowed + "\n");
                bf.append("}\n\n");

                for (String line : countryFile) {
                    bf.append(line + "\n");
                }
                bf.close();
            }

            /* Uložení obecné lokalizace */
            Files.createDirectories(Path.of(directories.getWorkingDirPath() + "\\localisation\\english\\countries_l_english.yml").getParent());

            List<String> localFile = new ArrayList<>();
            if (Files.exists(Path.of(directories.getWorkingDirPath() + "\\localisation\\english\\countries_l_english.yml"))) {
                localFile = Files.readAllLines(Path.of(directories.getWorkingDirPath() + "\\localisation\\english\\countries_l_english.yml"));
            } else if (Files.exists(Path.of(directories.getGamePath() + "\\localisation\\english\\countries_l_english.yml"))) {
                localFile = Files.readAllLines(Path.of(directories.getGamePath() + "\\localisation\\english\\countries_l_english.yml"));
            }

            bf = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\localisation\\english\\countries_l_english.yml"));

            bf.append(localFile.get(0)).append("\n");

            if (!Countries.getTags().contains(country.getTag())) {
                bf.append(String.format(" %s_fascism:0 \"%s Reich\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s_fascism_DEF:0 \"the %s Reich\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s_democratic:0 \"%s Republic\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s_democratic_DEF:0 \"the %s Republic\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s_neutrality:0 \"%s Empire\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s_neutrality:0 \"the %s Empire\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s_communism:0 \"Communist Models.State of %s\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s_communism_DEF:0 \"the Communist Models.State of %s\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s_fascism_ADJ:0 \"%s\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s_democratic_ADJ:0 \"%s\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s_neutrality_ADJ:0 \"%s\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s_communism_ADJ:0 \"%s\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s:0 \"%s\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s_DEF:0 \"%s\"\n", country.getTag(), country.getName()));
                bf.append(String.format(" %s_ADJ:0 \"%s\"\n", country.getTag(), country.getName()));
            }

            for (String line : localFile) {
                if (!line.contains("l_english:")) {
                    bf.append(line).append("\n");
                }
            }

            bf.close();


            Countries.getWorkCountries().remove(country);
            Countries.getWorkCountries().add(country.createCopy());
            if (!Countries.getTags().contains(country.getTag()))
                Countries.getTags().add(country.getTag());

            reloadCountries();

            Alert allDone = new Alert(Alert.AlertType.INFORMATION);
            allDone.setTitle(translations.getText("allDoneCountryTitle"));
            allDone.setHeaderText(translations.getText("allDoneCountryHeader"));
            allDone.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean validateData() {
        /* Kontrola, zda Tag obsahuje přesně 3 znaky a zda není prázdný */
        if (!tagTXT.getText().matches("^[a-zA-Z]{3}$")) {
            Alert wrongTag = new Alert(Alert.AlertType.WARNING);
            wrongTag.setTitle(translations.getText("wrongTagTitle"));
            wrongTag.setHeaderText(translations.getText("wrongTagHeader"));
            wrongTag.setContentText(translations.getText("wrongTagText"));
            wrongTag.showAndWait();
            return false;
        }

        /* Kontrola, zda daná země s tímto tagem neexistuje, pokud ano, je o tom uživatel obeznámen */
        for (Country country : Countries.getAllCountries()) {
            if (Objects.equals(country.getTag(), tagTXT.getText())) {
                Alert similarTag = new Alert(Alert.AlertType.CONFIRMATION);
                similarTag.setTitle(translations.getText("similarTagTitle"));
                similarTag.setHeaderText(translations.getText("similarTagHeader"));
                similarTag.setContentText(translations.getText("similarTagText"));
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
            wrongName.setTitle(translations.getText("wrongNameTitle"));
            wrongName.setHeaderText(translations.getText("wrongNameHeader"));
            wrongName.setContentText(translations.getText("wrongNameText"));
            wrongName.showAndWait();
            return false;
        }

        /* Zkontroluje se, zda uživatel zadal ID státu, ze kterého bude potom vybráno hlavní město. Dále se provede kontrola, zda daný národ obsahuje takový stát */
        if (!capitalTXT.getText().equals("")) {
            /* Kontrola, zda je v TextFieldu pouze a jenom číslo (očekává se ID státu) */
            if (!capitalTXT.getText().matches("^[0-9]+$")) {
                Alert wrongCapital = new Alert(Alert.AlertType.WARNING);
                wrongCapital.setTitle(translations.getText("wrongCapitalTitle"));
                wrongCapital.setHeaderText(translations.getText("wrongCapitalHeader"));
                wrongCapital.setContentText(translations.getText("wrongCapitalText"));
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
            for (State state : country.getCoreStates()) {
                if (found)
                    break;
                if (state.getId() == Integer.parseInt(capitalTXT.getText())) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                Alert capitalNotFound = new Alert(Alert.AlertType.WARNING);
                capitalNotFound.setTitle(translations.getText("capitalNotFoundTitle"));
                capitalNotFound.setHeaderText(translations.getText("capitalNotFoundHeader"));
                capitalNotFound.setContentText(translations.getText("capitalNotFoundText"));
                capitalNotFound.showAndWait();
                return false;
            }
        }

        /* Kontrola, zda barva náhodou není null */
        if (colorNation.getValue() == null) {
            Alert wrongColor = new Alert(Alert.AlertType.WARNING);
            wrongColor.setTitle(translations.getText("wrongColorTitle"));
            wrongColor.setHeaderText(translations.getText("wrongColorHeader"));
            wrongColor.setContentText(translations.getText("wrongColorText"));
            wrongColor.showAndWait();
            return false;
        }

        return true;
    }

    @FXML
    void cancel(ActionEvent event) {
        if (ChangeIdeologiesWindow.getInstance() != null) {
            ChangeIdeologiesWindow.getController().cancel();
        }
        AddNewCountryWindow.getInstance().close();
    }

    @FXML
    void showOnlyExistingStates(ActionEvent event) {
        reloadStates(onlyExistingStates.isSelected());
    }

    @FXML
    public void changeIdeologies(ActionEvent event) {
        if (ChangeIdeologiesWindow.getInstance() == null) {
            try {
                ChangeIdeologiesWindow window = new ChangeIdeologiesWindow(country);
                window.showAndWait();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
