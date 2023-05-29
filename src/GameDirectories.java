import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

import javax.swing.filechooser.FileSystemView;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class GameDirectories {
    private String gamePath;
    private String workingDirPath;
    private String modDirPath;

    private static GameDirectories INSTANCE;

    private GameDirectories(String gamePath, String workingDirPath, String modDirPath) {
        this.gamePath = gamePath;
        this.workingDirPath = workingDirPath;
        this.modDirPath = modDirPath;
    }

    private void setGamePath(String gamePath) {
        this.gamePath = gamePath;
    }

    private void setWorkingDirPath(String workingDirPath) {
        this.workingDirPath = workingDirPath;
    }

    private void setModDirPath(String modDirPath) {
        this.modDirPath = modDirPath;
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

    public static boolean initDirectories() throws IOException {
        if (!Files.exists(Path.of(System.getenv("APPDATA") + "\\NudgerFX")) || !Files.exists(Path.of(System.getenv("APPDATA") + "\\NudgerFX\\UserPreferredDirectories.txt")))
            return false;


        try {
            BufferedReader bf = new BufferedReader(new FileReader(System.getenv("APPDATA") + "\\NudgerFX\\UserPreferredDirectories.txt"));
            String[] directories = new String[3];
            String line = bf.readLine();
            int i = 0;
            while (line != null) {
                directories[i] = line;
                i++;
                line = bf.readLine();
            }
            if (directories[0] == null || directories[1] == null)
                return false;


            INSTANCE = new GameDirectories(directories[0], directories[1], directories[2]);

            return true;
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Chyba při načítání souboru s preferovanými adresáři");
            alert.setHeaderText("Vyskytla se chyba při načítání hlavního adresáře aplikace.");
            alert.setContentText("Nebylo možné přečíst hlavní adresář aplikace NudgerFX s preferovanými pracovními adresáři hry Hearts of Iron IV. Budete muset znovu zadat adresáře v prvotním nastavení.");
            e.printStackTrace();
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
            BufferedWriter bf = new BufferedWriter(new FileWriter(System.getenv("APPDATA") + "\\NudgerFX\\UserPreferredDirectories.txt"));
            bf.write(INSTANCE.getGamePath() + "\n");
            bf.write(INSTANCE.getWorkingDirPath() + "\n");
            bf.write(INSTANCE.getModDirPath() + "\n");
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
        if (Files.exists(Path.of(path + "\\history")) && Files.exists(Path.of(path + "\\common")) && Files.exists(Path.of(path + "\\gfx")) && Files.exists(Path.of(path + "\\interface")) && Files.exists(Path.of(path + "\\localisation"))) {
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
