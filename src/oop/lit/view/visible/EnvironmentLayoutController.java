package oop.lit.view.visible;

import javafx.fxml.FXML;
import javafx.geometry.Orientation;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TabPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import oop.lit.main.MainApp;

/**
 * A controller class for the actions permitted in the simulator environment.
 */
public class EnvironmentLayoutController {

    @FXML
    private VBox elementVBox;
    @FXML
    private VBox optionVBox;
    @FXML
    private VBox firstTabVBox;
    @FXML
    private VBox secondTabVBox;
    @FXML
    private HBox boardHBox;

    @FXML
    private Pane boardPane;
    @FXML
    private TabPane leftPane;
    @FXML
    private ScrollPane rightScroll;

    @FXML
    private Label leftColumnTitle;
    @FXML
    private Label rightColumnTitle;

    @FXML
    private final Separator leftVertical = new Separator();
    @FXML
    private final Separator rightVertical = new Separator();
    @FXML
    private final Separator leftHorizontal = new Separator();
    @FXML
    private final Separator rightHorizontal = new Separator();

    // Riferimento alla classe main dell'applicazione.
    private MainApp mainApp;

    /**
     * The constructor of this class is called before the initialize() method.
     */
    public EnvironmentLayoutController() {
        this.leftVertical.setOrientation(Orientation.VERTICAL);
        this.rightVertical.setOrientation(Orientation.VERTICAL);
    }

    // Questo metodo inizializza la classe controller. E' chiamato automaticamente dopo
    // che il file .fxml è stato a sua volta chiamato.
    @FXML
    private void initialize() {
    	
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
