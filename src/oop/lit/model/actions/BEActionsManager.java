package oop.lit.model.actions;

import java.util.HashMap;
import java.util.Map;

import oop.lit.model.Player;

/**
 * An ActionsManager for a BoardElement.
 * Holds also informations about which player can move, scale and rotate the element.
 */
public class BEActionsManager extends ActionsManager {
    private final Map<Player, Boolean> movePermissions = new HashMap<>();
    private final Map<Player, Boolean> scalePermissions = new HashMap<>();
    private final Map<Player, Boolean> rotatePermissions = new HashMap<>();
    /**
     * @param player
     *      a player.
     * @param isPlayerTurn
     *      if it is the provided player turn.
     * @return
     *      if the player can move this element now.
     */
    public boolean canMove(final Player player, final boolean isPlayerTurn) {
        return this.movePermissions.containsKey(player) && (isPlayerTurn || !movePermissions.get(player));
    }
    /**
     * @param player
     *      a player.
     * @param isPlayerTurn
     *      if it is the provided player turn.
     * @return
     *      if the player can rotate this element now.
     */
    public boolean canRotate(final Player player, final boolean isPlayerTurn) {
        return this.rotatePermissions.containsKey(player) && (isPlayerTurn || !rotatePermissions.get(player));
    }
    /**
     * @param player
     *      a player.
     * @param isPlayerTurn
     *      if it is the provided player turn.
     * @return
     *      if the player can scale this element now.
     */
    public boolean canScale(final Player player, final boolean isPlayerTurn) {
        return this.scalePermissions.containsKey(player) && (isPlayerTurn || !scalePermissions.get(player));
    }

    /**
     * Gives a player permission to move the element, or change turn permissions.
     *
     * @param player
     *      a player that will be able to move the element.
     * @param turnOnly
     *      true if the player can move the element during his turn only.
     */
    public void setMovePermission(final Player player, final boolean turnOnly) {
        this.movePermissions.put(player, turnOnly);
    }
    /**
     * Stops a player from being able to move the element.
     *
     * @param player
     *      a player that won't be able to move the element.
     */
    public void removeMovePermission(final Player player) {
        this.movePermissions.remove(player);
    }

    /**
     * Gives a player permission to scale the element, or change turn permissions.
     *
     * @param player
     *      a player that will be able to scale the element.
     * @param turnOnly
     *      true if the player can scale the element during his turn only.
     */
    public void setScalePermission(final Player player, final boolean turnOnly) {
        this.scalePermissions.put(player, turnOnly);
    }
    /**
     * Stops a player from being able to scale the element.
     *
     * @param player
     *      a player that won't be able to scale the element.
     */
    public void removeScalePermission(final Player player) {
        this.scalePermissions.remove(player);
    }

    /**
     * Gives a player permission to rotate the element, or change turn permissions.
     *
     * @param player
     *      a player that will be able to rotate the element.
     * @param turnOnly
     *      true if the player can rotate the element during his turn only.
     */
    public void setRotatePermission(final Player player, final boolean turnOnly) {
        this.rotatePermissions.put(player, turnOnly);
    }
    /**
     * Stops a player from being able to rotate the element.
     *
     * @param player
     *      a player that won't be able to rotate the element.
     */
    public void removeRotatePermission(final Player player) {
        this.rotatePermissions.remove(player);
    }
}
