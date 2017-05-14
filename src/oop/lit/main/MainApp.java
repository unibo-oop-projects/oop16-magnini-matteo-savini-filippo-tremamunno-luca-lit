package oop.lit.main;

import java.io.IOException;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Screen;
import javafx.stage.Stage;
import oop.lit.controller.Controller;
import oop.lit.model.GameModel;
import oop.lit.view.EnvironmentLayout;
import oop.lit.view.LayoutMenu;

/**
 * This class manages the correct initialization of all the graphic components (and relative controllers)
 * of the LIT application when it starts being used.
 */
public class MainApp extends Application {

    private static final double JAVA_VERSION = getVersion();
    private static final double REQUIRED = 1.8;

    private static final double INTRO_HEIGHT = 300.0;
    private static final double INTRO_WIDTH = 400.0;
    private static final double ROOT_LAYOUT_HEIGHT = 625.0;
    private static final double ROOT_LAYOUT_WIDTH = 1100.0;

    private Stage primaryStage;
    private final BorderPane seed = new BorderPane();

    @Override
    public void start(final Stage primaryStage) throws IOException {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("LIT - Ludoteca In Tasca");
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

        final BorderPane firstScreen = new BorderPane();
        final Button clickHere = new Button("INIZIA");
        firstScreen.setPrefSize(INTRO_WIDTH, INTRO_HEIGHT);
        firstScreen.setCenter(clickHere);

        final Scene initialScene = new Scene(firstScreen, INTRO_WIDTH, INTRO_HEIGHT);
        this.primaryStage.setScene(initialScene);
        this.primaryStage.setResizable(true);

        this.primaryStage.show();

        clickHere.setOnMouseClicked(e -> {
            final Scene scene = new Scene(this.seed, ROOT_LAYOUT_WIDTH, ROOT_LAYOUT_HEIGHT);
            primaryStage.setScene(scene);

            final GameModel gameModel = GameModel.DEFAULT_GAME_FACTORY.getGame();
            final Controller controller = new Controller(gameModel);
            final EnvironmentLayout environment = new EnvironmentLayout(scene, gameModel, controller);
            controller.getBase().getSelection().makeSceneFitForMultiSelection(scene);
            final LayoutMenu menu = new LayoutMenu();
            this.seed.setCenter(environment.getEnvironment());
            this.seed.setTop(menu.getRootMenu());

            this.primaryStage.show();
        });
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
<<<<<<< HEAD
        final Label denialMessage = new Label("La tua versione di Java non � compatibile\n"
                                              + "con i requisiti minimi richiesti per una\n"
=======
        final Label denialMessage = new Label("La tua versione di Java non è compatibile" + "\n"
                                              + "con i requisiti minimi richiesti per una" + "\n"
>>>>>>> cc3b0d35db2854957dbc373c239899cfd2367640
                                              + "corretta esecuzione dell'applicazione.");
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
<<<<<<< HEAD
        // Dato l'uso frequente di stream e sintassi Lambda all'interno dell'applicazione, � importante
        // verificare che la corretta versione di Java (la 8) sia installata all'interno del sistema. Se
        // tale requisito � soddisfatto l'applicazione pu� iniziare la sua esecuzione, altrimenti l'utente
        // viene informato di tale incompatibilit�.
=======
        // Dato l'uso frequente di stream e sintassi Lambda all'interno dell'applicazione, è importante
        // verificare che la corretta versione di Java (la 8) sia installata all'interno del sistema. Se
        // tale requisito è soddisfatto l'applicazione può iniziare la sua esecuzione, altrimenti l'utente
        // viene informato di tale incompatibilità.
>>>>>>> cc3b0d35db2854957dbc373c239899cfd2367640
        if (JAVA_VERSION >= REQUIRED) {
            launch(args);
        } else {
            showDenialMessage();
        }
    }
}
