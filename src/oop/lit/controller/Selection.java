package oop.lit.controller;

import javafx.scene.Scene;
import oop.lit.view.BoardElementView;

/**
 * Definition of generic methods to generate EventHandler to allow most common types of selection.
 */
public interface Selection {

    /**
     * @param bev
     *      the BoardElementView that you want to be selectable.
     */
    void makeSourceSelectable(BoardElementView bev);

    /**
     * @param s
     *      the Scene that you want to be suitable for multi-selection.
     */
    void makeSceneFitForMultiSelection(Scene s);
}
