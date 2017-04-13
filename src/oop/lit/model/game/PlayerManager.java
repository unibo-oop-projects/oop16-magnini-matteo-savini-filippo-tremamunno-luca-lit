package oop.lit.model.game;

import java.util.List;

import oop.lit.model.Player;

/**
 * Used to manage players and their turn.
 *
 * @param <P> the type of player held
 */
public interface PlayerManager<P extends Player> {
    /**
     * Adds a player, only if it was not already present.
     * @param player
     *      the player to be added.
     * @return
     *      if the player was added.
     */
    boolean addPlayer(P player);
    /**
     * Removes a player.
     * @param player
     *      the player to be removed.
     * @return
     *      if the player was removed.
     */
    boolean removePlayer(Player player);

//turns
    /**
     * @param player
     *      a player.
     * @return
     *      if it is the given player turn.
     */
    boolean isPlayerTurn(Player player);
    /**
     * @return
     *      the players playing the current turn.
     */
    List<P> getActivePlayers();
    /**
     * Changes the turn, updating the active player.
     */
    void nextTurn();
    /**
     * Sets the active player.
     * @param player
     *      the player that will be active.
     * @return
     *      if the active player was changed (the given player was previously added and wasn't active)
     */
    boolean setActivePlayer(Player player);

//playing
    /**
     * Sets the playing player (used for multiplayer).
     * @param player
     *      the player that will be playing.
     * @return
     *      if the active player was changed (the given player was previously added and wasn't the playing player)
     */
    boolean setPlayingPlayer(Player player);
    /**
     * @return the playing player.
     */
    P getPlayingPlayer();

    //TODO PlayerHand<H> getPlayerHand(Player p);
}
