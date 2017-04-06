package oop.lit.controller;

import javafx.event.EventHandler;
import javafx.scene.input.DragEvent;
import javafx.scene.input.MouseEvent;
import oop.lit.view.BoardElementView;

/**
 * Definition of generic methods to generate EventHandler to allow drag and drop.
 */
public interface DragAndDropEventHandler {

    /**
     * Drag and drop active on source.
     * @param bev
     *      the BoardElementView that needs this specific EventHandler.
     * @return
     *      the specific EventHandler for the method setOnDragDetected.
     */
    EventHandler<MouseEvent> getOnDragDetected(BoardElementView bev);

    /**
     * Drag and drop ended on source.
     * @return
     *      the specific EventHandler for the method setOnDragDone.
     */
    EventHandler<DragEvent> getOnDragDone();

    /**
     * Drag and drop active on target.
     * @return
     *      the specific EventHandler for the method setOnDragOver (target).
     */
    EventHandler<DragEvent> getOnDragOver();

    /**
     * Drag and drop ended on target.
     * @return
     *      the specific EventHandler for the method setOnDragDropped.
     */
    EventHandler<DragEvent> getOnDragDropped();
}
