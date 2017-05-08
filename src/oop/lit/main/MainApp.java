package oop.lit.main;

import java.io.File;
import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import oop.lit.model.GameModel;
import oop.lit.view.ViewImpl;
import oop.lit.view.visible.EnvironmentLayoutController;
import oop.lit.view.visible.RootLayoutController;

/**
 * This class manages the correct initialization of all the graphic components (and relative controllers)
 * of the LIT application when it starts being used.
 */
public class MainApp extends Application {

    private static final double INTRO_HEIGHT = 300.0;
    private static final double INTRO_WIDTH = 400.0;

    private Stage primaryStage;
    private BorderPane rootLayout;

    @Override
    public void start(final Stage primaryStage) throws IOException {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("LIT - Ludoteca In Tasca");
        this.loadInitialScreen();
    }

    /**
     * Shows the initial screen of the LIT application, waiting for the user to click the button.
     */
    private void loadInitialScreen() {
        final BorderPane firstScreen = new BorderPane();
        final Button clickHere = new Button("INIZIA");
        firstScreen.setPrefSize(INTRO_WIDTH, INTRO_HEIGHT);
        firstScreen.setCenter(clickHere);

        final Scene initialScene = new Scene(firstScreen, INTRO_WIDTH, INTRO_HEIGHT);
        this.primaryStage.setScene(initialScene);
        this.primaryStage.setResizable(true);

        this.primaryStage.setScene(initialScene);
        this.primaryStage.show();

        clickHere.setOnMouseClicked(e -> {
            final Scene scene = new Scene(this.rootLayout);
            new EnvironmentLayoutController(scene, GameModel.DEFAULT_GAME_FACTORY.getGame(new ViewImpl(scene)));
            primaryStage.setScene(scene);
            this.initRootLayout();
            this.showSimulatorEnvironment();
        });
    }

    /**
     * Shows the simulator environment inside the root layout.
     */
    private void showSimulatorEnvironment() {
        try {
            // Carica l'ambiente di simulazione, cioè il LitLayout.
            final FXMLLoader loader = new FXMLLoader();
            loader.setLocation(new File("res/fxml/EnvironmentLayout.fxml").toURI().toURL());
            final AnchorPane environmentLayout = (AnchorPane) loader.load();
            // Colloca il lit layout nell'area centrale del root layout.
            this.rootLayout.setCenter(environmentLayout);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Initializes the root layout by loading the .fxml file and setting the scene.
     */
    private void initRootLayout() {
        try {
            // Carica il root layout dal file fxml nella cartella view.
            final FXMLLoader loader = new FXMLLoader();
            loader.setLocation(new File("res/fxml/RootLayout.fxml").toURI().toURL());
            this.rootLayout = (BorderPane) loader.load();
            // Mostra la scena contenente il root layout.
            this.primaryStage.show();
            // Dà al controller accesso alla MainApp
            final RootLayoutController controller = loader.getController();
            controller.setMainApp(this);
            this.primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns the main stage.
     * @return the stage of the application
     */
    public Stage getPrimaryStage() {
        return this.primaryStage;
    }

    /**
     * The main method of the application.
     * @param args the supplied command-line arguments as an array of String objects.
     */
    public static void main(final String[] args) {
        launch(args);
    }
}
