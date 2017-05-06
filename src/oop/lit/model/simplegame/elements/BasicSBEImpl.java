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
import oop.lit.model.simplegame.SimpleBoard;
import oop.lit.model.simplegame.SimplePlayer;
import oop.lit.model.simplegame.SimplePlayerHand;
import oop.lit.model.simplegame.elements.actions.BasicSBEActionFactory;
import oop.lit.model.simplegame.elements.actions.SBEActionFactory;
import oop.lit.model.util.images.ImageLoader.ModelImage;
import oop.lit.util.Vector2D;

/**
 * An implementation for a BasicSBE.
 */
public class BasicSBEImpl extends ImageSBE implements BasicSBE {
    private final SimpleBoard board;
    private final SBEActionFactory actionFactory;
    private final Map<Action, GroupActionTypes> actionsMap = new HashMap<>();
    private final Action sendToBoardAction;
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
    public BasicSBEImpl(final Optional<String> name, final Optional<Vector2D> initialPosition,
            final Optional<Vector2D> initialSize, final Optional<Double> initialRotation,
            final Optional<ModelImage> image, final SimpleBoard board,
            final BasicSBEActionFactory actionFactory) {
        super(name, initialPosition, initialSize, initialRotation, image);
        Objects.requireNonNull(board);
        this.board = board;
        this.actionFactory = actionFactory;

        this.sendToBoardAction = actionFactory.getSendToBoardAction(this);
        this.actionsMap.put(this.sendToBoardAction, GroupActionTypes.SEND_TO_BOARD);

        final Action sendToHand = actionFactory.getSendToHandAction(this);
        final Action sendToGroupTop = actionFactory.getSendToGroupTopAction(this);
        final Action sendToGroupBottom = actionFactory.getSendToGroupBottomAction(this);
        final Action sendToGroupRandom = actionFactory.getSendToGroupRandomAction(this);
        final Action sendToGroupSpecific = actionFactory.getSendToGroupSpecificAction(this);
        this.actionsMap.put(sendToHand, GroupActionTypes.SEND_TO_HAND);
        this.actionsMap.put(sendToGroupTop, GroupActionTypes.SEND_TO_GROUP_TOP);
        this.actionsMap.put(sendToGroupBottom, GroupActionTypes.SEND_TO_GROUP_BOTTOM);
        this.actionsMap.put(sendToGroupRandom, GroupActionTypes.SEND_TO_GROUP_RANDOM);
        this.actionsMap.put(sendToGroupSpecific, GroupActionTypes.SEND_TO_GROUP_SPECIFIC);
        this.getActionsManager().addAction(sendToHand);
        this.getActionsManager().addAction(sendToGroupTop);
        this.getActionsManager().addAction(sendToGroupBottom);
        this.getActionsManager().addAction(sendToGroupRandom);
        this.getActionsManager().addAction(sendToGroupSpecific);
        //costruttore protected perché voglio instanziare solo tramite builder (non inner class) + non voglio rendere la classe final.
    }

    @Override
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
    @Override
    public Set<GroupSBE> getPossibleGroups() {
        return this.board.getGroups();
    }
    @Override
    public boolean sendToBoard() {
        if (!this.group.isPresent() && !this.playerHand.isPresent()) {
            return false;
        }
        this.removeAndSetEmpty();
        this.board.addElement(this);
        return true;
    }
    @Override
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

    @Override
    public boolean isOnBoard() {
        return !this.playerHand.isPresent() && !this.group.isPresent();
    }

    @Override
    public Optional<Action> getMainAction(final Player playingPlayer, final List<Player> turnPlayers) {
        if (this.sendToBoardAction.canBePerformed()) {
            return Optional.of(this.sendToBoardAction);
        }
        return Optional.empty();
    }

    @Override
    public List<Action> getActions(final Player playingPlayer, final List<Player> turnPlayers) {
        List<Action> res;
        if (playingPlayer instanceof SimplePlayer && ((SimplePlayer) playingPlayer).isGM()) {
            res = this.actionFactory.getPermissionEditAB(this.getActionsManager()).stream()
                    .map(builder -> builder.build()).collect(Collectors.toList());
            res.addAll(this.getActionsManager().getAllActions().stream().filter(Action::canBePerformed)
                    .collect(Collectors.toList()));
        } else {
            res = super.getActions(playingPlayer, turnPlayers);
        }
        if (this.sendToBoardAction.canBePerformed()) {
            res.add(this.sendToBoardAction);
        }
        return res;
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
