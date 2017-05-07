package oop.lit.model.simplegame;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import oop.lit.model.Action;
import oop.lit.model.game.Game;
import oop.lit.model.groups.GroupViewer;
import oop.lit.model.simplegame.elements.actions.FlippableSBEActionFactory;
import oop.lit.model.simplegame.elements.actions.GroupSBEActionFactory;
import oop.lit.model.util.images.ImageLoader;

/**
 * Main class for a simple game.
 */
public class SimpleGame implements Game<SimpleBoard, SimplePlayerManager> {
    private final SimpleBoard board;
    private final SimplePlayerManager pManager;
    private final GroupViewer gViewer;
    private final List<Action> gmOnlyActions = new ArrayList<>();
    private final Action changePlayerAction;
    private final Action addPlayerAction;
    private final Action showHandAction;

    /**
     * 
     */
    public SimpleGame() {
        this.pManager = new SimplePlayerManager();
        this.gViewer = new GroupViewer();
        final FlippableSBEActionFactory flippableActionFactory = new FlippableSBEActionFactory(this.pManager);
        final GroupSBEActionFactory groupElementActionFactory = new GroupSBEActionFactory(this.pManager, this.gViewer);
        final GroupActionFactory groupActionFactory = new GroupActionFactory(flippableActionFactory, groupElementActionFactory);
        this.board = new SimpleBoard(groupActionFactory);

        final SimpleGameActionFactory actionFactory = new SimpleGameActionFactory(this.board, this.pManager, this.gViewer,
                flippableActionFactory, groupElementActionFactory, groupActionFactory, new ImageLoader());
        this.gmOnlyActions.add(actionFactory.getAddBasicElementAction());
        this.gmOnlyActions.add(actionFactory.getAddFlippableElementAction());
        this.gmOnlyActions.add(actionFactory.getAddGroupElementAction());
        this.gmOnlyActions.add(actionFactory.getRemovePlayerAction());
        this.gmOnlyActions.add(actionFactory.getLoadImageAction());
        this.gmOnlyActions.add(actionFactory.getSetTurnAction());
        this.showHandAction = actionFactory.getShowHandAction();
        this.changePlayerAction = actionFactory.getChangePlayerAction();
        this.addPlayerAction = actionFactory.getAddPlayerAction();
    }
    @Override
    public SimpleBoard getBoard() {
        return this.board;
    }

    @Override
    public SimplePlayerManager getPlayerManager() {
        return this.pManager;
    }

    @Override
    public GroupViewer getGroupViewer() {
        return gViewer;
    }

    @Override
    public List<Action> getActions() {
        List<Action> res;
        if (!pManager.getPlayingPlayer().isPresent()) {
            res = Arrays.asList(this.changePlayerAction, this.addPlayerAction);
        } else if (pManager.getPlayingPlayer().get().isGM()) {
            res = new ArrayList<>(this.gmOnlyActions);
            res.add(this.showHandAction);
        } else {
            res = Arrays.asList(this.changePlayerAction, this.showHandAction);
        }
        return res.stream().filter(Action::canBePerformed).collect(Collectors.toList());
    }
}
