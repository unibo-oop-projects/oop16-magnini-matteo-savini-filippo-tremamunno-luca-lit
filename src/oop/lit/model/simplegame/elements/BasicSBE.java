package oop.lit.model.simplegame.elements;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.model.groups.Board;
import oop.lit.model.simplegame.SimplePlayer;
import oop.lit.model.simplegame.SimplePlayerHand;
import oop.lit.model.simplegame.elements.actions.BasicSBEActionFactory;
import oop.lit.model.simplegame.elements.actions.SBEActionFactory;
import oop.lit.model.util.images.ImageLoader.ModelImage;
import oop.lit.util.Vector2D;

/**
 * An implementation of a board element.
 * TODO javadoc su azioni
 */
public class BasicSBE extends ImageSBE {
    private final Board<? super BasicSBE> board;
    private final SBEActionFactory actionFactory;
    private final Map<Action, GroupActionTypes> actionsMap = new HashMap<>();
    private Optional<GroupSBE> group = Optional.empty();
    private Optional<SimplePlayerHand> playerHand = Optional.empty();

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
     * @param board
     *      the board this element belongs to.
     * @param actionFactory
     *      the action factory for this element.
     */
    public BasicSBE(final Optional<String> name, final Optional<Vector2D> initialPosition,
            final Optional<Vector2D> initialSize, final Optional<Double> initialRotation,
            final Optional<ModelImage> image, final Board<? super BasicSBE> board,
            final BasicSBEActionFactory actionFactory) {
        super(name, initialPosition, initialSize, initialRotation, image);
        Objects.requireNonNull(board);
        this.board = board;
        this.actionFactory = actionFactory;

        final Action sendToHand = actionFactory.getSendToHandAction(this);
        final Action sendToBoard = actionFactory.getSendToBoardAction(this);
        final Action sendToGroupTop = actionFactory.getSendToGroupTopAction(this);
        final Action sendToGroupBottom = actionFactory.getSendToGroupBottomAction(this);
        final Action sendToGroupRandom = actionFactory.getSendToGroupRandomAction(this);
        final Action sendToGroupSpecific = actionFactory.getSendToGroupSpecificAction(this);
        actionsMap.put(sendToHand, GroupActionTypes.SEND_TO_HAND);
        actionsMap.put(sendToBoard, GroupActionTypes.SEND_TO_BOARD);
        actionsMap.put(sendToGroupTop, GroupActionTypes.SEND_TO_GROUP_TOP);
        actionsMap.put(sendToGroupBottom, GroupActionTypes.SEND_TO_GROUP_BOTTOM);
        actionsMap.put(sendToGroupRandom, GroupActionTypes.SEND_TO_GROUP_RANDOM);
        actionsMap.put(sendToGroupSpecific, GroupActionTypes.SEND_TO_GROUP_SPECIFIC);
        this.getActionsManager().addAction(sendToHand);
        this.getActionsManager().addAction(sendToBoard);
        this.getActionsManager().addAction(sendToGroupTop);
        this.getActionsManager().addAction(sendToGroupBottom);
        this.getActionsManager().addAction(sendToGroupRandom);
        this.getActionsManager().addAction(sendToGroupSpecific);
        //costruttore protected perché voglio instanziare solo tramite builder (non inner class) + non voglio rendere la classe final.
    }

    /**
     * Moves this element from the board/group/hand it is in, to the provided group.
     * @param group
     *      a group.
     * @param position
     *      the position this element is to be added in.
     *
     * @return
     *      if the element is moved to the group (it was not already in there).
     */
    public boolean sendToGroup(final GroupSBE group, final int position) {
        Objects.requireNonNull(group);
        if (this.group.isPresent() && this.group.get().equals(group)) {
            return false;
        }
        this.removeAndSetEmpty();
        group.addElement(this, position);
        this.group = Optional.of(group);
        return true;
    }
    /**
     * Moves this element from the group/hand it is in, to the board.
     *
     * @return
     *      if the element is moved to the board (it was not already in there).
     */
    public boolean sendToBoard() {
        if (!this.group.isPresent() && !this.playerHand.isPresent()) {
            return false;
        }
        this.removeAndSetEmpty();
        this.board.addElement(this);
        return true;
    }
    /**
     * Moves this element from the board/group/hand it is in, to the provided player hand.
     * @param hand
     *      a player hand.
     *
     * @return
     *      if the element is moved to the hand (it was not already in there).
     */
    public boolean sendToHand(final SimplePlayerHand hand) {
        Objects.requireNonNull(hand);
        if (this.playerHand.isPresent() && this.playerHand.get().equals(hand)) {
            return false;
        }
        this.removeAndSetEmpty();
        hand.addElement(this);
        this.playerHand = Optional.of(hand);
        return true;
    }

    /**
     * @return if this element is on the board.
     */
    public boolean isOnBoard() {
        return !this.playerHand.isPresent() && !this.group.isPresent();
    }

    @Override
    public Optional<Action> getMainAction(final Player playingPlayer, final List<Player> turnPlayers) {
        return Optional.empty();
    }

    @Override
    public List<Action> getActions(final Player playingPlayer, final List<Player> turnPlayers) {
        if (playingPlayer instanceof SimplePlayer && ((SimplePlayer) playingPlayer).isGM()) {
            final List<Action> res = this.actionFactory.getPermissionEditAB(this.getActionsManager()).stream()
                    .map(builder -> builder.build()).collect(Collectors.toList());
            res.addAll(this.getActionsManager().getAllActions().stream().filter(Action::canBePerformed)
                    .collect(Collectors.toList()));
            return res;
        }
        return super.getActions(playingPlayer, turnPlayers);
    }

    @Override
    public Set<GroupActionTypes> getPossibleGroupActionsTypes(final Player playingPlayer, final List<Player> turnPlayers) {
        final Set<GroupActionTypes> res = new HashSet<>();
        this.getActions(playingPlayer, turnPlayers).forEach(action -> {
            final GroupActionTypes type = actionsMap.get(action);
            if (type != null) {
                res.add(type);
            }
        });
        return res;
    }

    private void removeAndSetEmpty() {
        if (!this.group.isPresent() && !this.playerHand.isPresent()) { //non serve chiedere alla board di rimuovere se non sono nella board
            this.board.removeElement(this);
        }
        if (this.playerHand.isPresent()) {
            this.playerHand.get().removeElement(this);
        }
        if (this.group.isPresent()) {
            this.group.get().removeElement(this);
        }
        this.group = Optional.empty();
        this.playerHand = Optional.empty();
    }
}
