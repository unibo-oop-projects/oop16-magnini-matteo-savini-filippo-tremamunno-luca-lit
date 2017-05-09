package oop.lit.view.visible;

import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import oop.lit.main.MainApp;

/**
 * A controller for the actions enabled by the commands in the menu bar.
 */
public class LayoutMenu {

    private static final String FILE = "File";
    private static final String EDIT = "Edit";
    private static final String HELP = "Help";
    private static final double ROOT_LAYOUT_WIDTH = 1100.0;
    private static final double MENU_HEIGHT = 25.0;

    private final MenuBar rootMenu = new MenuBar();
    private final Menu menu1 = new Menu(FILE);
    private final Menu menu2 = new Menu(EDIT);
    private final Menu menu3 = new Menu(HELP);

    // Riferimento alla classe main dell'applicazione.
    private MainApp mainApp;

    /**
     * 
     */
    public LayoutMenu() {
        this.rootMenu.getMenus().addAll(menu1, menu2, menu3);
        this.rootMenu.setPrefSize(ROOT_LAYOUT_WIDTH, MENU_HEIGHT);
        this.rootMenu.setMaxHeight(MENU_HEIGHT);
        this.rootMenu.setMinHeight(MENU_HEIGHT);
    }

    /**
     * Is called by the main application to give a reference back to itself.
     * 
     * @param mainApp reference to the main class itself
     */
    public void setMainApp(final MainApp mainApp) {
        this.mainApp = mainApp;
    }

    /**
     * @return the static field with the preferred height of the root layout.
     */
    public double getMenuHeight() {
        return MENU_HEIGHT;
    }

    /**
     * @return the static field with the preferred width of the root layout.
     */
    public double getLayoutWidth() {
        return ROOT_LAYOUT_WIDTH;
    }

    /**
     * A getter for the main object of this class.
     * 
     * @return the menu bar of the LIT application.
     */
    public MenuBar getRootMenu() {
        return this.rootMenu;
    }

}
