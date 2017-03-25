package oop.lit.model;

/**
 * Used to determine whose player turn it is.
 */
public interface TurnManager {
    /**
     * Adds a player, only if it was not already present.
     * @param player
     *      the player to be added.
     * @return
     *      if the player was added.
     */
    boolean addPlayer(Player player);
    /**
     * @param player
     *      a player.
     * @return
     *      if it is the given player turn.
     */
    boolean isPlayerTurn(Player player);
    /**
     * @return
     *      the active player.
     */
    Player getActivePlayer();
    /**
     * Changes the turn, updating the active player.
     */
    void nextTurn();
    /**
     * Sets the active player.
     * @param player
     *      the player that will be active.
     * @throws IllegalArgumentException
     *      if the given player is not present.
     */
    void setActivePlayer(Player player);
}
