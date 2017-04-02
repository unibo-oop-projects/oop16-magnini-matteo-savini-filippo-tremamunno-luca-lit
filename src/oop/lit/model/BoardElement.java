package oop.lit.model;

import oop.lit.util.Observable;
import oop.lit.util.Vector2D;

/**
 *  A game element on the board.
 */
public interface BoardElement extends GameElement, Observable {
    /**
     * @return
     *      name of the element
     */
    String getName();

    /**
     * Moves the element.
     * Should notify Observers.
     *
     * @param delta
     *      how much the element will be moved
     */
    void move(Vector2D delta);

    /**
     * Scales the element around its center.
     * Should notify Observers.
     *
     * @param scalar
     *      must be greater than 0; a value representing how the element size will change. For example if it is 2 the element size will double, if it is 0.5 it will halves.
     * @throws IllegalArgumentException
     *      if the scalar isn't greater than 0.
     */
    void scale(double scalar);

    /**
     * Rotates the element around its center.
     * Should notify Observers.
     *
     * @param angle
     *      the angle of rotation in radians. Positive value for counterclockwise rotation.
     */
    void rotate(double angle);

    /**
     * @return  the position of the element
     */
    Vector2D getPosition();

    /**
     * @return  the size of the element
     */
    Vector2D getSize();

    /**
     * @return  the rotation of the element in radians
     */
    Double getRotation();
}
