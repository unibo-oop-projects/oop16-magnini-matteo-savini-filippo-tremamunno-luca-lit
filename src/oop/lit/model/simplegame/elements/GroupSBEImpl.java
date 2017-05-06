package oop.lit.model.simplegame.elements;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import oop.lit.model.GameElementModel;
import oop.lit.model.Player;
import oop.lit.model.SelectableElementGroupModel;
import oop.lit.model.actions.Action;
import oop.lit.model.simplegame.GroupActionFactory;
import oop.lit.model.simplegame.SimplePlayer;
import oop.lit.model.simplegame.SimpleSelectableGroup;
import oop.lit.model.simplegame.elements.actions.GroupSBEActionFactory;
import oop.lit.model.simplegame.elements.actions.SBEActionFactory;
import oop.lit.model.util.images.ImageLoader.ModelImage;
import oop.lit.model.util.permission.PermissionHolder;
import oop.lit.util.Vector2D;

/**
 * A groupSBE implementation.
 */
public class GroupSBEImpl extends ImageSBE implements GroupSBE {
    private final SBEActionFactory actionFactory;
    private final InnerGroup group;
    private final PermissionHolder addPermission = new PermissionHolder("Can add");
    private final SelectableElementGroupModel wrappedGroup;
    private final Action shuffleAction;
    private final Action seeGroupAction;
    private final Action useGroupAction;

    /**
     * @param name
     *      the name of this element.
     * @param initialPosition
     *      the initial position of this board element. If the optional is empty a default value will be used.
     * @param initialSize
     *      the initial size of this board element. If the optional is empty a default value will be used.
     * @param initialRotation
     *      the initial rotation of this board element. If the optional is empty a default value will be used.
     * @param image
     *      the image to be used to show this element. If the optional is empty a default image will be shown (chosen by the view).
     * @param actionFactory
     *      the action factory for this element.
     * @param groupActionFactory
     *      the action factory for the inner group.
     */
    public GroupSBEImpl(final Optional<String> name, final Optional<Vector2D> initialPosition,
            final Optional<Vector2D> initialSize, final Optional<Double> initialRotation,
            final Optional<ModelImage> image, final GroupSBEActionFactory actionFactory,
            final GroupActionFactory groupActionFactory) {
        super(name, initialPosition, initialSize, initialRotation, image);
        this.group = new InnerGroup(name, groupActionFactory);
        this.wrappedGroup = new SelectableElementGroupModel(group);
        this.actionFactory = actionFactory;

        this.shuffleAction = actionFactory.getShuffleAction(this);
        this.useGroupAction = actionFactory.getUseGroupAction(this);
        this.seeGroupAction = actionFactory.getShowGroupAction(this);
        this.getActionsManager().addAction(this.shuffleAction);
        this.getActionsManager().addAction(actionFactory.getDrawFromTopAction(this));
        this.getActionsManager().addAction(actionFactory.getDrawFromBottomAction(this));
        this.getActionsManager().addAction(actionFactory.getDrawRandomAction(this));
        this.getActionsManager().addAction(actionFactory.getDrawSpecificAction(this));
        this.getActionsManager().addAction(this.seeGroupAction);
        this.getActionsManager().addAction(this.useGroupAction);
    }

    @Override
    public void shuffle() {
        this.group.shuffle();
    }

    @Override
    public int getContainedElementsSize() {
        return this.group.getElements().size();
    }

    @Override
    public void draw(final int position) {
        this.group.getAndRemove(position).sendToBoard();
    }

    @Override
    public Optional<Action> getMainAction(final Player playingPlayer, final List<Player> turnPlayers) {
        final boolean isPlayerGM = playingPlayer instanceof SimplePlayer && ((SimplePlayer) playingPlayer).isGM();
        final boolean isPlayerTurn = turnPlayers.contains(playingPlayer);
        if (this.useGroupAction.canBePerformed()
                && (this.getActionsManager().canPlayerPerform(this.useGroupAction, playingPlayer, isPlayerTurn)
                        || isPlayerGM)) {
            return Optional.of(this.useGroupAction);
        }
        if (this.seeGroupAction.canBePerformed()
                && (this.getActionsManager().canPlayerPerform(this.seeGroupAction, playingPlayer, isPlayerTurn)
                        || isPlayerGM)) {
            return Optional.of(this.seeGroupAction);
        }
        return Optional.empty();
    }

    //TODO override di getImage per mostrare quella del primo elemento?

    @Override
    public boolean addElement(final BasicSBE element, final int position) {
        return group.addInPosition(element, position);
    }
    @Override
    public boolean removeElement(final GameElementModel element) {
        return group.removeElement(element);
    }
    @Override
    public boolean canPlayerAdd(final Player player, final boolean isPlayerTurn) {
        return addPermission.canPlayerDo(player, isPlayerTurn);
    }

    @Override
    public List<Action> getActions(final Player playingPlayer, final List<Player> turnPlayers) {
        if (playingPlayer instanceof SimplePlayer && ((SimplePlayer) playingPlayer).isGM()) {
            final List<Action> res = this.actionFactory.getPermissionEditAB(this.getActionsManager()).stream()
                    .map(builder -> builder.addPermissionHolder(addPermission).build()).collect(Collectors.toList());
            res.addAll(this.getActionsManager().getAllActions().stream().filter(Action::canBePerformed)
                    .collect(Collectors.toList()));
            return res;
        }
        return super.getActions(playingPlayer, turnPlayers);
    }

    @Override
    public Set<GroupActionTypes> getPossibleGroupActionsTypes(final Player playingPlayer, final List<Player> turnPlayers) {
        final Set<GroupActionTypes> res = new HashSet<>();
        if (this.getActions(playingPlayer, turnPlayers).contains(shuffleAction)) {
            res.add(GroupActionTypes.SHUFFLE);
        }
        return res;
    }

    @Override
    public SelectableElementGroupModel getSelectableElementGroupModel() {
        return this.wrappedGroup;
    }

    //Group class.
    private static class InnerGroup extends SimpleSelectableGroup<BasicSBE> {
        protected InnerGroup(final Optional<String> name, final GroupActionFactory groupActionFactory) {
            super(name, groupActionFactory);
        }

        private void shuffle() {
            Collections.shuffle(this.getElementList()); //non serve settare il random.
        }

        private BasicSBE getAndRemove(final int position) {
            try {
                return this.getElementList().remove(position);
            } catch (IndexOutOfBoundsException e) {
                throw new IllegalArgumentException("No element matches the specified position");
            }
        }

        private boolean addInPosition(final BasicSBE element, final int position) {
            if (this.getElements().contains(element)) {
                return false;
            }
            try {
                this.getElementList().add(position, element);
            } catch (IndexOutOfBoundsException e) {
                throw new IllegalArgumentException("Element can't be added in the provided position");
            }
            return true;
        }
    }
}
