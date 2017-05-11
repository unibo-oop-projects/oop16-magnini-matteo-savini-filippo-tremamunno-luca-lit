package oop.lit.model.simplegame.elements;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import oop.lit.model.Action;
import oop.lit.model.Player;
import oop.lit.model.elements.PermissionsBoardElement;
import oop.lit.model.simplegame.SimplePlayer;
import oop.lit.model.simplegame.elements.actions.SBEActionFactory;
import oop.lit.model.util.images.WrappedImage;
import oop.lit.model.util.permission.PermissionHolder;
import oop.lit.util.Vector2D;

/**
 * A boardElement using as image one provided by the constructor.
 */
public abstract class AbstractSBE extends PermissionsBoardElement implements SimpleBoardElement {
    /**
     * 
     */
    private static final long serialVersionUID = 5947088387805916879L; 
    private final SBEActionFactory actionFactory;
    private final WrappedImage image;
    private final PermissionHolder removePermission = new PermissionHolder("Remove");
    private final List<PermissionHolder> managerActionsPermission = new ArrayList<>();
    private transient int managerActionsPermissionCounter;
    private transient boolean restored = true;
    private transient List<Action> noManagerActions = new ArrayList<>();
    private transient Map<Action, GroupActionTypes> actionTypes = new HashMap<>();

    /**
     * @param name
     *      the name of this element.
     * @param initialPosition
     *      the initial position of this board element. If the optional is empty a default value will be used.
     * @param initialSize
     *      the initial size of this board element. If the optional is empty a default value will be used.
     * @param initialRotation
     *      the initial rotation of this board element. If the optional is empty a default value will be used.
     * @param actionFactory
     *      an actionFactory for a SimpleBoardElement
     * @param image
     *      the image to be used to show this element. If the optional is empty a default image will be shown (chosen by the view).
     */
    protected AbstractSBE(final Optional<String> name, final Optional<Vector2D> initialPosition,
            final Optional<Vector2D> initialSize, final Optional<Double> initialRotation,
            final SBEActionFactory actionFactory, final Optional<WrappedImage> image) {
        super(name, initialPosition, initialSize, initialRotation);
        Objects.requireNonNull(image);
        Objects.requireNonNull(actionFactory);
        this.actionFactory = actionFactory;
        this.image = image.orElse(null);
        this.getActionsManager().addPermission(this.removePermission);
    }

    @Override
    public Optional<BufferedImage> getImage() {
        if (this.image != null) {
            return Optional.of(this.image.get());
        }
        return Optional.empty();
    }

    @Override
    public Set<GroupActionTypes> getPossibleGroupActionsTypes(final Player playingPlayer, final List<Player> turnPlayers) {
        final Set<GroupActionTypes> res = this.getActions(playingPlayer, turnPlayers).stream()
                .filter(this.actionTypes::containsKey).map(this.actionTypes::get).collect(Collectors.toSet());
        if ((this.removePermission.canPlayerDo(playingPlayer, turnPlayers.contains(playingPlayer)))
                || SimplePlayer.isPlayerGM(playingPlayer)) {
            res.add(GroupActionTypes.REMOVE);
        }
        return res;
    }

    @Override
    public List<Action> getActions(final Player playingPlayer, final List<Player> turnPlayers) {
        final List<Action> res = this.noManagerActions.stream().filter(Action::canBePerformed).collect(Collectors.toList());
        if (playingPlayer instanceof SimplePlayer && ((SimplePlayer) playingPlayer).isGM()) {
            res.addAll(actionFactory.getPermissionEditActions(this.getActionsManager()));
            res.addAll(this.getActionsManager().getAllActions().stream().filter(Action::canBePerformed)
                    .collect(Collectors.toList()));
        } else {
            res.addAll(super.getActions(playingPlayer, turnPlayers));
        }
        return res;
    }

    /**
     * Adds actions that any player, regardless of permission, will be able to do.
     * @param actions
     *      the actions to be added.
     */
    protected void addActions(final List<Action> actions) {
        this.noManagerActions.addAll(actions);
    }

    /**
     * Associate the provided action with the provided type.
     * The association will be used for the "getPossibleGroupActionsTypes" method.
     * @param action
     *      an action.
     * @param type
     *      the provided action type.
     */
    protected void addActionType(final Action action, final GroupActionTypes type) {
        this.actionTypes.put(action, type);
    }

    /**
     * Adds the provided actions to the ActionsManager.
     * During serialization PermissionHolder of actions added through this method will be serialized.
     * @param actions
     *      a list of actions.
     */
    protected void addActionsToManager(final List<Action> actions) {
        actions.stream().forEach(action -> {
            this.getActionsManager().addAction(action);
            this.managerActionsPermission.add(this.getActionsManager().getActionPermissionHolder(action));
        });
    }

    /**
     * Adds the provided actions to the ActionsManager, to be used instead of "addToManager" after deserialization.
     * Sets the permission for the provided action depending on the deserialized PermissionHolder.
     * @param actions
     *      a list of actions.
     * @throws IllegalStateException
     *      if the deserialized PermissionHolders have already been used (or this hasn't been deserialized).
     */
    protected void restoreActions(final List<Action> actions) {
        if (this.restored
                || actions.size() > (this.managerActionsPermission.size() - this.managerActionsPermissionCounter)) {
            throw new IllegalStateException();
        }
        actions.forEach(action -> {
            this.getActionsManager().addAction(action,
                    this.managerActionsPermission.get(managerActionsPermissionCounter++));
        });
        if (this.managerActionsPermissionCounter == this.managerActionsPermission.size()) {
            this.restored = true;
        }
    }

    private void readObject(final ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        this.noManagerActions = new ArrayList<>();
        this.actionTypes = new HashMap<>();
        this.getActionsManager().addPermission(this.removePermission);
    }
}
