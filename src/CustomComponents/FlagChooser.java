package CustomComponents;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.embed.swing.SwingFXUtils;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

import javafx.stage.FileChooser;

import javax.imageio.ImageIO;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;



public class FlagChooser extends GridPane {

    public enum typeOfFlagView {
        DEFAULT, DEMOCRATIC, COMMUNIST, FASCIST, NEUTRAL
    }

    private ImageView defaultFlagView;
    private ImageView democraticFlagView;
    private ImageView communistFlagView;
    private ImageView fascistFlagView;
    private ImageView neutralFlagView;

    private StringProperty defaultFlagPath;
    private StringProperty democraticFlagPath;
    private StringProperty communistFlagPath;
    private StringProperty fascistFlagPath;
    private StringProperty neutralFlagPath;

    private boolean isDefaultEmpty = true;
    private boolean isDemocraticEmpty = true;
    private boolean isCommunistEmpty = true;
    private boolean isFascistEmpty = true;
    private boolean isNeutralEmpty = true;

    public boolean isDefaultEmpty() {
        return isDefaultEmpty;
    }

    public boolean isDemocraticEmpty() {
        return isDemocraticEmpty;
    }

    public boolean isCommunistEmpty() {
        return isCommunistEmpty;
    }

    public boolean isFascistEmpty() {
        return isFascistEmpty;
    }

    public boolean isNeutralEmpty() {
        return isNeutralEmpty;
    }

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
        this.setHgap(10);
        getDefaultFlagComponents();
        getDemocraticFlagComponents();
        getCommunistFlagComponents();
        getFascistFlagComponents();
        getNeutralFlagComponents();
    }

    private void addToAll() {
        if (isDefaultEmpty()) {
            democraticFlagView.setImage(null);
            communistFlagView.setImage(null);
            fascistFlagView.setImage(null);
            neutralFlagView.setImage(null);
        } else {
            democraticFlagView.setImage(defaultFlagView.getImage());
            communistFlagView.setImage(defaultFlagView.getImage());
            fascistFlagView.setImage(defaultFlagView.getImage());
            neutralFlagView.setImage(defaultFlagView.getImage());
        }
    }

    private void getDefaultFlagComponents() {
        Label label = new Label("Výchozí:");
        label.setId("defaultFlagLabel");
        defaultFlagPath = new SimpleStringProperty();
        defaultFlagView = new ImageView();
        defaultFlagView.setFitWidth(82);
        defaultFlagView.setFitHeight(52);
        defaultFlagView.setPreserveRatio(false);
        StackPane defaultFlagViewPane = new StackPane();
        defaultFlagViewPane.setId("flagChooserView");
        defaultFlagViewPane.getChildren().add(defaultFlagView);
        Button remove = new Button("X");
        remove.setId("flagChooserRemoveBtn");
        remove.setOnAction(event -> removeFlag(typeOfFlagView.DEFAULT));
        remove.setVisible(false);
        remove.setTranslateX(10);
        remove.setTranslateY(-10);
        defaultFlagView.imageProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
//                defaultFlagView.setImage(new Image(Objects.requireNonNull(FlagChooser.class.getResourceAsStream("Textures\\no_flag.png"))));
                try {
                    defaultFlagView.setImage(SwingFXUtils.toFXImage(ImageIO.read(new File("Resources\\Textures\\no_flag.png")), null));
                    isDefaultEmpty = true;

                    remove.setVisible(false);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                isDefaultEmpty = false;
                remove.setVisible(true);
            }
        });
        defaultFlagView.setOnMouseClicked(event -> changeFlag(typeOfFlagView.DEFAULT));
        try {
            defaultFlagView.setImage(SwingFXUtils.toFXImage(ImageIO.read(new File("Resources\\Textures\\no_flag.png")), null));

        } catch (IOException e) {
            e.printStackTrace();
        }
        Button addToAll = new Button(">");
        addToAll.setId("flagChooserAddToAllBtn");
        addToAll.setOnAction(event -> addToAll());
        ColumnConstraints columnConstraints = new ColumnConstraints();
        this.add(label, 0, 0);
        this.add(defaultFlagViewPane, 0, 1);
        this.add(remove, 0, 1);
        GridPane.setHalignment(label, HPos.CENTER);
        GridPane.setHalignment(remove, HPos.RIGHT);
        GridPane.setValignment(remove, VPos.TOP);
        this.add(addToAll, 1, 1);

    }

    private void removeFlag(typeOfFlagView type) {
        switch (type) {
            case DEFAULT -> defaultFlagView.setImage(null);
            case DEMOCRATIC -> democraticFlagView.setImage(null);
            case COMMUNIST -> communistFlagView.setImage(null);
            case FASCIST -> fascistFlagView.setImage(null);
            case NEUTRAL -> neutralFlagView.setImage(null);
        }
    }

    private void getDemocraticFlagComponents() {
        Label label = new Label("Demokracie:");
        label.setId("democraticLabel");
        democraticFlagPath = new SimpleStringProperty();
        democraticFlagView = new ImageView();
        democraticFlagView.setFitWidth(82);
        democraticFlagView.setFitHeight(52);
        democraticFlagView.setPreserveRatio(false);
        StackPane democraticFlagViewPane = new StackPane();
        democraticFlagViewPane.setId("flagChooserView");
        democraticFlagViewPane.getChildren().add(democraticFlagView);
        Button remove = new Button("X");
        remove.setId("flagChooserRemoveBtn");
        remove.setOnAction(event -> removeFlag(typeOfFlagView.DEMOCRATIC));
        remove.setVisible(false);
        remove.setTranslateX(10);
        remove.setTranslateY(-10);
        democraticFlagView.imageProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                try {
                    democraticFlagView.setImage(SwingFXUtils.toFXImage(ImageIO.read(new File("Resources\\Textures\\no_flag.png")), null));
                    isDemocraticEmpty = true;

                    remove.setVisible(false);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                isDemocraticEmpty = false;
                remove.setVisible(true);
            }
        });
        democraticFlagView.setOnMouseClicked(event -> changeFlag(typeOfFlagView.DEMOCRATIC));
        try {
            democraticFlagView.setImage(SwingFXUtils.toFXImage(ImageIO.read(new File("Resources\\Textures\\no_flag.png")), null));

        } catch (IOException e) {
            e.printStackTrace();
        }
        this.add(label, 2, 0);
        GridPane.setHalignment(label, HPos.CENTER);
        this.add(democraticFlagViewPane, 2, 1);
        this.add(remove, 2, 1);
        GridPane.setHalignment(label, HPos.CENTER);
        GridPane.setHalignment(remove, HPos.RIGHT);
        GridPane.setValignment(remove, VPos.TOP);
    }

    private void getCommunistFlagComponents() {
        VBox vBox = new VBox();
        vBox.setAlignment(Pos.CENTER);
        Label label = new Label("Komunismus:");
        label.setId("communismLabel");
        communistFlagPath = new SimpleStringProperty();
        communistFlagView = new ImageView();
        communistFlagView.setFitWidth(82);
        communistFlagView.setFitHeight(52);
        communistFlagView.setPreserveRatio(false);
        StackPane communistFlagViewPane = new StackPane();
        communistFlagViewPane.setId("flagChooserView");
        communistFlagViewPane.getChildren().add(communistFlagView);
        Button remove = new Button("X");
        remove.setId("flagChooserRemoveBtn");
        remove.setOnAction(event -> removeFlag(typeOfFlagView.COMMUNIST));
        remove.setVisible(false);
        remove.setTranslateX(10);
        remove.setTranslateY(-10);
        communistFlagView.imageProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                try {
                    communistFlagView.setImage(SwingFXUtils.toFXImage(ImageIO.read(new File("Resources\\Textures\\no_flag.png")), null));
                    isCommunistEmpty = true;
                    remove.setVisible(false);

                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                isCommunistEmpty = false;
                remove.setVisible(true);
            }
        });
        communistFlagView.setOnMouseClicked(event -> changeFlag(typeOfFlagView.COMMUNIST));
        try {
            communistFlagView.setImage(SwingFXUtils.toFXImage(ImageIO.read(new File("Resources\\Textures\\no_flag.png")), null));

        } catch (IOException e) {
            e.printStackTrace();
        }
        this.add(label, 3, 0);
        GridPane.setHalignment(label, HPos.CENTER);
        this.add(communistFlagViewPane, 3, 1);
        this.add(remove, 3, 1);
        GridPane.setHalignment(remove, HPos.RIGHT);
        GridPane.setValignment(remove, VPos.TOP);
    }

    private void getFascistFlagComponents() {
        VBox vBox = new VBox();
        vBox.setAlignment(Pos.CENTER);
        Label label = new Label("Fašismus:");
        label.setId("fascismLabel");
        fascistFlagPath = new SimpleStringProperty();
        fascistFlagView = new ImageView();
        fascistFlagView.setFitWidth(82);
        fascistFlagView.setFitHeight(52);
        fascistFlagView.setPreserveRatio(false);
        StackPane fascistFlagViewPane = new StackPane();
        fascistFlagViewPane.setId("flagChooserView");
        fascistFlagViewPane.getChildren().add(fascistFlagView);
        Button remove = new Button("X");
        remove.setId("flagChooserRemoveBtn");
        remove.setOnAction(event -> removeFlag(typeOfFlagView.FASCIST));
        remove.setVisible(false);
        remove.setTranslateX(10);
        remove.setTranslateY(-10);
        fascistFlagView.imageProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                try {
                    fascistFlagView.setImage(SwingFXUtils.toFXImage(ImageIO.read(new File("Resources\\Textures\\no_flag.png")), null));
                    isFascistEmpty = true;
                    remove.setVisible(false);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                isFascistEmpty = false;
                remove.setVisible(true);
            }
        });
        fascistFlagView.setOnMouseClicked(event -> changeFlag(typeOfFlagView.FASCIST));
        try {
            fascistFlagView.setImage(SwingFXUtils.toFXImage(ImageIO.read(new File("Resources\\Textures\\no_flag.png")), null));

        } catch (IOException e) {
            e.printStackTrace();
        }
        this.add(label, 4, 0);
        GridPane.setHalignment(label, HPos.CENTER);
        this.add(fascistFlagViewPane, 4, 1);
        this.add(remove, 4, 1);
        GridPane.setHalignment(remove, HPos.RIGHT);
        GridPane.setValignment(remove, VPos.TOP);
    }

    private void getNeutralFlagComponents() {
        VBox vBox = new VBox();
        vBox.setAlignment(Pos.CENTER);
        Label label = new Label("Neutralita:");
        label.setId("neutralityLabel");
        neutralFlagPath = new SimpleStringProperty();
        neutralFlagView = new ImageView();
        neutralFlagView.setFitWidth(82);
        neutralFlagView.setFitHeight(52);
        neutralFlagView.setPreserveRatio(false);
        StackPane neutralFlagViewPane = new StackPane();
        neutralFlagViewPane.setId("flagChooserView");
        neutralFlagViewPane.getChildren().add(neutralFlagView);
        Button remove = new Button("X");
        remove.setId("flagChooserRemoveBtn");
        remove.setOnAction(event -> removeFlag(typeOfFlagView.NEUTRAL));
        remove.setVisible(false);
        remove.setTranslateX(10);
        remove.setTranslateY(-10);
        neutralFlagView.imageProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                try {
                    neutralFlagView.setImage(SwingFXUtils.toFXImage(ImageIO.read(new File("Resources\\Textures\\no_flag.png")), null));
                    isNeutralEmpty = true;
                    remove.setVisible(false);

                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                isNeutralEmpty = false;
                remove.setVisible(true);
            }
        });
        neutralFlagView.setOnMouseClicked(event -> changeFlag(typeOfFlagView.NEUTRAL));
        try {
            neutralFlagView.setImage(SwingFXUtils.toFXImage(ImageIO.read(new File("Resources\\Textures\\no_flag.png")), null));

        } catch (IOException e) {
            e.printStackTrace();
        }
        this.add(label, 5, 0);
        GridPane.setHalignment(label, HPos.CENTER);
        this.add(neutralFlagViewPane, 5, 1);
        this.add(remove, 5, 1);
        GridPane.setHalignment(remove, HPos.RIGHT);
        GridPane.setValignment(remove, VPos.TOP);
    }

    private void changeFlag(typeOfFlagView indexOfFlagViewer) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("pictures", "*.BMP", "*.JPG", "*.JPEG", "*.PNG", "*.TGA"));
        Image image = null;
        File imageFile;
        try {
            imageFile = fileChooser.showOpenDialog(null);
            BufferedImage bfImage = ImageIO.read(imageFile);
            image = SwingFXUtils.toFXImage(bfImage, null);
            switch (indexOfFlagViewer) {
                case DEFAULT -> {
                    defaultFlagView.setImage(image);
                    defaultFlagPath.set(imageFile.getPath());
                }
                case DEMOCRATIC -> {
                    democraticFlagView.setImage(image);
                    democraticFlagPath.set(imageFile.getPath());
                }
                case COMMUNIST -> {
                    communistFlagView.setImage(image);
                    communistFlagPath.set(imageFile.getPath());
                }
                case FASCIST -> {
                    fascistFlagView.setImage(image);
                    fascistFlagPath.set(imageFile.getPath());
                }
                case NEUTRAL -> {
                    neutralFlagView.setImage(image);
                    neutralFlagPath.set(imageFile.getPath());
                }
            }
        } catch (Exception ignored) {

        }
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
}
