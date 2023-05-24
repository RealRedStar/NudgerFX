package CustomComponents;

import javafx.embed.swing.SwingFXUtils;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Objects;


public class FlagChooser extends HBox {

    public enum typeOfFlagView {
        DEFAULT, DEMOCRATIC, COMMUNIST, FASCIST, NEUTRAL
    }

    ImageView defaultFlagView;
    ImageView democraticFlagView;
    ImageView communistFlagView;
    ImageView fascistFlagView;
    ImageView neutralFlagView;

    public ImageView getDefaultFlagView() {
        return defaultFlagView;
    }

    public ImageView getDemocraticFlagView() {
        return democraticFlagView;
    }

    public ImageView getCommunistFlagView() {
        return communistFlagView;
    }

    public ImageView getFascistFlagView() {
        return fascistFlagView;
    }

    public ImageView getNeutralFlagView() {
        return neutralFlagView;
    }

    public FlagChooser() {
        this.setSpacing(10);
        Button addToAll = new Button(">");
        addToAll.setOnAction(event -> addToAll());
        this.setAlignment(Pos.CENTER);
        this.getChildren().addAll(getDefaultFlagComponents(), addToAll, getDemocraticFlagComponents(), getCommunistFlagComponents(), getFascistFlagComponents(), getNeutralFlagComponents());
    }

    private void addToAll() {
        democraticFlagView.setImage(defaultFlagView.getImage());
        communistFlagView.setImage(defaultFlagView.getImage());
        fascistFlagView.setImage(defaultFlagView.getImage());
        neutralFlagView.setImage(defaultFlagView.getImage());
    }

    private Node getDefaultFlagComponents() {
        VBox vBox = new VBox();
        vBox.setAlignment(Pos.CENTER);
        Label label = new Label("Výchozí:");
        defaultFlagView = new ImageView();
        defaultFlagView.setFitWidth(82);
        defaultFlagView.setFitHeight(52);
        defaultFlagView.setPreserveRatio(false);
        defaultFlagView.imageProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                defaultFlagView.setImage(new Image(Objects.requireNonNull(FlagChooser.class.getResourceAsStream("Textures\\no_flag.png"))));
            }
        });
        defaultFlagView.setOnMouseClicked(event -> changeFlag(typeOfFlagView.DEFAULT));
        defaultFlagView.setImage(new Image(Objects.requireNonNull(FlagChooser.class.getResourceAsStream("Textures\\no_flag.png"))));
        vBox.getChildren().addAll(label, defaultFlagView);
        return vBox;
    }

    private Node getDemocraticFlagComponents() {
        VBox vBox = new VBox();
        vBox.setAlignment(Pos.CENTER);
        Label label = new Label("Demokracie:");
        democraticFlagView = new ImageView();
        democraticFlagView.setFitWidth(82);
        democraticFlagView.setFitHeight(52);
        democraticFlagView.setPreserveRatio(false);
        democraticFlagView.imageProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                democraticFlagView.setImage(new Image(Objects.requireNonNull(FlagChooser.class.getResourceAsStream("Textures\\no_flag.png"))));
            }
        });
        democraticFlagView.setOnMouseClicked(event -> changeFlag(typeOfFlagView.DEMOCRATIC));
        democraticFlagView.setImage(new Image(Objects.requireNonNull(FlagChooser.class.getResourceAsStream("Textures\\no_flag.png"))));
        vBox.getChildren().addAll(label, democraticFlagView);
        return vBox;
    }

    private Node getCommunistFlagComponents() {
        VBox vBox = new VBox();
        vBox.setAlignment(Pos.CENTER);
        Label label = new Label("Komunismus:");
        communistFlagView = new ImageView();
        communistFlagView.setFitWidth(82);
        communistFlagView.setFitHeight(52);
        communistFlagView.setPreserveRatio(false);
        communistFlagView.imageProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                communistFlagView.setImage(new Image(Objects.requireNonNull(FlagChooser.class.getResourceAsStream("Textures\\no_flag.png"))));
            }
        });
        communistFlagView.setOnMouseClicked(event -> changeFlag(typeOfFlagView.COMMUNIST));
        communistFlagView.setImage(new Image(Objects.requireNonNull(FlagChooser.class.getResourceAsStream("Textures\\no_flag.png"))));
        vBox.getChildren().addAll(label, communistFlagView);
        return vBox;
    }

    private Node getFascistFlagComponents() {
        VBox vBox = new VBox();
        vBox.setAlignment(Pos.CENTER);
        Label label = new Label("Fašismus:");
        fascistFlagView = new ImageView();
        fascistFlagView.setFitWidth(82);
        fascistFlagView.setFitHeight(52);
        fascistFlagView.setPreserveRatio(false);
        fascistFlagView.imageProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                fascistFlagView.setImage(new Image(Objects.requireNonNull(FlagChooser.class.getResourceAsStream("Textures\\no_flag.png"))));
            }
        });
        fascistFlagView.setOnMouseClicked(event -> changeFlag(typeOfFlagView.FASCIST));
        fascistFlagView.setImage(new Image(Objects.requireNonNull(FlagChooser.class.getResourceAsStream("Textures\\no_flag.png"))));
        vBox.getChildren().addAll(label, fascistFlagView);
        return vBox;
    }

    private Node getNeutralFlagComponents() {
        VBox vBox = new VBox();
        vBox.setAlignment(Pos.CENTER);
        Label label = new Label("Neutralita:");
        neutralFlagView = new ImageView();
        neutralFlagView.setFitWidth(82);
        neutralFlagView.setFitHeight(52);
        neutralFlagView.setPreserveRatio(false);
        neutralFlagView.imageProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                neutralFlagView.setImage(new Image(Objects.requireNonNull(FlagChooser.class.getResourceAsStream("Textures\\no_flag.png"))));
            }
        });
        neutralFlagView.setOnMouseClicked(event -> changeFlag(typeOfFlagView.NEUTRAL));
        neutralFlagView.setImage(new Image(Objects.requireNonNull(FlagChooser.class.getResourceAsStream("Textures\\no_flag.png"))));
        vBox.getChildren().addAll(label, neutralFlagView);
        return vBox;
    }

    private void changeFlag(typeOfFlagView indexOfFlagViewer) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("obrázky", "*.BMP", "*.JPEG", "*.PNG"));
        Image image = null;
        try {
            File imageFile = fileChooser.showOpenDialog(null);
            BufferedImage bfImage = ImageIO.read(imageFile);
            image = SwingFXUtils.toFXImage(bfImage, null);
        } catch (Exception e) {
            System.out.println("Chyba při načítání obrázku");
        } finally {
            switch (indexOfFlagViewer) {
                case DEFAULT -> defaultFlagView.setImage(image);
                case DEMOCRATIC -> democraticFlagView.setImage(image);
                case COMMUNIST -> communistFlagView.setImage(image);
                case FASCIST -> fascistFlagView.setImage(image);
                case NEUTRAL -> neutralFlagView.setImage(image);
            }
        }
    }


}
