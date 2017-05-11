package oop.lit.model.simplegame.elements.actions;

import java.util.Arrays;
import java.util.Collection;

import oop.lit.model.Action;
import oop.lit.model.actions.AbstractAction;
import oop.lit.model.simplegame.SimplePlayerManager;
import oop.lit.model.simplegame.elements.FlippableSBE;
import oop.lit.util.IllegalInputException;

/**
 * A BasicSBEActionFactory, providing action factory methods for a FlippableSBE also.
 */
public class FlippableSBEActionFactory extends BasicSBEActionFactory {
    /**
     * 
     */
    private static final long serialVersionUID = -8273662211664588181L;
    /**
     * @param pManager
     *      this game player manager.
     */
    public FlippableSBEActionFactory(final SimplePlayerManager pManager) {
        super(pManager);
    }

    /**
     * Get a flip action for the provided element.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getFlipAction(final FlippableSBE element) {
        return this.getFlipAction(Arrays.asList(element));
    }
    /**
     * Get a flip action for the provided elements.
     * @param elements
     *      a collection of elements.
     * @return
     *      the action.
     */
    public Action getFlipAction(final Collection<FlippableSBE> elements) {
        return new AbstractAction("Flip") {
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                elements.forEach(FlippableSBE::flip);
            }
        };
    }
}
