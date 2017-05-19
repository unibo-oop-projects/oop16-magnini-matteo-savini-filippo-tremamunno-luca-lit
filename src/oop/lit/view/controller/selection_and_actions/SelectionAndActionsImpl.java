package oop.lit.view.controller.selection_and_actions;

import java.util.Optional;

import oop.lit.controller.Controller;
import oop.lit.view.GameElementView;
import oop.lit.view.SelectableElementGroupView;
import oop.lit.view.controller.Status;
import javafx.scene.input.MouseEvent;

/**
 * Completed implementation of all abstract methods.
 */
public class SelectionAndActionsImpl extends DefaultClicks {

    /**
     * @param controller
     *            Controller. * @param status Status.
     */
    public SelectionAndActionsImpl(final Controller controller, final Status status) {
        super(controller, status);
    }

    @Override
    protected void singleClickPerformed(final MouseEvent e, final GameElementView gev) {
        getController().getSelectionAndAction().editSelection(gev.getGameElementModel(),
                ((SelectableElementGroupView) gev.getGroup()).getGroupModel(), isKeepOldSelection());
    }

    @Override
    protected void doubleClickPerformed(final MouseEvent e, final GameElementView gev) {
        getController().getSelectionAndAction().performMainAction(gev.getGameElementModel());
    }

    @Override
    protected void rightClickPerformed(final MouseEvent e, final GameElementView gev) {
        getController().getSelectionAndAction().editSelectionAndShowAction(Optional.of(gev.getGameElementModel()),
                ((SelectableElementGroupView) gev.getGroup()).getGroupModel());
    }

}
