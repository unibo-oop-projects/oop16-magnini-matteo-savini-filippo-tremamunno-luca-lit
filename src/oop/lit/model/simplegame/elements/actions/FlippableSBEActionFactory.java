package oop.lit.model.simplegame.elements.actions;

import oop.lit.model.actions.AbstractAction;
import oop.lit.model.actions.Action;
import oop.lit.model.simplegame.SimpleBoard;
import oop.lit.model.simplegame.SimplePlayerManager;
import oop.lit.model.simplegame.elements.FlippableSBE;
import oop.lit.util.IllegalInputException;
import oop.lit.util.InputRequestsFactory;

/**
 * An action factory for a flippable basic board element.
 */
public class FlippableSBEActionFactory extends BasicSBEActionFactory {
    /**
     * @param irFactory
     *      the input request factory of the utilized view.
     * @param pManager
     *      this game player manager.
     * @param board
     *      this game board.
     */
    public FlippableSBEActionFactory(final InputRequestsFactory irFactory, final SimplePlayerManager pManager, final SimpleBoard board) {
        super(irFactory, pManager, board);
    }

    /**
     * Get a flip action for the provided element.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getFlipAction(final FlippableSBE element) {
        return new AbstractAction("Flip") {
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                element.flip();
            }
        };
    }
}
