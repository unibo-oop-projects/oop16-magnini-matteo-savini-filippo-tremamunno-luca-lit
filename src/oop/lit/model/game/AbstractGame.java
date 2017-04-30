package oop.lit.model.game;

import oop.lit.model.groups.Board;
import oop.lit.model.groups.GroupViewer;

/**
 * Partial implementation of Game. Complete implementations need to define the getActions method.
 *
 * @param <B> the type of board
 * @param <P> the type of PlayerManager
 */
public abstract class AbstractGame<B extends Board<?>, P extends PlayerManager<?, ?>> implements Game<B, P> {
    private final B board;
    private final P playerManager;
    private final GroupViewer groupViewer = new GroupViewer();

    /**
     * @param board
     *      this game board
     * @param playerManager
     *      this game player manager
     */
    protected AbstractGame(final B board, final P playerManager) {
        this.board = board;
        this.playerManager = playerManager;
    }

    @Override
    public B getBoard() {
        return this.board;
    }

    @Override
    public P getPlayerManager() {
        return this.playerManager;
    }

    @Override
    public GroupViewer getGroupViewer() {
        return this.groupViewer;
    }
}
