package oop.lit.model.actions;

import java.util.List;

import oop.lit.model.Player;

/**
 * Used to hold informations about what actions a player can perform and when.
 */
public interface ActionsManager {
    /**
     * Adds an action to the manager, if it wasn't already added. No player can penform this action yet.
     * @param action
     *      an action to be added.
     * @return
     *      if the action was added.
     */
    boolean addAction(Action action);
    /**
     * Gives a player permission to perform the provided action, or change turn permissions. 
     * @param action
     *      an action that was added in this manager.
     * @param player
     *      a player that will be able to perform the given action.
     * @param turnOnly
     *      true if the player can perform the action during his turn only (false if the player can perform the action anytime).
     *
     * @throws IllegalArgumentException
     *      if the action was not previously added to this
     */
    void setPermission(Action action, Player player, boolean turnOnly);
    /**
     * Stops a player from being able to perform the provided action.
     * @param action
     *      an action that was added in this manager.
     * @param player
     *      a player that won't be able to perform the given action.
     */
    void removePermission(Action action, Player player);
    /**
     * @return
     *      All actions that were added to this.
     */
    List<Action> getAllActions();
    /**
     * @param player
     *      a player.
     * @param isPlayerTurn
     *      if it is the provided player turn.
     * @return
     *      the actions the provided player can perform.
     */
    List<Action> getActions(Player player, boolean isPlayerTurn);
}
