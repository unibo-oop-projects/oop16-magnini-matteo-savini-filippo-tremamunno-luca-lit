package oop.lit.controller;

import oop.lit.view.BoardElementView;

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
