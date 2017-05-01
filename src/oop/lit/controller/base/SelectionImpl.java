package oop.lit.controller.base;

import oop.lit.model.GameModel;
import oop.lit.model.elements.GameElement;
import oop.lit.view.fundamentals.BoardView;
import oop.lit.view.fundamentals.GameElementView;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

/**
 * In this class ther're the methods that allow to have some EventHandler for selection operations.
 * These methods return a specific EventHandler to use as argument when a setOn* is called.
 */
public class SelectionImpl implements Selection {

    private final GameModel gm;
    private Boolean multiSelection = false;

    /**
     * Constructor of this class.
     * @param gm
     *      needed to allow to operate on Model.
     */
    protected SelectionImpl(final GameModel gm) {
        super();
        this.gm = gm;
    }

    @Override
    public void makeSourceSelectable(final GameElementView gev) {
        gev.setOnMouseClicked(getOnMouseClicked());
    }

    @Override
    public void makeTargetFitForSelection(final BoardView bv) {
        bv.setOnMouseClicked(getOnMouseClicked());
    }

    @Override
    public void makeSceneFitForMultiSelection(final Scene s) {
        s.setOnKeyPressed(getOnKeyPressed());
        s.setOnKeyReleased(getOnKeyReleased());
    }

    /*=================================================================================*/

    /*
     * Allow to add an element if it's clicked, if the board is clicked then it deselects all
     * elements previously selected.
     * @return
     *      the specific EventHandler for the method setOnOnMouseClicked.
     */
    private EventHandler<MouseEvent> getOnMouseClicked() {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                /* If the element isn't selectable */
                //DONE: non solo i BoardElement sono selezionabili, ma tutti i GameElement che si trovano in un selectableElementGroup.
                if (!(e.getSource() instanceof GameElement)) {
                    gm.getBoard().clearSelection();
                } else {
                    final GameElementView source = (GameElementView) e.getSource();

                    /* If the element is selectable but Crlt is not pressed */
                    if (!multiSelection) {
                        gm.getBoard().clearSelection();
                    }

                    /* In both case Ctrl is pressed or not:
                     * - deselect the element if it's already selected;
                     * - select the element if it's not selected.
                     */
                    if (gm.getBoard().getSelected().contains(source.getGameElementModel())) {
                        gm.getBoard().deselect(source.getGameElementModel());
                    } else {
                        gm.getBoard().select(source.getGameElementModel());
                    }
                }
                e.consume();
            }
        };
    }

    /*=================================================================================*/

    /*
     * Allow multi-selection if the key Ctrl is pressed, if an element is already selected when the
     * key is pressed and the user clicks on its then it's deselected.
     * @return
     *      the specific EventHandler for the method setOnKeyPressed.
     */
    private EventHandler<KeyEvent> getOnKeyPressed() {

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

    /*
     * @return
     *      the specific EventHandler for the method setOnKeyReleased.
     */
    private EventHandler<KeyEvent> getOnKeyReleased() {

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
