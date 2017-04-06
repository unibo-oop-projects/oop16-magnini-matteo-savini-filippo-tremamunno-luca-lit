package oop.lit.controller;

import javafx.event.EventHandler;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

/**
 * Definition of generic methods to generate EventHandler to allow most common types of selection.
 */
public interface SelectionEventHandler {

    /**
     * @return
     *      the specific EventHandler for the method setOnOnMouseClicked.
     */
    EventHandler<MouseEvent> getOnMouseClicked();

    /**
     * @return
     *      the specific EventHandler for the method setOnKeyPressed.
     */
    EventHandler<KeyEvent> getOnKeyPressed();

    /**
     * @return
     *      the specific EventHandler for the method setOnKeyReleased.
     */
    EventHandler<KeyEvent> getOnKeyReleased();

    /**
     * Generate a rectangle for selecting multiple targets inside its area.
     * @return
     *      the specific EventHandler for the method setOnMousePressed.
     */
    /* TODO */
    /*EventHandler<MouseEvent> getOnMousePressed();*/

    /**
     * The rectangle follows the mouse.
     * @return
     *      the specific EventHandler for the method setOnMouseDragged.
     */
    /* TODO */
    /*EventHandler<MouseEvent> getOnMouseDragged();*/

    /**
     * At the end all the elements inside the drawn area are selected.
     * @return
     *      the specific EventHandler for the method setOnMouseReleased.
     */
    /* TODO */
    /*EventHandler<MouseEvent> getOnMouseReleased();*/
}
