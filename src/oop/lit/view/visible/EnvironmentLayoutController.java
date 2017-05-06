package oop.lit.view.visible;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TabPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import oop.lit.main.MainApp;
import oop.lit.model.GameModel;
import oop.lit.view.fundamentals.GroupViewerView;

/**
 * A controller class for the actions permitted in the simulator environment.
 */
public class EnvironmentLayoutController {

    private static final String LEFT_TITLE = "ELEMENTI";
    private static final String RIGHT_TITLE = "OPZIONI";

    @FXML
    private VBox elementVBox = new VBox(3);
    @FXML
    private VBox optionVBox = new VBox(3);
    @FXML
    private VBox tabVBox;
    @FXML
    private VBox scrollVBox;
    @FXML
    private HBox boardHBox = new HBox(3);

    @FXML
    private Pane boardPane;
    @FXML
    private TabPane leftPane;
    @FXML
    private ScrollPane rightScroll;

    @FXML
    private final Label leftColumnTitle = new Label(LEFT_TITLE);
    @FXML
    private final Label rightColumnTitle = new Label(RIGHT_TITLE);

    @FXML
    private final Separator leftVertical = new Separator();
    @FXML
    private final Separator rightVertical = new Separator();
    @FXML
    private final Separator leftHorizontal = new Separator();
    @FXML
    private final Separator rightHorizontal = new Separator();

    private final Scene environmentScene;
    private final GameModel gm;

    /**
     * The class constructor. It's used only for non-graphic elements.
     * 
     * @param scene
     *         the scene of the graphic interface
     * @param gameModel
     *         the model of the desired game
     */
    public EnvironmentLayoutController(final Scene scene, final GameModel gameModel) {
        this.environmentScene = scene;
        this.gm = gameModel;
    }

    // Riferimento alla classe main dell'applicazione.
    private MainApp mainApp;

    // Questo metodo inizializza la classe controller. E' chiamato automaticamente dopo
    // che il file .fxml è stato a sua volta chiamato.
    @FXML
    private void initialize() {
        new GroupViewerView(leftPane, gm.getGroupViewer());
    }

    /**
     * It is called by the main application to give a reference back to itself.
     * 
     * @param mainApp reference to the main class itself
     */
    public void setMainApp(final MainApp mainApp) {
        this.mainApp = mainApp;
    }

}
