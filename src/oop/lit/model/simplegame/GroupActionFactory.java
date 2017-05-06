package oop.lit.model.simplegame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.model.simplegame.elements.BasicSBE;
import oop.lit.model.simplegame.elements.FlippableSBE;
import oop.lit.model.simplegame.elements.GroupSBE;
import oop.lit.model.simplegame.elements.SimpleElement;
import oop.lit.model.simplegame.elements.SimpleElement.GroupActionTypes;
import oop.lit.model.simplegame.elements.actions.FlippableSBEActionFactory;
import oop.lit.model.simplegame.elements.actions.GroupSBEActionFactory;
import oop.lit.util.CollectionsUtils;

/**
 * An action factory for groups of elements.
 */
public class GroupActionFactory {
    private final FlippableSBEActionFactory flippableFactory;
    private final GroupSBEActionFactory groupFactory;

    /**
     * @param flippableFactory
     *      a FlippableSBEActionFactory.
     * @param groupFactory
     *      a GroupSBEActionFactory.
     */
    public GroupActionFactory(final FlippableSBEActionFactory flippableFactory, final GroupSBEActionFactory groupFactory) {
        super();
        this.flippableFactory = flippableFactory;
        this.groupFactory = groupFactory;
    }


    /**
     * Get a list of all group actions specified for the provided elements.
     * If the provided element list is empty returns an empty list.
     * If the provided element list contains exactly one element returns the actions 
     * that can be performed by the provided player on that element.
     * If the provided element list contains more elements the returned actions list 
     * depends on the elements getPossibleGroupActionsTypes method.
     * @param elements
     *      the elements which will be affected by the returned actions.
     * @param playingPlayer
     *      the player asking the actions
     * @param turnPlayers
     *      the players playing the current turn
     * @return
     *      the actions list.
     */
    public List<Action> getGroupActions(final List<? extends SimpleElement> elements, final Player playingPlayer,
            final List<Player> turnPlayers) {
        if (elements.isEmpty()) {
            return Collections.emptyList();
        }
        if (elements.size() == 1) {
            return elements.get(0).getActions(playingPlayer, turnPlayers);
        }

        final Optional<Set<GroupActionTypes>> groupActions = CollectionsUtils.intersection(elements.stream()
                .map(e -> e.getPossibleGroupActionsTypes(playingPlayer, turnPlayers)).collect(Collectors.toList()));

        if (!groupActions.isPresent() || groupActions.get().isEmpty() || elements.isEmpty()) {
            return Collections.emptyList();
        }
        final List<BasicSBE> basicElements = elements.stream().filter(e -> e instanceof BasicSBE).map(e -> (BasicSBE) e)
                .collect(Collectors.toList());
        final List<FlippableSBE> flippableElements = basicElements.stream().filter(e -> e instanceof FlippableSBE)
                .map(e -> ((FlippableSBE) e)).collect(Collectors.toList());
        final List<GroupSBE> groupElements = elements.stream().filter(e -> e instanceof GroupSBE).map(e -> (GroupSBE) e)
                .collect(Collectors.toList());
        final List<Action> res = new ArrayList<>();

        if (groupActions.get().contains(GroupActionTypes.SEND_TO_HAND)) {
            res.add(flippableFactory.getSendToHandAction(basicElements));
        }
        if (groupActions.get().contains(GroupActionTypes.SEND_TO_BOARD)) {
            res.add(flippableFactory.getSendToBoardAction(basicElements));
        }
        if (groupActions.get().contains(GroupActionTypes.SEND_TO_GROUP_TOP)) {
            res.add(flippableFactory.getSendToGroupTopAction(basicElements));
        }
        if (groupActions.get().contains(GroupActionTypes.SEND_TO_GROUP_BOTTOM)) {
            res.add(flippableFactory.getSendToGroupBottomAction(basicElements));
        }
        if (groupActions.get().contains(GroupActionTypes.SEND_TO_GROUP_RANDOM)) {
            res.add(flippableFactory.getSendToGroupRandomAction(basicElements));
        }
        if (groupActions.get().contains(GroupActionTypes.SEND_TO_GROUP_SPECIFIC)) {
            res.add(flippableFactory.getSendToGroupSpecificAction(basicElements));
        }
        if (groupActions.get().contains(GroupActionTypes.FLIP)) {
            res.add(flippableFactory.getFlipAction(flippableElements));
        }
        if (groupActions.get().contains(GroupActionTypes.SHUFFLE)) {
            res.add(groupFactory.getShuffleAction(groupElements));
        }

        return res;
    }
}
