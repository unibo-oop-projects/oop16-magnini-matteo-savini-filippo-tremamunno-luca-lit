package oop.lit.model.actions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import oop.lit.model.Player;

/**
 * Used to hold informations about what actions a player can perform and when.
 */
public class ActionsManager {
    private final List<Action> actions = new ArrayList<>();
    private final Map<Player, Map<Action, Boolean>> permissions = new HashMap<>();
    /**
     * Adds an action to the manager, if it wasn't already added. No player can perform this action yet.
     * @param action
     *      an action to be added.
     * @return
     *      if the action was added.
     */
    public boolean addAction(final Action action) {
        if (actions.contains(action)) {
            return false;
        }
        actions.add(action);
        return true;
    }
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
    public void setPermission(final Action action, final Player player, final boolean turnOnly) {
        if (!actions.contains(action)) {
            throw new IllegalArgumentException("Provided action was not added to this");
        }
        Map<Action, Boolean> playerPermissions = this.getPlayerPermissions(player);
        if (playerPermissions == null) {
            playerPermissions = new HashMap<>();
            permissions.put(player, playerPermissions);
        }
        //using get with indexof allows me to usa fake actions for setting permissions.
        playerPermissions.put(actions.get(actions.indexOf(action)), turnOnly);
    }
    /**
     * Stops a player from being able to perform the provided action.
     * @param action
     *      an action that was added in this manager.
     * @param player
     *      a player that won't be able to perform the given action.
     */
    public void removePermission(final Action action, final Player player) {
        final Map<Action, Boolean> playerPermissions = this.getPlayerPermissions(player);
        if (playerPermissions != null) {
            playerPermissions.remove(action);
        }
    }
    /**
     * @return
     *      All actions that were added to this.
     */
    public List<Action> getAllActions() {
        return new ArrayList<>(actions);
    }
    /**
     * @param player
     *      a player.
     * @param isPlayerTurn
     *      if it is the provided player turn.
     * @return
     *      the actions the provided player can perform.
     */
    public List<Action> getActions(final Player player, final boolean isPlayerTurn) {
        final Map<Action, Boolean> playerPermissions = this.getPlayerPermissions(player);
        if (playerPermissions == null) {
            return Collections.emptyList();
        }
        //voglio mantenere l'ordine delle azione; migliorabile.
        final List<Action> res = new ArrayList<>();
        final List<Action> toKeep = isPlayerTurn 
                ?
                new ArrayList<>(playerPermissions.keySet()) 
                :
                playerPermissions.keySet().stream().filter(action -> !playerPermissions.get(action))
                        .collect(Collectors.toList());
        this.actions.forEach(action -> {
            if (toKeep.contains(action)) {
                res.add(action);
            }
        });
        return res;
    }

    private Map<Action, Boolean> getPlayerPermissions(final Player player) {
        return this.permissions.get(player);
    }
}
