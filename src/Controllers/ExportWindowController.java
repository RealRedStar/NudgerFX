package Controllers;

import OtherClasses.GameDirectories;
import OtherClasses.Translations;
import Windows.ExportWindow;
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

    private static final GameDirectories directories = GameDirectories.getInstance();

    private static final Translations translations = Translations.getInstance();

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
            badSource.setTitle(translations.getText("badSourceTitle"));
            badSource.setHeaderText(translations.getText("badSourceHeader"));
            badSource.setContentText(translations.getText("badSourceText"));
            badSource.showAndWait();
            return;
        }

        if (!targetDir.exists() || !targetDir.isDirectory()) {
            Alert badTarget = new Alert(Alert.AlertType.WARNING);
            badTarget.setTitle(translations.getText("badTargetTitle"));
            badTarget.setHeaderText(translations.getText("badTargetHeader"));
            badTarget.setContentText(translations.getText("badTargetText"));
            badTarget.showAndWait();
            return;
        }

        if (exportFiles(sourceDir, targetDir)) {
            Alert exportDone = new Alert(Alert.AlertType.INFORMATION);
            exportDone.setTitle(translations.getText("exportDoneTitle"));
            exportDone.setHeaderText(translations.getText("exportDoneHeader"));
            exportDone.setContentText(translations.getText("exportDoneText"));
            exportDone.showAndWait();
            ExportWindow.getInstance().close();
        } else {
            Alert exportFailed = new Alert(Alert.AlertType.ERROR);
            exportFailed.setTitle(translations.getText("exportFailedTitle"));
            exportFailed.setContentText(translations.getText("exportFailedHeader"));
            exportFailed.setContentText(translations.getText("exportFailedText"));
            exportFailed.showAndWait();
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

    public void fillTextFields() {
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
