package oop.lit.model.simplegame;

import java.util.List;

import oop.lit.model.actions.Action;
import oop.lit.model.game.Game;
import oop.lit.model.groups.GroupViewer;
import oop.lit.model.simplegame.elements.actions.FlippableSBEActionFactory;
import oop.lit.model.simplegame.elements.actions.GroupSBEActionFactory;

/**
 * Main class for a simple game.
 */
public class SimpleGame implements Game<SimpleBoard, SimplePlayerManager> {
    private final SimpleBoard board;
    private final SimplePlayerManager pManager;
    private final GroupViewer gViewer;
    private final FlippableSBEActionFactory flippableActionFactory;
    private final GroupSBEActionFactory groupElementActionFactory;
    private final GroupActionFactory groupActionFactory;

    /**
     * 
     */
    public SimpleGame() {
        this.pManager = new SimplePlayerManager();
        this.gViewer = new GroupViewer();
        this.flippableActionFactory = new FlippableSBEActionFactory(this.pManager);
        this.groupElementActionFactory = new GroupSBEActionFactory(this.pManager, this.gViewer);
        this.groupActionFactory = new GroupActionFactory(this.flippableActionFactory, this.groupElementActionFactory);
        this.board = new SimpleBoard(this.groupActionFactory);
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
        // TODO Auto-generated method stub
        return null;
    }

}
