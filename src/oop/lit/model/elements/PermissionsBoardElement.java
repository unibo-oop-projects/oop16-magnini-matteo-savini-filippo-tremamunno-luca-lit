package oop.lit.model.elements;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.model.util.permission.BEActionsManager;
import oop.lit.util.Vector2D;

/**
 * A BoardElement managing who can perform actions, move, scale and rotate the element through a BEActionsManager.
 * Subclasses should add actions to the ActionsManager.
 */
public abstract class PermissionsBoardElement extends AbstractBoardElement {
    private final BEActionsManager am = new BEActionsManager();

    /**
     * @param name
     *      the name of this element.
     * @param initialPosition
     *      the initial position of this board element. If the optional is empty a default value will be used.
     * @param initialSize
     *      the initial size of this board element. If the optional is empty a default value will be used.
     * @param initialRotation
     *      the initial rotation of this board element. If the optional is empty a default value will be used.
     */
    protected PermissionsBoardElement(final Optional<String> name, final Optional<Vector2D> initialPosition,
            final Optional<Vector2D> initialSize, final Optional<Double> initialRotation) {
        super(name, initialPosition, initialSize, initialRotation);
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
        return this.am.getActions(playingPlayer, turnPlayers.contains(playingPlayer)).stream()
                .filter(Action::canBePerformed).collect(Collectors.toList());
    }
}
