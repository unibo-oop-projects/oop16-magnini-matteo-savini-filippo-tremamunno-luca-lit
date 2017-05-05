package oop.lit.controller.base;

import oop.lit.model.GameModel;

/**
 * The class allow to have singletons for any type of base operation.
 */
public class BaseCreator {

    /*
     * For the moment there is only one singleton, in future at list it would be also another one
     * to allow double click and/or right click.
     */
    private final AbstractSelection selection;

    /**
     * @param gm
     *      GameModel needed.
     */
    public BaseCreator(final GameModel gm) {
        super();
        this.selection = new SelectionImpl(gm);
    }

    /**
     * @return the selection
     */
    public final AbstractSelection getSelection() {
        return selection;
    }

}
