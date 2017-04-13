package oop.lit.model.elements;

import java.util.List;

import oop.lit.model.BoardElementModel;
import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.util.Vector2D;

/**
 * A game element on a board.
 */
public interface BoardElement extends GameElement, BoardElementModel {
    /**
     * Moves the element.
     * Should notify Observers.
     *
     * @param delta
     *      how much the element will be moved
     */
    void move(Vector2D delta);
    /**
     * @param playingPlayer
     *      the player asking to move this element
     * @param turnPlayers
     *      the players playing the current turn
     * @return
     *      if the player can move this element now.
     */
    boolean canMove(Player playingPlayer, List<Player> turnPlayers);

    /**
     * Scales the element around its center.
     * Should notify Observers.
     *
     * @param scalar
     *      must be greater than 0; a value representing how the element size will change. For example if it is 2 the element size will double, if it is 0.5 it will halves.
     * @throws IllegalArgumentException
     *      if the scalar isn't greater than 0.
     */
    void scale(double scalar);
    /**
     * @param playingPlayer
     *      the player asking to scale this element
     * @param turnPlayers
     *      the players playing the current turn
     * @return
     *      if the player can scale this element
     */
    boolean canScale(Player playingPlayer, List<Player> turnPlayers);

    /**
     * Rotates the element around its center.
     * Should notify Observers.
     *
     * @param angle
     *      the angle of rotation in degrees. Positive value for clockwise rotation.
     */
    void rotate(double angle);
    /**
     * @param playingPlayer
     *      the player asking to rotate this element
     * @param turnPlayers
     *      the players playing the current turn
     * @return
     *      if the player can rotate this element
     */
    boolean canRotate(Player playingPlayer, List<Player> turnPlayers);

    /**
     * Returns the list of action that can be performed by this element, by the given player, in this moment, if this element is currently in a group.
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

    //TODO mandare ai gruppi
}
