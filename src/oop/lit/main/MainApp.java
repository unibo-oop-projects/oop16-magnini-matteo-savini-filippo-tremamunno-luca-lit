package oop.lit.main;

import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import oop.lit.controller.Controller;
import oop.lit.model.GameModel;
import oop.lit.view.visible.EnvironmentLayout;
import oop.lit.view.visible.LayoutMenu;

/**
 * This class manages the correct initialization of all the graphic components (and relative controllers)
 * of the LIT application when it starts being used.
 */
public class MainApp extends Application {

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
            final Scene scene = new Scene(this.seed, ROOT_LAYOUT_WIDTH, ROOT_LAYOUT_HEIGHT);
            primaryStage.setScene(scene);
            final GameModel gameModel = GameModel.DEFAULT_GAME_FACTORY.getGame();
            final EnvironmentLayout environment = new EnvironmentLayout(scene, gameModel, new Controller(gameModel));
            final LayoutMenu menu = new LayoutMenu();
            this.seed.setCenter(environment.getEnvironment());
            this.seed.setTop(menu.getRootMenu());
        });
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
