package oop.lit.view.controller.selection_and_actions;

import oop.lit.controller.Controller;
import oop.lit.view.BoardView;
import oop.lit.view.GameElementView;
import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

/**
 * Partial implementation of clicks.
 */
public abstract class DefaultClicks extends AbstractSelectionAndActions {

    private boolean keepOldSelection;
    private final Controller controller;

    /**
     * @param controller
     *            Controller.
     */
    protected DefaultClicks(final Controller controller) {
        super();
        this.controller = controller;
    }

    /**
     * @return the keepOldSelection
     */
    protected final boolean isKeepOldSelection() {
        return keepOldSelection;
    }

    /**
     * @param keepOldSelection
     *            the keepOldSelection to set
     */
    protected final void setKeepOldSelection(final boolean keepOldSelection) {
        this.keepOldSelection = keepOldSelection;
    }

    /**
     * @return the controller
     */
    protected final Controller getController() {
        return controller;
    }

    @Override
    protected EventHandler<MouseEvent> getOnMouseClickedSource(final GameElementView gev) {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                if (e.getButton().equals(MouseButton.PRIMARY)) {
                    if (e.getClickCount() == 1) {
                        singleClickPerformed(e, gev);
                    }
                    if (e.getClickCount() == 2) {
                        doubleClickPerformed(e, gev);
                    }
                }
                if (e.getButton().equals(MouseButton.SECONDARY)) {
                    rightClickPerformed(e, gev);
                }
                e.consume();
            }
        };
    }

    @Override
    protected EventHandler<MouseEvent> getOnMouseClickedBoard() {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                if (e.getSource() instanceof BoardView) {
                    controller.getSelectionAndAction().forceClearSelection();
                }
                e.consume();
            }
        };
    }

    @Override
    protected EventHandler<KeyEvent> getOnKeyPressed() {
        return new EventHandler<KeyEvent>() {

            @Override
            public void handle(final KeyEvent e) {
                if (e.getCode().equals(KeyCode.CONTROL)) {
                    keepOldSelection = true;
                }
                e.consume();
            }
        };
    }

    @Override
    protected EventHandler<KeyEvent> getOnKeyReleased() {
        return new EventHandler<KeyEvent>() {

            @Override
            public void handle(final KeyEvent e) {
                if (e.getCode().equals(KeyCode.CONTROL)) {
                    keepOldSelection = false;
                }
                e.consume();
            }
        };
    }

    /**
     * A specific Event Handler when a single click is performed.
     * 
     * @param e
     *            the relative MouseEvent.
     * @param gev
     *            GameElementView
     */
    protected abstract void singleClickPerformed(MouseEvent e, GameElementView gev);

    /**
     * A specific Event Handler when a double click is performed.
     * 
     * @param e
     *            the relative MouseEvent.
     * @param gev
     *            GameElementView
     */
    protected abstract void doubleClickPerformed(MouseEvent e, GameElementView gev);

    /**
     * A specific Event Handler when a right click is performed.
     * 
     * @param e
     *            the relative MouseEvent.
     * @param gev
     *            GameElementView
     */
    protected abstract void rightClickPerformed(MouseEvent e, GameElementView gev);
}
