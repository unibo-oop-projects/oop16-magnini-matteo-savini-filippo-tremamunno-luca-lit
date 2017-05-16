package oop.lit.view.controller;

import oop.lit.controller.Controller;
import oop.lit.model.GameModel;
import oop.lit.view.controller.drag_and_drop.AbstractDragAndDrop;
import oop.lit.view.controller.drag_and_drop.DragAndDropImpl;
import oop.lit.view.controller.resize.AbstractResize;
import oop.lit.view.controller.resize.ResizeImpl;
import oop.lit.view.controller.rotate.AbstractRotate;
import oop.lit.view.controller.rotate.RotateImpl;
import oop.lit.view.controller.selection_and_actions.AbstractSelectionAndActions;
import oop.lit.view.controller.selection_and_actions.SelectionAndActionsImpl;

/**
 * Implementation of ViewControllerManager.
 */
public class ViewControllerManagerImpl implements ViewControllerManager {

    private final SelectionAndActionsImpl selectionAndAction;
    private final DragAndDropImpl dragAndDrop;
    private final RotateImpl rotate;
    private final ResizeImpl resize;

    /**
     * Constructor.
     * 
     * @param controller
     *            Controller.
     * @param gm
     *            GameModel.
     */
    public ViewControllerManagerImpl(final Controller controller, final GameModel gm) {
        super();
        this.selectionAndAction = new SelectionAndActionsImpl(controller);
        this.dragAndDrop = new DragAndDropImpl(controller, gm);
        this.rotate = new RotateImpl(controller);
        this.resize = new ResizeImpl(controller);
    }

    @Override
    public AbstractSelectionAndActions getSelectionAndAction() {
        return this.selectionAndAction;
    }

    @Override
    public AbstractDragAndDrop getDragAndDrop() {
        return this.dragAndDrop;
    }

    @Override
    public AbstractRotate getRotate() {
        return this.rotate;
    }

    @Override
    public AbstractResize getResize() {
        return this.resize;
    }

}
