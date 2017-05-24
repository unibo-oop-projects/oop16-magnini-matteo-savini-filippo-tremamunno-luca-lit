/* 
 * This is the class Controller. 
 * Using this class the View can call all the other methods that it needs. They're implemented
 * in the rest of the classes inside this package.
 */
package oop.lit.controller;

import oop.lit.controller.base.SelectionAndAction;
import oop.lit.controller.base.SelectionAndActionImpl;
import oop.lit.controller.geometry.Transforms;
import oop.lit.controller.geometry.TransformsImpl;
import oop.lit.model.GameModel;
import oop.lit.view.View;

/**
 * The Controller receives from the View the user commands and it changes the Model.
 */
public class Controller {

    private final SelectionAndAction selectionAndAction;
    private final Transforms transforms;

    /**
     * Constructor for Controller.
     * @param gm
     *      needed to initialize the relative field.
     * @param view
     *      the view.
     */
    public Controller(final GameModel gm, final View view) {
        super();
        this.selectionAndAction = new SelectionAndActionImpl(gm, view, (gem, segm, keepOldSelection) -> {
            if (!segm.getSelected().contains(gem)) {
                if (keepOldSelection) {
                    segm.select(gem);
                } else {
                    segm.clearSelection();
                    segm.select(gem);
                }
            } else {
                if (keepOldSelection) {
                    segm.deselect(gem);
                }
            }
        }, (gem, segm, keepOldSelection) -> {
                segm.clearSelection();
                segm.select(gem);
        });
        this.transforms = new TransformsImpl(gm);
    }

    /**
     * @return
     *      a GeometryCreator.
     */
    public SelectionAndAction getSelectionAndAction() {
        return this.selectionAndAction;
    }

    /**
     * @return
     *      a BaseCreator.
     */
    public Transforms getTransforms() {
        return this.transforms;
    }
}