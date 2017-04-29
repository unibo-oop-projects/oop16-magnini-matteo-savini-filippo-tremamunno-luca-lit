package oop.lit.model.elements;

import java.util.List;
import java.util.Optional;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.model.actions.BEActionsManager;

/**
 * A BoardElement managing who can perform actions, move, scale and rotate the element through a BEActionsManager.
 * Subclasses should add actions to the ActionsManager.
 */
public abstract class PermissionsBoardElement extends AbstractBoardElement {
    private final BEActionsManager am = new BEActionsManager();
    /**
     * @param name
     *      the name of the element
     */
    public PermissionsBoardElement(final Optional<String> name) {
        super(name);
    }

    /**
     * @return
     *      this element ActionsManager
     */
    protected BEActionsManager getActionsManager() {
        return this.am;
    }

    @Override
    public boolean canMove(final Player playingPlayer, final List<Player> turnPlayers) {
        return this.am.canMove(playingPlayer, turnPlayers.contains(playingPlayer));
    }

    @Override
    public boolean canScale(final Player playingPlayer, final List<Player> turnPlayers) {
        return this.am.canScale(playingPlayer, turnPlayers.contains(playingPlayer));
    }

    @Override
    public boolean canRotate(final Player playingPlayer, final List<Player> turnPlayers) {
        return this.am.canRotate(playingPlayer, turnPlayers.contains(playingPlayer));
    }

    @Override
    public List<Action> getActions(final Player playingPlayer, final List<Player> turnPlayers) {
        return this.am.getActions(playingPlayer, turnPlayers.contains(playingPlayer));
    }
}
