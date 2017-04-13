package oop.lit.controller;

import oop.lit.model.GameModel;
import oop.lit.view.BoardElementView;
import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

/**
 * In this class ther're the methods that allow to have some EventHandler for selection operations.
 * These methods return a specific EventHandler to use as argument when a setOn* is called.
 */
public class SelectionEventHandlerImpl implements SelectionEventHandler {

    private final GameModel gm;
    private Boolean multiSelection = false;

    /**
     * Constructor of this class.
     * @param gm
     *      needed to allow to operate on Model.
     */
    protected SelectionEventHandlerImpl(final GameModel gm) {
        super();
        this.gm = gm;
    }

    /*=================================================================================*/

    /**
     * Allow to add an element if it's clicked, if the board is clicked then it deselects all
     * elements previously selected.
     */
    @Override
    public EventHandler<MouseEvent> getOnMouseClicked() {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                /* If the element isn't selectable */
                //TODO: non solo i BoardElement sono selezionabili, ma tutti i GameElement che si trovano in un selectableElementGroup.
                if (!e.getSource().getClass().equals(BoardElementView.class)) {
                    gm.getBoard().clearSelection();
                } else {
                    final BoardElementView source = (BoardElementView) e.getSource();

                    /* If the element is selectable but Crlt is not pressed */
                    if (!multiSelection) {
                        gm.getBoard().clearSelection();
                    }

                    /* In both case Ctrl is pressed or not:
                     * - deselect the element if it's already selected;
                     * - select the element if it's not selected.
                     */
                    if (gm.getBoard().getSelected().contains(source.getBoardElement())) {
                        gm.getBoard().deselect(source.getBoardElement());
                    } else {
                        gm.getBoard().select(source.getBoardElement());
                    }
                }
                e.consume();
            }
        };
    }

    /*=================================================================================*/

    /**
     * Allow multi-selection if the key Ctrl is pressed, if an element is already selected when the
     * key is pressed and the user clicks on its then it's deselected.
     */
    @Override
    public EventHandler<KeyEvent> getOnKeyPressed() {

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
    public EventHandler<KeyEvent> getOnKeyReleased() {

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
}
