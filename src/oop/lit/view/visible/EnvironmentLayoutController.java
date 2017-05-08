package oop.lit.view.visible;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TabPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import oop.lit.controller.base.AbstractSelection;
import oop.lit.main.MainApp;
import oop.lit.model.GameModel;

/**
 * A controller class for the actions permitted in the simulator environment.
 */
public class EnvironmentLayoutController {

    private static final String LEFT_TITLE = "ELEMENTI";
    private static final String RIGHT_TITLE = "OPZIONI";

    private VBox elementVBox = new VBox(3);
    private VBox optionVBox = new VBox(3);
    private VBox tabVBox;
    private VBox scrollVBox;
    private HBox boardHBox = new HBox(3);

    private Pane boardPane;
    private TabPane leftPane;
    private ScrollPane rightScroll;

    private final Label leftColumnTitle = new Label(LEFT_TITLE);
    private final Label rightColumnTitle = new Label(RIGHT_TITLE);

    private final Separator leftVertical = new Separator();
    private final Separator rightVertical = new Separator();
    private final Separator leftHorizontal = new Separator();
    private final Separator rightHorizontal = new Separator();

    private final Scene environmentScene;
    private final GameModel gm;
    private final AbstractSelection selection;

    // Riferimento alla classe main dell'applicazione.
    private MainApp mainApp;

    /**
     * The class constructor. It's used only for non-graphic elements.
     * 
     * @param scene
     *         the scene of the graphic interface
     * @param gameModel
     *         the model of the desired game
     * @param selection
     *         the instance of Selection that gives the class access to the method that allows
     *         us to attach the relative EventHandler
     */
    public EnvironmentLayoutController(final Scene scene, final GameModel gameModel, 
                                       final AbstractSelection selection) {
        this.environmentScene = scene;
        this.gm = gameModel;
        this.selection = selection;
    }

    // Questo metodo inizializza la classe controller. E' chiamato automaticamente dopo
    // che il file .fxml è stato a sua volta chiamato.
    private void initialize() {
        new GroupViewerView(leftPane, gm.getGroupViewer(), selection);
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
