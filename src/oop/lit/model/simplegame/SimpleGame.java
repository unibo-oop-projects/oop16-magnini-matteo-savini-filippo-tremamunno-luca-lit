package oop.lit.model.simplegame;

import java.util.List;

import oop.lit.model.actions.Action;
import oop.lit.model.game.Game;
import oop.lit.model.groups.GroupViewer;

/**
 * Main class for a simple game.
 */
public class SimpleGame implements Game<SimpleBoard, SimplePlayerManager> {
    private final SimpleBoard board = new SimpleBoard();
    private final SimplePlayerManager pManager = new SimplePlayerManager();
    private final GroupViewer gViewer = new GroupViewer();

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
