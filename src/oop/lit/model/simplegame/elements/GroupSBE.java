package oop.lit.model.simplegame.elements;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import oop.lit.model.GameElementModel;
import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.model.groups.AbstractSelectableElementGroup;
import oop.lit.model.simplegame.SimplePlayer;
import oop.lit.model.simplegame.elements.actions.GroupSBEActionFactory;
import oop.lit.model.simplegame.elements.actions.SBEActionFactory;
import oop.lit.model.util.images.ImageLoader.ModelImage;
import oop.lit.model.util.permission.PermissionHolder;
import oop.lit.util.Vector2D;

/**
 * A BoardElement holding other SimpleBoardElement.
 */
public class GroupSBE extends ImageSBE {
    private final SBEActionFactory actionFactory;
    private final SimpleGroup group;
    private final PermissionHolder addPermission = new PermissionHolder("Can add");
    private final Action shuffleAction;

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
     */
    public GroupSBE(final Optional<String> name, final Optional<Vector2D> initialPosition,
            final Optional<Vector2D> initialSize, final Optional<Double> initialRotation,
            final Optional<ModelImage> image, final GroupSBEActionFactory actionFactory) {
        super(name, initialPosition, initialSize, initialRotation, image);
        this.group = new SimpleGroup(name);
        this.actionFactory = actionFactory;

        shuffleAction = actionFactory.getShuffleAction(this);
        this.getActionsManager().addAction(shuffleAction);
        this.getActionsManager().addAction(actionFactory.getDrawFromTopAction(this));
        this.getActionsManager().addAction(actionFactory.getDrawFromBottomAction(this));
        this.getActionsManager().addAction(actionFactory.getDrawRandomAction(this));
        this.getActionsManager().addAction(actionFactory.getDrawSpecificAction(this));
    }

    /**
     * Randomly permutes contained elements.
     */
    public void shuffle() {
        this.group.shuffle();
    }

    /**
     * @return the number of contained elements.
     */
    public int getContainedElementsSize() {
        return this.group.getElements().size();
    }

    /**
     * Removes the element in the provided position from this group and sends it to his board.
     *
     * @param position
     *      a value representing the position of an element.
     * @throws IllegalArgumentException
     *      if the position provided does not match any element.
     */
    public void draw(final int position) {
        this.group.getAndRemove(position).sendToBoard();
    }

    @Override
    public Optional<Action> getMainAction(final Player playingPlayer, final List<Player> turnPlayers) {
        // TODO visualizza
        return Optional.empty();
    }

    //TODO override di getImage per mostrare quella del primo elemento?

    /**
     * Adds the provided element to the contained elements.
     * @param element
     *      an element.
     * @param position
     *      the position this element is to be added in.
     * @return
     *      if the element was added (it was not contained in this).
     * @throws IllegalArgumentException
     *      if the provided position is not valid.
     */
    public boolean addElement(final BasicSBE element, final int position) {
        return group.addInPosition(element, position);
    }
    /**
     * Removes the provided element from the contained elements.
     * @param element
     *      an element.
     * @return
     *      if the element was removed (it was contained in this).
     */
    public boolean removeElement(final GameElementModel element) {
        return group.removeElement(element);
    }

    /**
     * @param player
     *      a player.
     * @param isPlayerTurn
     *      if it is the provided player turn.
     * @return
     *      if the provided player can add elements now.
     */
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

    //Group class.
    private static class SimpleGroup extends AbstractSelectableElementGroup<BasicSBE> {
        protected SimpleGroup(final Optional<String> name) {
            super(name);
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
        @Override
        public List<Action> getSelectedActions(final Player playingPlayer, final List<Player> turnPlayers) {
            // TODO Auto-generated method stub
            return null;
        }
    }
}
