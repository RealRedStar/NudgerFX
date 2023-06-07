import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

import javax.swing.filechooser.FileSystemView;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;


public class GameDirectories {
    private String gamePath;
    private String workingDirPath;
    private String modDirPath;
    private Languages language;

    private static GameDirectories INSTANCE;
    private static final Translations translations = Translations.getInstance();

    private GameDirectories(String gamePath, String workingDirPath, String modDirPath) {
        this.gamePath = gamePath;
        this.workingDirPath = workingDirPath;
        this.modDirPath = modDirPath;
    }

    private void setGamePath(String gamePath) {
        INSTANCE.gamePath = gamePath;
    }

    private void setWorkingDirPath(String workingDirPath) {
        INSTANCE.workingDirPath = workingDirPath;
    }

    private void setModDirPath(String modDirPath) {
        INSTANCE.modDirPath = modDirPath;
    }

    public void setLanguage(Languages language) {
        INSTANCE.language = language;
    }

    public static void setDirectories(String gamePath, String workingDirPath, String modDirPath) {
        if (INSTANCE == null) {
            INSTANCE = new GameDirectories(gamePath, workingDirPath, modDirPath);
        } else {
            INSTANCE.setGamePath(gamePath);
            INSTANCE.setWorkingDirPath(workingDirPath);
            INSTANCE.setModDirPath(modDirPath);
        }
    }

    public static GameDirectories getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new GameDirectories("", "", "");
            INSTANCE.setLanguage(Languages.ENGLISH);
        }
        return INSTANCE;
    }

    public String getGamePath() {
        return gamePath;
    }

    public String getWorkingDirPath() {
        return workingDirPath;
    }

    public String getModDirPath() {
        return modDirPath;
    }

    public Languages getLanguage() {
        return language;
    }

    public static boolean initDirectories() throws IOException {
        try {
            List<String> settingsLines = Files.readAllLines(Path.of(System.getenv("APPDATA") + "\\NudgerFX\\Settings.txt"));
            String[] directories = new String[3];
            directories[0] = settingsLines.get(0);
            directories[1] = settingsLines.get(1);
            directories[2] = settingsLines.get(2);

            if (settingsLines.size() < 4)
                throw new Exception();

            if (directories[0] == null || directories[1] == null)
                throw new Exception();

            if (!checkValidity(directories[0]))
                throw new Exception();

            Languages language = Languages.valueOf(settingsLines.get(3));

            INSTANCE = new GameDirectories(directories[0], directories[1], directories[2]);
            INSTANCE.language = language;

            switch (language) {
                case ENGLISH -> translations.setLocale(new Locale("en", "UK"));
                case CZECH -> translations.setLocale(new Locale("cs", "CZ"));
            }

            return true;
        } catch (Exception e) {
            Alert settingsError = new Alert(Alert.AlertType.ERROR);
            settingsError.setTitle(translations.getText("settingsErrorTitle"));
            settingsError.setHeaderText(translations.getText("settingsErrorHeader"));
            settingsError.setContentText(translations.getText("settingsErrorText"));
            settingsError.showAndWait();
            return false;
        }
    }

    public static void recreateAppDirectory() {
        try {
            if (!Files.exists(Path.of(System.getenv("APPDATA") + "\\NudgerFX"))) {
                Files.createDirectory(Path.of(System.getenv("APPDATA") + "\\NudgerFX"));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveDirectories() {
        try {
            recreateAppDirectory();
            BufferedWriter bf = new BufferedWriter(new FileWriter(System.getenv("APPDATA") + "\\NudgerFX\\Settings.txt", false));
            bf.write(INSTANCE.getGamePath() + "\n");
            bf.write(INSTANCE.getWorkingDirPath() + "\n");
            bf.write(INSTANCE.getModDirPath() + "\n");
            bf.write(INSTANCE.getLanguage().getName() + "\n");
            bf.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String tryToGetDefaultGameDir() {
        if (Files.exists(Path.of("C:\\Program Files\\Steam\\steamapps\\common\\Hearts of Iron IV"))) {
            String path = "C:\\Program Files\\Steam\\steamapps\\common\\Hearts of Iron IV";
            if (checkValidity(path)) {
                return path;
            }
        }

        if (Files.exists(Path.of("D:\\Program Files\\Steam\\steamapps\\common\\Hearts of Iron IV"))) {
            String path = "D:\\Program Files\\Steam\\steamapps\\common\\Hearts of Iron IV";
            if (checkValidity(path)) {
                return path;
            }
        }

        if (Files.exists(Path.of("C:\\SteamLibrary\\steamapps\\common\\Hearts of Iron IV"))) {
            String path = "C:\\SteamLibrary\\steamapps\\common\\Hearts of Iron IV";
            if (checkValidity(path)) {
                return path;
            }
        }

        if (Files.exists(Path.of("C:\\SteamLibrary\\steamapps\\common\\Hearts of Iron IV"))) {
            String path = "D:\\SteamLibrary\\steamapps\\common\\Hearts of Iron IV";
            if (checkValidity(path)) {
                return path;
            }
        }

        return "";
    }

    public static boolean checkValidity(String path) {
        if (Files.exists(Path.of(path + "\\history")) && Files.exists(Path.of(path + "\\common")) && Files.exists(Path.of(path + "\\gfx")) && Files.exists(Path.of(path + "\\localisation"))) {
            return true;
        }
        return false;
    }

    public static String tryToGetDefaultWorkingDir() {
        if (Files.exists(Path.of(FileSystemView.getFileSystemView().getDefaultDirectory().getPath() + "\\Paradox Interactive\\Hearts of Iron IV"))) {
            return FileSystemView.getFileSystemView().getDefaultDirectory().getPath() + "\\Paradox Interactive\\Hearts of Iron IV";
        }

        return "";
    }
}
