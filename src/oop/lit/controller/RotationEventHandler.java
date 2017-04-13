package oop.lit.controller;

import oop.lit.view.BoardElementView;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;

/**
 * Definition of generic methods to generate EventHandler to allow rotation.
 */
public interface RotationEventHandler {

    /**
     * Keep the starting point of the action.
     * @return
     *      the specific EventHandler for the method setOnMousePressed.
     */
    EventHandler<MouseEvent> getOnMousePressed();

    /**
     * Communicate to model that a rotation has been performed.
     * @param bev
     *      the BoardElementView to be rotated.
     * @return
     *      the specific EventHandler for the method setOnMousepressed.
     */
    EventHandler<MouseEvent> getOnMouseReleased(BoardElementView bev);

    /**
     * Activate the rotation on the object that appears when its relative element is selected.
     * @param bev
     *      the BoardElementView to be rotated.
     * @return
     *      the specific EventHandler for the method setOnMouseDragged.
     */
    EventHandler<MouseEvent> getOnMouseDragged(BoardElementView bev);
}
