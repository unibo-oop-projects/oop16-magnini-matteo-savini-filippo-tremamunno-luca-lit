package oop.lit.view.visible;

import javafx.css.StyleableProperty;
import javafx.fxml.FXML;
import javafx.geometry.Orientation;
import javafx.scene.control.Accordion;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.Node;
import oop.lit.main.MainApp;

/**
 * A controller class for the actions permitted in the simulator environment.
 */
public class LitLayoutController {

    @FXML
    private Accordion accordionMenu;

    @FXML
    private ScrollPane rightScroll;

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
    public LitLayoutController() {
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
