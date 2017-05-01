package oop.lit.controller.geometry;

import oop.lit.view.fundamentals.BoardElementView;

/**
 * Definition of generic methods to generate EventHandler to allow rotation.
 */
public interface Rotation {

    /**
     * @param bev
     *      the BoardElementView that you want to be rotatable.
     */
    void makeSourceRotatable(BoardElementView bev);
}
