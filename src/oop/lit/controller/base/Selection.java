package oop.lit.controller.base;

import javafx.scene.Scene;
import oop.lit.view.fundamentals.BoardView;
import oop.lit.view.fundamentals.GameElementView;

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
     * @param bv
     *      the BoardView that you want to be suitable for selection.
     */
    void makeTargetFitForSelection(BoardView bv);

    /**
     * @param s
     *      the Scene that you want to be suitable for multi-selection.
     */
    void makeSceneFitForMultiSelection(Scene s);
}
