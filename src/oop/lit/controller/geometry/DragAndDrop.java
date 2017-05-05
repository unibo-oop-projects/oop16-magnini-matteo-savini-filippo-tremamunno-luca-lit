package oop.lit.controller.geometry;

import javafx.event.EventHandler;
import javafx.scene.input.DragEvent;
import javafx.scene.input.MouseEvent;
import oop.lit.view.fundamentals.BoardElementView;
import oop.lit.view.fundamentals.BoardView;

/**
 * Definition of generic methods to generate EventHandler to allow drag and drop.
 */
public abstract class DragAndDrop {

    /**
     * @param bev
     *      the BoardElementView that you want to be draggable and droppable.
     */
    public void makeSourceDraggableAndDroppable(final BoardElementView bev) {
        bev.setOnDragDetected(getOnDragDetected(bev));
        bev.setOnDragDone(getOnDragDone(bev));
    }

    /**
     * @param bv
     *      the BoardView that you want to be suitable for drag and drop.
     */
    public void makeTargetFitDragAndDrop(final BoardView bv) {
        bv.setOnDragOver(getOnDragOver());
        bv.setOnDragDropped(getOnDragDropped());
    }

    /**
     * Drag and drop active on source.
     * @param bev
     *      the BoardElementView that needs this specific EventHandler.
     * @return
     *      the specific EventHandler for the method setOnDragDetected.
     */
    protected abstract EventHandler<MouseEvent> getOnDragDetected(BoardElementView bev);

    /**
     * @param bev
     *      the BoardElementView that needs this specific EventHandler.
     * @return
     *      the specific EventHandler for the method setOnDragDone.
     */
    protected abstract EventHandler<DragEvent> getOnDragDone(BoardElementView bev);

    /**
     * Drag and drop active on target.
     * @return
     *      the specific EventHandler for the method setOnDragOver (target).
     */
    protected abstract EventHandler<DragEvent> getOnDragOver();

    /**
     * Drag and drop ended on target.
     * @return
     *      the specific EventHandler for the method setOnDragDropped.
     */
    protected abstract EventHandler<DragEvent> getOnDragDropped();
}
