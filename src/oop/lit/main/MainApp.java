package oop.lit.main;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.stream.Collectors;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.FileChooser.ExtensionFilter;
import oop.lit.controller.Controller;
import oop.lit.model.GameModel;
import oop.lit.model.game.Game;
import oop.lit.util.FileType;
import oop.lit.view.EnvironmentLayout;
import oop.lit.view.ViewImpl;

/**
 * This class manages the correct initialization of all the graphic components (and relative controllers)
 * of the LIT application when it starts being used.
 */
public class MainApp extends Application {
    private static final String FILE_ERR_FNF_MSG = "Can't read provided file.";
    private static final String FILE_ERR_IO_MSG = "Error while reading provided file.";
    private static final String FILE_ERR_WRONG_MSG = "Provided file doesn't contain a lit simple game save.";

    private static final double JAVA_VERSION = getVersion();
    private static final double REQUIRED = 1.8;
    private static final String MESSAGE = "La tua versione di Java non è compatibile con i requisiti minimi richiesti per una corretta esecuzione dell'applicazione.";

    private static final double PADDING = 20.0;
    private static final int CARAMEL_R = 167;
    private static final int CARAMEL_G = 107;
    private static final int CARAMEL_B = 41;
    private static final double INTRO_HEIGHT = 300.0;
    private static final double INTRO_WIDTH = 400.0;
    private static final double ROOT_LAYOUT_HEIGHT = 625.0;
    private static final double ROOT_LAYOUT_WIDTH = 1100.0;
    private static final double BUTTON_FONT_SIZE = 18.0;

    private Stage primaryStage;
    private final BorderPane seed = new BorderPane();

    @Override
    public void start(final Stage primaryStage) throws IOException {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("LIT - Ludoteca In Tasca");
        // Set the application icon.
        this.primaryStage.getIcons().add(new Image("file:res/lit_icon.png"));
        this.loadInitialScreen();
    }

    /**
     * Shows the initial screen of the LIT application, waiting for the user to click the button. Once
     * it is clicked, it generates the functioning environment of the LIT application.
     */
    private void loadInitialScreen() {
        final Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        this.primaryStage.setX((screenBounds.getWidth() - this.primaryStage.getWidth()) / 2.0);
        this.primaryStage.setY((screenBounds.getHeight() - this.primaryStage.getHeight()) / 2.0);
        final BackgroundFill stageColor = new BackgroundFill(Color.rgb(CARAMEL_R, CARAMEL_G, CARAMEL_B), null, null);

        final BorderPane firstScreen = new BorderPane();
        final HBox buttonRow = new HBox(PADDING);
        final Button clickHere = new Button("INIZIA");
        final Button load = new Button("LOAD");
        buttonRow.getChildren().add(clickHere);
        buttonRow.getChildren().add(load);
        buttonRow.setAlignment(Pos.CENTER);
        firstScreen.setBackground(new Background(stageColor));
        clickHere.setBackground(new Background(new BackgroundFill(Color.WHEAT, null, null)));
        clickHere.setFont(new Font("Bauhaus 93", BUTTON_FONT_SIZE));
        clickHere.setEffect(new DropShadow());
        load.setBackground(new Background(new BackgroundFill(Color.WHEAT, null, null)));
        load.setFont(new Font("Bauhaus 93", BUTTON_FONT_SIZE));
        load.setEffect(new DropShadow());
        firstScreen.setPrefSize(INTRO_WIDTH, INTRO_HEIGHT);
        firstScreen.setCenter(buttonRow);

        final Scene initialScene = new Scene(firstScreen, INTRO_WIDTH, INTRO_HEIGHT);
        this.primaryStage.setScene(initialScene);
        this.primaryStage.setResizable(true);

        this.primaryStage.show();

        clickHere.setOnMouseClicked(e -> {
            this.initGame(GameModel.DEFAULT_GAME_FACTORY.getGame());
        });
        load.setOnMouseClicked(e -> {
            final FileChooser chooser = new FileChooser();
            chooser.getExtensionFilters().addAll(
                    new ExtensionFilter(FileType.LITSAV.getTypeName(), FileType.LITSAV.getNameExtensions().stream()
                            .map(ext -> "*." + ext).collect(Collectors.toList())),
                    new ExtensionFilter("Show all", "*"));
            final File file = chooser.showOpenDialog(load.getScene().getWindow());
            if (file != null) {
                try (ObjectInputStream stream = new ObjectInputStream(
                        new BufferedInputStream(new FileInputStream(file)))) {
                    final Object readObject = stream.readObject();

                    if (readObject instanceof Game<?, ?>) {
                        this.initGame(new GameModel((Game<?, ?>) readObject));
                    } else {
                        this.showErrorMessage(FILE_ERR_WRONG_MSG);
                    }
                } catch (FileNotFoundException e1) {
                    this.showErrorMessage(FILE_ERR_FNF_MSG);
                } catch (IOException e1) {
                    this.showErrorMessage(FILE_ERR_IO_MSG);
                } catch (ClassNotFoundException e1) {
                    this.showErrorMessage(FILE_ERR_WRONG_MSG);
                }
            }
        });
    }

    private void showErrorMessage(final String message) {
        final Alert alert = new Alert(AlertType.ERROR);
        alert.setContentText(message);
        alert.showAndWait();
    }
 
    private void initGame(final GameModel gameModel) {
        final Scene scene = new Scene(this.seed, ROOT_LAYOUT_WIDTH, ROOT_LAYOUT_HEIGHT);

        primaryStage.setScene(scene);

        final Controller controller = new Controller(gameModel, new ViewImpl());
        final EnvironmentLayout environment = new EnvironmentLayout(scene, gameModel, controller);
        this.seed.setCenter(environment.getEnvironment());

        this.primaryStage.show();
    }

    /**
     * Returns the main stage.
     * @return the stage of the application
     */
    public Stage getPrimaryStage() {
        return this.primaryStage;
    }

    // Metodo privato statico per generare il messaggio all'utente che non abbia Java 8 installato sulla
    // sua macchina.
    private static void showDenialMessage() {
        final Stage denialStage = new Stage();
        final BorderPane denialScreen = new BorderPane();
        final Label denialMessage = new Label(MESSAGE);
        denialScreen.setPrefSize(INTRO_WIDTH, INTRO_HEIGHT);
        denialMessage.setAlignment(Pos.CENTER);
        denialScreen.setCenter(denialMessage);

        final Scene denialScene = new Scene(denialScreen);
        denialStage.setScene(denialScene);
    }

    // Metodo privato statico che permette al main di ottenere la versione di Java installata nel sistema
    // in un formato appropriato per un confronto con il requisito, espresso come un numero double.
    private static double getVersion() {
        final String version = System.getProperty("java.version");
        int pos = version.indexOf('.');
        pos = version.indexOf('.', pos + 1);
        return Double.parseDouble(version.substring(0, pos));
    }

    /**
     * The main method of the application.
     * @param args the supplied command-line arguments as an array of String objects.
     */
    public static void main(final String[] args) {
        // Dato l'uso frequente di stream e sintassi Lambda all'interno dell'applicazione, è importante
        // verificare che la corretta versione di Java (la 8) sia installata all'interno del sistema. Se
        // tale requisito è soddisfatto l'applicazione può iniziare la sua esecuzione, altrimenti l'utente
        // viene informato di tale incompatibilità.
        if (JAVA_VERSION >= REQUIRED) {
            launch(args);
        } else {
            showDenialMessage();
        }
    }
}
