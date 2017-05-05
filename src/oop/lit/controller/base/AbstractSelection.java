package oop.lit.controller.base;

import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import oop.lit.view.fundamentals.BoardView;
import oop.lit.view.fundamentals.GameElementView;

/**
 * Definition of generic methods to generate EventHandler to allow most common types of selection.
 */
public abstract class AbstractSelection {

    /**
     * @param gev
     *      the GameElementView that you want to be selectable.
     */
    public void makeSourceSelectable(final GameElementView gev) {
        gev.setOnMouseClicked(getOnMouseClicked());
    }

    /**
     * @param bv
     *      the BoardView that you want to be suitable for selection.
     */
    public void makeTargetFitForSelection(final BoardView bv) {
        bv.setOnMouseClicked(getOnMouseClicked());
    }

    /**
     * @param s
     *      the Scene that you want to be suitable for multi-selection.
     */
    public void makeSceneFitForMultiSelection(final Scene s) {
        s.setOnKeyPressed(getOnKeyPressed());
        s.setOnKeyReleased(getOnKeyReleased());
    }

    /**
     * Allow to add an element if it's clicked, if the board is clicked then it deselects all
     * elements previously selected.
     * @return
     *      the specific EventHandler for the method setOnOnMouseClicked.
     */
    protected abstract EventHandler<MouseEvent> getOnMouseClicked();

    /**
     * Allow multi-selection if the key Ctrl is pressed, if an element is already selected when the
     * key is pressed and the user clicks on its then it's deselected.
     * @return
     *      the specific EventHandler for the method setOnKeyPressed.
     */
    protected abstract EventHandler<KeyEvent> getOnKeyPressed();

    /**
     * @return
     *      the specific EventHandler for the method setOnKeyReleased.
     */
    protected abstract EventHandler<KeyEvent> getOnKeyReleased();
}
