package oop.lit.model.elements;

import java.util.List;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;

/**
 * A board element providing basic methods relative to groups and player hands.
 */
public interface SimpleBoardElement extends BoardElement {
    /**
     * @return
     *      if this element can be held by a player.
     */
    boolean canBeInHand();
    /**
     * @return
     *      if this element can be in a group.
     */
    boolean canBeInGroup();
    /**
     * Returns the list of action that can be performed by this element, by the given player, in this moment, if this element is currently in a group.
     * The actions returned can also be performed if the element is on the board (will not return actions that can only be performed in a group).
     *
     * @param playingPlayer
     *      the player asking the actions
     * @param turnPlayers
     *      the players playing the current turn
     *
     * @return a list of action that can be performed by this element while it is in a group.
     */
    List<Action> getActionsInGroup(Player playingPlayer, List<Player> turnPlayers);

    /**
     * Returns the list of action that can be performed by this element, by the given player, in this moment, if this element is currently held by a player.
     * The actions returned can also be performed if the element is on the board (will not return actions that can only be performed in hand).
     *
     * @param playingPlayer
     *      the player asking the actions
     * @param holdingPlayer
     *      the player holding this item in his hand
     * @param turnPlayers
     *      the players playing the current turn
     *
     * @return a list of action that can be performed by this element while it is being held by a player.
     */
    List<Action> getActionsInHand(Player playingPlayer, Player holdingPlayer, List<Player> turnPlayers);
}
