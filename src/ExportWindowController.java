import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.DirectoryChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class ExportWindowController {

    @FXML
    private Button chooseDirBtn1;

    @FXML
    private Button chooseDirBtn2;

    @FXML
    private TextField fromTXT;

    @FXML
    private TextField toTXT;

    GameDirectories directories = GameDirectories.getInstance();

    @FXML
    void exit(ActionEvent event) {
        ExportWindow.getInstance().close();
    }

    @FXML
    void exportFiles(ActionEvent event) {
        File sourceDir = new File(fromTXT.getText());
        File targetDir = new File(toTXT.getText());

        if (!sourceDir.exists() || !sourceDir.isDirectory()) {
            Alert badSource = new Alert(Alert.AlertType.WARNING);
            badSource.setTitle("Chybná zdrojová cesta");
            badSource.setHeaderText("Chybná zdrojová cesta");
            badSource.setContentText("Zdrojový adresář neexistuje nebo není adresářem!");
            badSource.showAndWait();
            return;
        }

        if (!targetDir.exists() || !targetDir.isDirectory()) {
            Alert badTarget = new Alert(Alert.AlertType.WARNING);
            badTarget.setTitle("Chybná cílová cesta");
            badTarget.setHeaderText("Chybná cílová cesta");
            badTarget.setContentText("Cílový adresář neexistuje nebo není adresářem!");
            badTarget.showAndWait();
            return;
        }

        if (exportFiles(sourceDir, targetDir)) {
            Alert done = new Alert(Alert.AlertType.INFORMATION);
            done.setTitle("Operace proběhla úspěšně.");
            done.setHeaderText("Operace proběhla úspěšně.");
            done.setContentText("Soubory byly úspěšně exportovány.");
            done.showAndWait();
            ExportWindow.getInstance().close();
        } else {
            Alert somethingWentWrong = new Alert(Alert.AlertType.ERROR);
            somethingWentWrong.setTitle("Chyba při exportování souborů");
            somethingWentWrong.setContentText("Nastala neočekávaná chyba při exportování souborů");
            somethingWentWrong.setContentText("Ujištěte se, že soubory, které chcete exportovat, nejsou využívány jinými procesy.");
            somethingWentWrong.showAndWait();
        }
    }

    boolean exportFiles(File source, File target) {
        File[] files = source.listFiles();
        if (files != null) {
            for (File file : files) {
                File newFile = new File(target, file.getName());
                if (newFile.exists() && newFile.isFile()) {
                    // Soubor se stejným jménem již existuje v cílovém adresáři, přepíšeme ho
                    try {
                        Files.copy(file.toPath(), newFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    } catch (IOException e) {
                        return false;
                    }
                } else if (file.isDirectory()) {
                    // Rekurzivně přesunout podadresář
                    File newDir = new File(target, file.getName());
                    newDir.mkdir();
                    exportFiles(file, newDir);
                } else {
                    // Přesunout soubor
                    try {
                        Files.copy(file.toPath(), newFile.toPath());
                    } catch (IOException e) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    void fillTextFields() {
        fromTXT.setText(directories.getWorkingDirPath());
        toTXT.setText(directories.getModDirPath());
    }

    @FXML
    void loadFromFileChooser(ActionEvent event) {
        Button button = (Button) event.getSource();

        int number = Integer.parseInt(button.getId().split("Btn")[1]);

        DirectoryChooser directoryChooser = new DirectoryChooser();
        File dir = directoryChooser.showDialog(null);

        if (dir != null) {
            switch (number) {
                case 1 -> fromTXT.setText(dir.getPath());
                case 2 -> toTXT.setText(dir.getPath());
            }
        }
    }

}
