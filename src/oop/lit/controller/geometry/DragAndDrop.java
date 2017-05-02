package oop.lit.controller.geometry;

import oop.lit.view.fundamentals.BoardElementView;
import oop.lit.view.fundamentals.BoardView;

/**
 * Definition of generic methods to generate EventHandler to allow drag and drop.
 */
public interface DragAndDrop {

    /**
     * @param bev
     *      the BoardElementView that you want to be draggable and droppable.
     */
    void makeSourceDraggableAndDroppable(BoardElementView bev);

    /**
     * @param bv
     *      the BoardView that you want to be suitable for drag and drop.
     */
    void makeTargetFitDragAndDrop(BoardView bv);

}
