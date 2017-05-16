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
import oop.lit.util.InputRequestsFactory;

/**
 * An implementation for SelectionAndAction.
 */
public class SelectionAndActionImpl implements SelectionAndAction {

    private final GameModel gm;
    private final InputRequestsFactory inputRequestFactory;

    /**
     * Constructor.
     * 
     * @param gm
     *            GameModel.
     * @param inputRequestFactory
     *            InputRequestsFactory.
     */
    public SelectionAndActionImpl(final GameModel gm, final InputRequestsFactory inputRequestFactory) {
        super();
        this.gm = gm;
        this.inputRequestFactory = inputRequestFactory;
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
    public List<Action> editSelectionAndShowAction(final Optional<GameElementModel> gem,
            final SelectableElementGroupModel segm) {
        if (gm.getPlayingPlayer().isPresent()) {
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
            final List<InputRequest<?>> actionRequests = action.getRequests(inputRequestFactory);
            if (actionRequests.isEmpty()) {
                // Azione che non ha bisogno di input
                try {
                    action.perform();
                } catch (IllegalInputException e) {
                    System.out.println("this.displayError(UNEXPECTED_ERROR)");
                }
            } else {
                boolean repeatDueError = false;
                boolean repeatDueExit = false;
                do {
                    repeatDueExit = false;
                    System.out.println("repeatDueExit = !showRequest(actionRequest)");
                    try {
                        action.perform();
                        repeatDueError = false;
                    } catch (IllegalInputException e) {
                        System.out.println("displayError(e.getMessage())");
                        repeatDueError = true;
                    }
                } while (repeatDueError || repeatDueExit);
            }
        } catch (IllegalStateException e) {
            System.out.println("displayError(e.getMessage())");
        }
    }

}
