package oop.lit.model;

import java.util.List;

import oop.lit.util.Vector2D;

/**
 * The container of all board elements.
 */
public interface Board extends SelectableElementGroup<BoardElement> {
    /**
     * @param coord
     *      some coordinates
     * @return
     *      all elements at the given board coordinates.
     */
    List<BoardElement> getElementAt(Vector2D coord);

    /**
     * Moves selected elements.
     * @param delta
     *      how much the elements will be moved
     *
     * @throws IllegalStateException
     *      if no elements are selected
     */
    void moveSelected(Vector2D delta);

    /**
     * Scales selected elements around their center.
     * @param scalar
     *      must be greater than 0; a value representing how the elements size will change.
     * @throws IllegalArgumentException
     *      if the scalar isn't greater than 0.
     */
    void scaleSelected(double scalar);
    //TODO fornire più opzioni per scale e rotate per scegliere il centro?
    /**
     * Rotates selected elements around their center.
     * @param angle
     *      the angle of rotation in radians. Positive value for counterclockwise rotation.
     */
    void rotateSelected(double angle);
}
