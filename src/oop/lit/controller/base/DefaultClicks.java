package oop.lit.controller.base;

import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import oop.lit.model.GameModel;

/**
 * In this class ther're the methods that allow to have some EventHandler for selection operations.
 * These methods return a specific EventHandler to use as argument when a setOn* is called.
 */
public abstract class DefaultClicks extends AbstractSelection {

    private final GameModel gm;
    private Boolean multiSelection = false;

    /**
     * Constructor of this class.
     * @param gm
     *      needed to allow to operate on Model.
     */
    protected DefaultClicks(final GameModel gm) {
        super();
        this.gm = gm;
    }

    /*=================================================================================*/

    /**
     * @return the gm
     */
    protected final GameModel getGm() {
        return gm;
    }

    /**
     * @return the multiSelection
     */
    protected final Boolean getMultiSelection() {
        return multiSelection;
    }

    /*=================================================================================*/

    @Override
    protected EventHandler<MouseEvent> getOnMouseClicked() {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                if (e.getButton().equals(MouseButton.PRIMARY)) {
                    if (e.getClickCount() == 1) {
                        singleClickPerformed(e);
                    }
                    if (e.getClickCount() == 2) {
                        doubleClickPerformed(e);
                    }
                }
                if (e.getButton().equals(MouseButton.SECONDARY)) {
                    rightClickPerformed(e);
                }
                e.consume();
            }
        };
    }

    /*=================================================================================*/

    @Override
    protected EventHandler<KeyEvent> getOnKeyPressed() {

        return new EventHandler<KeyEvent>() {

            @Override
            public void handle(final KeyEvent e) {
                if (e.getCode().equals(KeyCode.CONTROL)) {
                    multiSelection = true;
                }
                e.consume();
            }
        };
    }

    /*=================================================================================*/

    @Override
    protected EventHandler<KeyEvent> getOnKeyReleased() {

        return new EventHandler<KeyEvent>() {

            @Override
            public void handle(final KeyEvent e) {
                if (e.getCode().equals(KeyCode.CONTROL)) {
                    multiSelection = false;
                }
                e.consume();
            }
        };
    }

    /*=================================================================================*/

    /**
     * A specific Event Handler when a single click is performed.
     * @param e
     *      the relative MouseEvent.
     */
    protected abstract void singleClickPerformed(MouseEvent e);

    /**
     * A specific Event Handler when a double click is performed.
     * @param e
     *      the relative MouseEvent.
     */
    protected abstract void doubleClickPerformed(MouseEvent e);

    /**
     * A specific Event Handler when a right click is performed.
     * @param e
     *      the relative MouseEvent.
     */
    protected abstract void rightClickPerformed(MouseEvent e);
}
