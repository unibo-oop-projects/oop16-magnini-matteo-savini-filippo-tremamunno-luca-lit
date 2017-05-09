package oop.lit.model.elements;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import oop.lit.model.Action;
import oop.lit.model.Player;
import oop.lit.model.util.permission.ActionsManager;
import oop.lit.model.util.permission.PermissionHolder;
import oop.lit.util.Vector2D;

/**
 * A BoardElement managing who can perform actions, move, scale and rotate the element through a BEActionsManager.
 * Subclasses should add actions to the ActionsManager.
 * Permission information about actions are not serialized.
 */
public abstract class PermissionsBoardElement extends AbstractBoardElement {
    /**
     * 
     */
    private static final long serialVersionUID = 8062532569753463527L;
    private transient ActionsManager am = new ActionsManager();
    private final PermissionHolder movePermission = new PermissionHolder("Can move");
    private final PermissionHolder scalePermission = new PermissionHolder("Can scale");
    private final PermissionHolder rotatePermission = new PermissionHolder("Can rotate");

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
        this.am.addPermission(movePermission);
        this.am.addPermission(scalePermission);
        this.am.addPermission(rotatePermission);
    }

    /**
     * @return
     *      this element ActionsManager
     */
    protected ActionsManager getActionsManager() {
        return this.am;
    }

    @Override
    public boolean canMove(final Player playingPlayer, final List<Player> turnPlayers) {
        return this.movePermission.canPlayerDo(playingPlayer, turnPlayers.contains(playingPlayer));
    }

    @Override
    public boolean canScale(final Player playingPlayer, final List<Player> turnPlayers) {
        return this.scalePermission.canPlayerDo(playingPlayer, turnPlayers.contains(playingPlayer));
    }

    @Override
    public boolean canRotate(final Player playingPlayer, final List<Player> turnPlayers) {
        return this.rotatePermission.canPlayerDo(playingPlayer, turnPlayers.contains(playingPlayer));
    }

    @Override
    public List<Action> getActions(final Player playingPlayer, final List<Player> turnPlayers) {
        return this.am.getActions(playingPlayer, turnPlayers.contains(playingPlayer)).stream()
                .filter(Action::canBePerformed).collect(Collectors.toList());
    }

    private void readObject(final ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        this.am = new ActionsManager();
        this.am.addPermission(movePermission);
        this.am.addPermission(scalePermission);
        this.am.addPermission(rotatePermission);
    }
}
