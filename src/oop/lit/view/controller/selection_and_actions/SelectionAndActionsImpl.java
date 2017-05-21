package oop.lit.view.controller.selection_and_actions;

import java.util.List;
import java.util.Optional;
import oop.lit.controller.Controller;
import oop.lit.model.Action;
import oop.lit.view.GameElementView;
import oop.lit.view.SelectableElementGroupView;
import oop.lit.view.controller.Status;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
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
        final List<Action> actions = getController().getSelectionAndAction().editSelectionAndGetAction(
                Optional.of(gev.getGameElementModel()), ((SelectableElementGroupView) gev.getGroup()).getGroupModel());
        if (!actions.isEmpty()) {
            final ContextMenu contextMenu = new ContextMenu();
            for (final Action action : actions) {
                final MenuItem item = new MenuItem(action.getLabel());
                item.setOnAction(new EventHandler<ActionEvent>() {

                    @Override
                    public void handle(final ActionEvent e1) {
                        if (action.canBePerformed()) {
                            getController().getSelectionAndAction().performAction(action);
                        }
                        getBoardView().setContextMenu(null);
                        System.out.println("COMANDO: " + action.getLabel());
                    }
                });
                contextMenu.getItems().add(item);
                if (!action.canBePerformed()) {
                    item.setDisable(true);
                }
            }
            contextMenu.setX(e.getSceneX());
            contextMenu.setY(e.getSceneY());
            getBoardView().setContextMenu(contextMenu);
        }
    }

}
