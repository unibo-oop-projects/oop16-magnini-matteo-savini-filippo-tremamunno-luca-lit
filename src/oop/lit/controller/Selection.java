package oop.lit.controller;

import javafx.scene.Scene;
import oop.lit.view.GameElementView;

/**
 * Definition of generic methods to generate EventHandler to allow most common types of selection.
 */
public interface Selection {

    /**
     * @param gev
     *      the GameElementView that you want to be selectable.
     */
    void makeSourceSelectable(GameElementView gev);

    /**
     * @param s
     *      the Scene that you want to be suitable for multi-selection.
     */
    void makeSceneFitForMultiSelection(Scene s);
}
