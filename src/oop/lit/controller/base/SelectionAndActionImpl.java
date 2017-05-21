package oop.lit.controller.base;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import oop.lit.model.Action;
import oop.lit.model.GameElementModel;
import oop.lit.model.GameModel;
import oop.lit.model.SelectableElementGroupModel;
import oop.lit.util.IllegalInputException;
import oop.lit.util.InputRequest;
import oop.lit.view.View;

/**
 * An implementation for SelectionAndAction.
 */
public class SelectionAndActionImpl implements SelectionAndAction {
    private static final String UNEXPECTED_ERROR = "An unexpected error has occured while trying to perform provided action";
    private static final String ACTION_NOT_PERFORMABLE = "This action can't be performed right now";

    private final GameModel gm;
    private final View view;

    /**
     * Constructor.
     * 
     * @param gm
     *            GameModel.
     * @param view
     *            the view.
     */
    public SelectionAndActionImpl(final GameModel gm, final View view) {
        super();
        this.gm = gm;
        this.view = view;
    }

    @Override
    public void clearSelection(final SelectableElementGroupModel segm) {
        segm.clearSelection();
    }

    @Override
    public void forceClearSelection() {
        gm.getBoard().clearSelection();
    }

    @Override
    public void editSelection(final GameElementModel gem, final SelectableElementGroupModel segm,
            final boolean keepOldSelection) {
        if (gm.getPlayingPlayer().isPresent()) {
            if (!segm.getSelected().contains(gem)) {
                if (keepOldSelection) {
                    segm.select(gem);
                } else {
                    clearSelection(segm);
                    segm.select(gem);
                }
            } else {
                if (keepOldSelection) {
                    segm.deselect(gem);
                }
            }
        }
    }

    @Override
    public List<Action> editSelectionAndGetAction(final Optional<GameElementModel> gem,
            final SelectableElementGroupModel segm) {
        if (gm.getPlayingPlayer().isPresent()) {
            //TODO si stanno mischiando board e il SelectableElementGroup; ci sono segm che hanno azioni che non hanno board.
            // forse il gm.getBoard dovrebbe essere semplicemente segm?
            if (gem.isPresent() && !gm.getBoard().getSelected().contains(gem.get())) {
                clearSelection(segm);
                segm.select(gem.get());
            }
            return segm.getSelectedActions(gm.getPlayingPlayer().get(), gm.getActivePlayers());
        }
        return Collections.emptyList();
    }

    @Override
    public void performMainAction(final GameElementModel gem) {
        if (gm.getPlayingPlayer().isPresent()
                && gem.getMainAction(gm.getPlayingPlayer().get(), gm.getPlayers()).isPresent()
                && gem.getMainAction(gm.getPlayingPlayer().get(), gm.getPlayers()).get().canBePerformed()) {
            performAction(gem.getMainAction(gm.getPlayingPlayer().get(), gm.getPlayers()).get());
        }
    }

    @Override
    public void performAction(final Action action) {
        try {
            final List<InputRequest<?>> actionRequests = action.getRequests(this.view.getIRFactory());
            if (actionRequests.isEmpty()) {
                // Azione che non ha bisogno di input
                try {
                    action.perform();
                } catch (IllegalInputException e) {
                    this.view.displayError(UNEXPECTED_ERROR);
                }
            } else {
                boolean actionPerformed = false;
                boolean playerConfirmed;
                do {
                    playerConfirmed = this.view.askInput(actionRequests);
                    if (playerConfirmed) {
                        try {
                            action.perform();
                            actionPerformed = true;
                        } catch (IllegalInputException e) {
                            this.view.displayError(e.getMessage());
                        }
                    }
                } while (playerConfirmed && !actionPerformed);
            }
        } catch (IllegalStateException e) {
            this.view.displayError(ACTION_NOT_PERFORMABLE);
        }
    }

}
