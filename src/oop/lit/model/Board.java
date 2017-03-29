package oop.lit.model;

import java.util.List;

import oop.lit.util.Vector2D;

/**
 * The container of all board elements.
 */
public interface Board {
    /**
     * @param coord
     *      some coordinates
     * @return
     *      all elements at the given board coordinates.
     */
    List<BoardElement> getElementAt(Vector2D coord);

    /**
     * @return all elements on the board
     */
    List<BoardElement> getBoardElements();

    /**
     * Adds an element to selection.
     * @param element
     *      the element to be added.
     */
    void select(BoardElement element);

    /**
     * Removes all elements from selection.
     */
    void clearSelection();

    /**
     * @return all selected board elements
     */
    List<BoardElement> getSelected();
}
