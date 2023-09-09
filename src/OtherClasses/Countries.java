package OtherClasses;

import Models.Country;
import Models.State;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

import javax.imageio.ImageIO;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Class OtherClasses.Countries represents static methods for working with countries. It also contains lists of loaded game countries and countries from working directory.
 * @author RedStar
 */
public class Countries {
    /** list of game countries */
    private static ObservableList<Country> gameCountries;
    /** list of countries loaded from working directory */
    private static ObservableList<Country> workCountries;
    /** List of all tags from both directories */
    private static ObservableList<String> tags;
    /** List of tags loaded from only game directory */
    private static ArrayList<String> gameTags;
    /** Instance of OtherClasses.GameDirectories */
    private static final GameDirectories directories = GameDirectories.getInstance();

    public static void reloadGameCountries() {
        reloadTags();
        File[] files = new File(directories.getGamePath() + "\\history\\countries").listFiles();
        if (gameCountries != null && files != null && files.length == gameCountries.size()) {
            return;
        }

        gameCountries = FXCollections.observableArrayList();

        if (files != null && files.length > 0) {
            for (File file : files) {
                String tag = file.getName().split(" - ")[0];
                String name = file.getName().split(" - ")[1].split("\\.")[0];
                String capital = getCountryCapital(file);
                String path = getCountryPath(tag);
                Color color = getCountryColor(path);
                ArrayList<State> ownedStates = States.getCountriesOwnedStates().get(tag);
                ArrayList<State> coreStates = States.getCountriesCoreStates().get(tag);
                File defaultFlagFile = getCountryFlagAsFile(tag, Country.FlagTypes.DEFAULT);
                File democraticFlagFile = getCountryFlagAsFile(tag, Country.FlagTypes.DEMOCRATIC);
                File communistFlagFile = getCountryFlagAsFile(tag, Country.FlagTypes.COMMUNIST);
                File fascistFlagFile = getCountryFlagAsFile(tag, Country.FlagTypes.FASCIST);
                File neutralFlagFile = getCountryFlagAsFile(tag, Country.FlagTypes.NEUTRAL);
                Image defaultFlag = getCountryFlag(defaultFlagFile);
                Image democraticFlag = getCountryFlag(democraticFlagFile);
                Image communistFlag = getCountryFlag(communistFlagFile);
                Image fascistFlag = getCountryFlag(fascistFlagFile);
                Image neutralFlag = getCountryFlag(neutralFlagFile);
                String defaultFlagPath = "";
                String democraticFlagPath = "";
                String communistFlagPath = "";
                String fascistFlagPath = "";
                String neutralFlagPath = "";
                if (defaultFlagFile != null)
                    defaultFlagPath = defaultFlagFile.getPath();
                if (democraticFlagFile != null)
                    democraticFlagPath = democraticFlagFile.getPath();
                if (communistFlagFile != null)
                    communistFlagPath = communistFlagFile.getPath();
                if (fascistFlagFile != null)
                    fascistFlagPath = fascistFlagFile.getPath();
                if (neutralFlagFile != null)
                    neutralFlagPath = neutralFlagFile.getPath();

                int[] ideologies = getCountryIdeologies(file.getPath());
                Country country = new Country(tag, name, capital, color, defaultFlag, democraticFlag, communistFlag, fascistFlag, neutralFlag, defaultFlagPath, democraticFlagPath, communistFlagPath, fascistFlagPath, neutralFlagPath,  ideologies[0], ideologies[1], ideologies[2], ideologies[3], ownedStates, coreStates);
                gameCountries.add(country);
            }
        }
    }

    private static int[] getCountryIdeologies(String path) {
        try {
            List<String> lines = Files.readAllLines(Path.of(path));
            int[] ideologies = new int[4];
            boolean insidePopularities = false;
            for (String line : lines) {
                if (line.contains("set_popularities"))
                    insidePopularities = true;

                if (insidePopularities) {
                    if (line.contains("democratic")) {
                        ideologies[0] = Integer.parseInt(line.trim().split(" = ")[1]);
                    }
                    if (line.contains("communism")) {
                        ideologies[1] = Integer.parseInt(line.trim().split(" = ")[1]);
                    }
                    if (line.contains("fascism")) {
                        ideologies[2] = Integer.parseInt(line.trim().split(" = ")[1]);
                    }
                    if (line.contains("neutrality")) {
                        ideologies[3] = Integer.parseInt(line.trim().split(" = ")[1]);
                    }
                    if (line.contains("}")) {
                        break;
                    }
                }
            }
            if (ideologies[0] == 0 && ideologies[1] == 0 && ideologies[2] == 0 && ideologies[3] == 0) {
                return new int[]{25, 25, 25, 25};
            } else {
                return ideologies;
            }
        } catch (Exception e) {
            System.out.println("Chyba: " + path);
        }

        return new int[]{25, 25, 25, 25};
    }

    public static void reloadTags() {
        tags = FXCollections.observableArrayList();
        gameTags = new ArrayList<>();
        try {

            BufferedReader reader;
            if (Files.exists(Path.of(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt"))) {
                reader = new BufferedReader(new FileReader(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt"));
                String line = reader.readLine();
                while (line != null) {
                    if (!line.contains("#NOTE")) {
                        if (line.contains("\t="))
                            tags.add(line.split("\t=")[0]);
                        else if (line.contains(" ="))
                            tags.add(line.split(" =")[0]);
                    }
                    line = reader.readLine();
                }
                reader.close();

            }


            reader = new BufferedReader(new FileReader(directories.getGamePath() + "\\common\\country_tags\\00_countries.txt"));

            String line = reader.readLine();
            while (line != null) {
                if (!line.contains("#NOTE")) {
                    if (line.contains("\t=")) {
                        tags.add(line.split("\t=")[0]);
                        gameTags.add(line.split("\t=")[0]);
                    } else if (line.contains(" =")) {
                        tags.add(line.split(" =")[0]);
                        gameTags.add(line.split(" =")[0]);
                    }
                }
                line = reader.readLine();
            }
            reader.close();

            reader = new BufferedReader(new FileReader(directories.getGamePath() + "\\common\\country_tags\\01_countries.txt"));

            line = reader.readLine();
            while (line != null) {
                if (!line.contains("#NOTE")) {
                    if (line.contains("\t=")) {
                        tags.add(line.split("\t=")[0]);
                        gameTags.add(line.split("\t=")[0]);
                    } else if (line.contains(" =")) {
                        tags.add(line.split(" =")[0]);
                        gameTags.add(line.split(" =")[0]);
                    }
                }
                line = reader.readLine();
            }
            reader.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static ObservableList<String> getTags() {
        return tags;
    }

    public static void reloadWorkCountries() {
        File[] files = new File(directories.getWorkingDirPath() + "\\history\\countries").listFiles();
        if (workCountries != null && files != null && files.length == workCountries.size()) {
            return;
        }

        workCountries = FXCollections.observableArrayList();

        if (files != null && files.length > 0) {
            for (File file : files) {
                String tag = file.getName().split(" - ")[0];
                String name = file.getName().split(" - ")[1].split("\\.")[0];
                String capital = getCountryCapital(file);
                String path = getCountryPath(tag);
                Color color = getCountryColor(path);
                ArrayList<State> ownedStates = States.getCountriesOwnedStates().get(tag);
                ArrayList<State> coreStates = States.getCountriesCoreStates().get(tag);
                File defaultFlagFile = getCountryFlagAsFile(tag, Country.FlagTypes.DEFAULT);
                File democraticFlagFile = getCountryFlagAsFile(tag, Country.FlagTypes.DEMOCRATIC);
                File communistFlagFile = getCountryFlagAsFile(tag, Country.FlagTypes.COMMUNIST);
                File fascistFlagFile = getCountryFlagAsFile(tag, Country.FlagTypes.FASCIST);
                File neutralFlagFile = getCountryFlagAsFile(tag, Country.FlagTypes.NEUTRAL);
                Image defaultFlag = getCountryFlag(defaultFlagFile);
                Image democraticFlag = getCountryFlag(democraticFlagFile);
                Image communistFlag = getCountryFlag(communistFlagFile);
                Image fascistFlag = getCountryFlag(fascistFlagFile);
                Image neutralFlag = getCountryFlag(neutralFlagFile);
                String defaultFlagPath = "";
                String democraticFlagPath = "";
                String communistFlagPath = "";
                String fascistFlagPath = "";
                String neutralFlagPath = "";
                if (defaultFlagFile != null)
                    defaultFlagPath = defaultFlagFile.getPath();
                if (democraticFlagFile != null)
                    democraticFlagPath = democraticFlagFile.getPath();
                if (communistFlagFile != null)
                    communistFlagPath = communistFlagFile.getPath();
                if (fascistFlagFile != null)
                    fascistFlagPath = fascistFlagFile.getPath();
                if (neutralFlagFile != null)
                    neutralFlagPath = neutralFlagFile.getPath();

                int[] ideologies = getCountryIdeologies(file.getPath());
                Country country = new Country(tag, name, capital, color, defaultFlag, democraticFlag, communistFlag, fascistFlag, neutralFlag, defaultFlagPath, democraticFlagPath, communistFlagPath, fascistFlagPath, neutralFlagPath,  ideologies[0], ideologies[1], ideologies[2], ideologies[3], ownedStates, coreStates);
                workCountries.add(country);
            }
        }
    }

    public static Image getCountryFlag(File file) {
        if (file == null)
            return null;
        try {
            return SwingFXUtils.toFXImage(ImageIO.read(file), null);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static File getCountryFlagAsFile(String tag, Country.FlagTypes flagType) {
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
                return fileFromWorkDir;
            }

            if (fileFromGameDir.exists()) {
                return fileFromGameDir;
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }



    public static String getCountryCapital(File file) {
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
            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "";
    }

    public static Color getCountryColor(String path) {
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
            reader.close();
        } catch (IOException e) {
            System.out.println("chyba: " + path);
//            e.printStackTrace();
        }

        return null;
    }

    public static String getCountryPath(String tag) {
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

    public static ObservableList<Country> getAllCountries() {
        ObservableList<Country> allCountries = FXCollections.observableArrayList();
        allCountries.addAll(workCountries);
        allCountries.addAll(gameCountries);
        return allCountries;
    }

    public static ObservableList<Country> getAllUniqueCountries() {
        ObservableList<Country> allCountries = FXCollections.observableArrayList();
        allCountries.addAll(workCountries);
        for (Country country : gameCountries) {
            if (!allCountries.contains(country)) {
                allCountries.add(country);
            }
        }
        return allCountries;
    }

    public static ObservableList<Country> getGameCountries() {
        return gameCountries;
    }

    public static ObservableList<Country> getWorkCountries() {
        return workCountries;
    }

    public static void remove(Country toBeRemoved) {
        try {
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\common\\countries\\" + toBeRemoved.getName() + ".txt"));

            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\history\\countries\\" + toBeRemoved.getTag() + " - " + toBeRemoved.getName() + ".txt"));

            removeTagFromColors(toBeRemoved.getTag());
            removeFromTagFile(toBeRemoved.getTag());

            for (State state : toBeRemoved.getOwnedStates()) {
                String name = state.getFile().getName();
                Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\history\\states\\" + name));
            }

            for (State state : toBeRemoved.getCoreStates()) {
                String name = state.getFile().getName();
                Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\history\\states" + name));
            }

            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\" + toBeRemoved.getTag() + ".tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\" + toBeRemoved.getTag() + "_democratic.tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\" + toBeRemoved.getTag() + "_communism.tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\" + toBeRemoved.getTag() + "_fascism.tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\" + toBeRemoved.getTag() + "_neutrality.tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\medium\\" + toBeRemoved.getTag() + ".tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\medium\\" + toBeRemoved.getTag() + "_democratic.tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\medium\\" + toBeRemoved.getTag() + "_communism.tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\medium\\" + toBeRemoved.getTag() + "_fascism.tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\medium\\" + toBeRemoved.getTag() + "_neutrality.tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\small\\" + toBeRemoved.getTag() + ".tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\small\\" + toBeRemoved.getTag() + "_democratic.tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\small\\" + toBeRemoved.getTag() + "_communism.tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\small\\" + toBeRemoved.getTag() + "_fascism.tga"));
            Files.deleteIfExists(Path.of(directories.getWorkingDirPath() + "\\gfx\\flags\\small\\" + toBeRemoved.getTag() + "_neutrality.tga"));

            if (Files.exists(Path.of(directories.getWorkingDirPath() + "\\localisation\\english\\countries_l_english.yml")))
                removeTagFromLocalisation(toBeRemoved.getTag());

            getWorkCountries().remove(toBeRemoved);
            getTags().remove(toBeRemoved.getTag());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void removeTagFromLocalisation(String tag) {
        List<String> lines = new ArrayList<>();
        try {
            if (Files.exists(Path.of(directories.getWorkingDirPath() + "\\localisation\\english\\countries_l_english.yml"))) {
                lines = Files.readAllLines(Path.of(directories.getWorkingDirPath() + "\\localisation\\english\\countries_l_english.yml"));
            } else {
                return;
            }

            BufferedWriter bf = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\localisation\\english\\countries_l_english.yml", false));

            for (String line : lines) {
                if (!line.contains(tag)) {
                    bf.append(line + "\n");
                }
            }

            bf.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void removeFromTagFile(String tag) {
        if (Files.exists(Path.of(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt")))
            return;

        if (gameTags.contains(tag))
            return;

        try {
            List<String> lines = Files.readAllLines(Path.of(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt"));
            BufferedWriter writer = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\common\\country_tags\\00_countries.txt", false));
            for (int i = 0; i < lines.size(); i++) {
                if (lines.get(i).contains(tag))
                    i++;

                writer.append(lines.get(i));
            }
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void removeTagFromColors(String tag) {
        if (!Files.exists(Path.of(directories.getWorkingDirPath() + "\\common\\countries\\colors.txt")))
            return;
        try {
            List<String> lines = Files.readAllLines(Path.of(directories.getWorkingDirPath() + "\\common\\countries\\colors.txt"));
            BufferedWriter writer = new BufferedWriter(new FileWriter(directories.getWorkingDirPath() + "\\common\\countries\\colors.txt", false));

            if (lines.get(0).contains("#reload countrycolors")) {
                writer.append(lines.get(0)).append("\n");
            }

            if (gameTags.contains(tag)) {
                String color = obtainOriginalColor(tag);
                writer.append(color);
            }

            for (int i = 0; i < lines.size(); i++) {
                if (lines.get(i).contains(tag))
                    i = i + 4;

                if (lines.get(i).contains("#reload countrycolors"))
                    i++;

                writer.append(lines.get(i)).append("\n");
            }

            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String obtainOriginalColor(String tag) {
        String color = "";
        try {
            List<String> lines = Files.readAllLines(Path.of(directories.getGamePath() + "\\common\\countries\\colors.txt"));

            for (int i = 0; i < lines.size(); i++) {
                if (lines.get(i).contains(tag)) {
                    color += lines.get(i) + "\n" + lines.get(i + 1) + "\n" + lines.get(i + 2) + "\n" + lines.get(i + 3) + "\n";
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return color;
    }
}
