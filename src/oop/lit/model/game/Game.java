package oop.lit.model.game;

import java.util.List;

import oop.lit.model.actions.Action;
import oop.lit.model.groups.Board;
import oop.lit.model.groups.GroupViewer;

/**
 * Main model interface.
 *
 * @param <B> the type of board this game uses.
 * @param <P> the type of PlayerManager this game uses.
 */
public interface Game<B extends Board<?>, P extends PlayerManager<?, ?>> {
    /**
     * @return
     *      this game board.
     */
    B getBoard();

    /**
     * @return
     *      this game player manager.
     */
    P getPlayerManager();

    /**
     * @return
     *      this game group viewer.
     */
    GroupViewer getGroupViewer();

    /**
     * @return
     *      all action that can be performed on this game.
     */
    List<Action> getActions();
}