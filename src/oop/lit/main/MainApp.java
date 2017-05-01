package oop.lit.main;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import oop.lit.view.visible.RootLayoutController;

/**
 * This class manages the correct initialization of all the graphic components (and relative controllers)
 * of the LIT application when it starts being used.
 */
public class MainApp extends Application {

    private Stage primaryStage;
    private BorderPane rootLayout;

    @Override
    public void start(final Stage primaryStage) throws IOException {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("LIT - Ludoteca In Tasca");
        this.initRootLayout();
        this.showSimulatorEnvironment();
    }

    /**
     * Shows the simulator environment inside the root layout.
     */
    private void showSimulatorEnvironment() {
        try {
            // Carica l'ambiente di simulazione, cioè il LitLayout.
            final FXMLLoader loader = new FXMLLoader();
            loader.setLocation(MainApp.class.getResource("view/LitLayout.fxml"));
            final AnchorPane litLayout = (AnchorPane) loader.load();
            // Colloca il lit layout nell'area centrale del root layout.
            rootLayout.setCenter(litLayout);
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
            loader.setLocation(MainApp.class.getResource("view/RootLayout.fxml"));
            rootLayout = (BorderPane) loader.load();
            // Mostra la scena contenente il root layout.
            final Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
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
