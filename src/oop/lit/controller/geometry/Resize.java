package oop.lit.controller.geometry;

import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import oop.lit.view.fundamentals.BoardElementView;

/**
 * This class allows to resize a GameElement.
 */
public abstract class Resize {

    /**
     * @param bev
     *      the BoardElementView to be resized.
     */
    public void makeSourceResizable(final BoardElementView bev) {
        bev.setOnMousePressed(getOnMousePressed(bev));
        bev.setOnMouseDragged(getOnMouseDragged());
        bev.setOnMouseMoved(getOnMouseMoved(bev));
        bev.setOnMouseReleased(getOnMouseReleased());
    }

    /**
     * Start.
     * @param bev
     *      the BoardElementView to be resized.
     * @return
     *      the specific EventHandler for the method setOnMousePressed.
     */
    protected abstract EventHandler<MouseEvent> getOnMousePressed(BoardElementView bev);

    /**
     * Main method when resize operation is performed.
     * @return
     *      the specific EventHandler for the method setOnMouseDragged.
     */
    protected abstract EventHandler<MouseEvent> getOnMouseDragged();

    /**
     * Cursor setter.
     * @param bev
     *      the BoardElementView to be resized.
     * @return
     *      the specific EventHandler for the method setOnMouseMoved.
     */
    protected abstract EventHandler<MouseEvent> getOnMouseMoved(BoardElementView bev);

    /**
     * End.
     * @return
     *      the specific EventHandler for the method setOnMouseReleased.
     */
    protected abstract EventHandler<MouseEvent> getOnMouseReleased();
}
