package oop.lit.view.visible;

import oop.lit.main.MainApp;

/**
 * A controller for the actions enabled by the commands in the menu bar.
 */
public class RootLayoutController {

    // Riferimento alla classe main dell'applicazione.
    private MainApp mainApp;

    /**
     * Is called by the main application to give a reference back to itself.
     * 
     * @param mainApp reference to the main class itself
     */
    public void setMainApp(final MainApp mainApp) {
        this.mainApp = mainApp;
    }

}
