package oop.lit.controller.geometry;

import oop.lit.view.fundamentals.BoardElementView;

/**
 * This class allows to resize a GameElement.
 */
public interface Resize {

    /**
     * @param bev
     *      the BoardElementView to be resized.
     */
    void makeSourceResizable(BoardElementView bev);
}
