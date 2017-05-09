package oop.lit.model.game;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import oop.lit.model.Player;
import oop.lit.model.groups.SelectableElementGroup;
import oop.lit.util.ObservableImpl;

/**
 * A bsic implementation of the playerManager which supports all operations.
 *
 * @param <P> the type of Player stored
 * @param <H> the type of Group representing a player hand
 */
public class PlayerManagerImpl<P extends Player, H extends SelectableElementGroup<?>> extends ObservableImpl implements PlayerManager<P, H> {
    /**
     * 
     */
    private static final long serialVersionUID = -3471210123100449457L;

    /**
     * A message informing the provided player was not added to the manager.
     */
    protected static final String NO_PLAYER_ERR = "Provided player was not added to this player manager.";

    private final List<P> players = new ArrayList<>();
    private List<P> activePlayers = new ArrayList<>();
    private P playingPlayer; //= null
    private final Map<P, H> playerHands = new HashMap<>();

    /**
     * Adds a player, only if there is no player with the same name already present.
     * Notifyes observers.
     *
     * @param player
     *      the player to be added.
     * @return
     *      if the player was added.
     */
    @Override
    public boolean addPlayer(final P player) {
        if (this.players.contains(player)) {
            return false;
        }
        this.players.add(player);
        this.notifyObservers();
        return true;
    }
    /**
     * Removes a player.
     * Notifyes observers.
     * If the player was the playingPlayer or was an activePlayer these will change.
     * If the player was associated with a PlayerHand this will also be removed.
     * @param player
     *      the player to be removed.
     * @return
     *      if the player was removed (it was contained in this).
     */
    @Override
    public boolean removePlayer(final Player player) {
        Objects.requireNonNull(player);
        final boolean res = this.players.remove(player);
        if (!res) {
            return false;
        }
        //se era il playing player lo cavo
        if (player.equals(playingPlayer)) {
            this.playingPlayer = null;
        }
        //se era tra i player di turno lo cavo.
        this.activePlayers.remove(player);
        //se aveva una mano associata la cavo
        final H hand = this.playerHands.remove(player);
        if (hand != null) {
            hand.removed();
        }
        this.notifyObservers();
        return true;
    }
    /**
     * @return
     *      all players contained.
     */
    @Override
    public List<P> getPlayers() {
        return new ArrayList<>(this.players);
    }
    /**
     * @param name
     *      the name of the player you want to get. can't be null;
     * @return
     *      an optional containing a player matching the provided name, or an empty optional if there was no match.
     */
    @Override
    public Optional<P> getPlayerByName(final String name) {
        return getActualPlayer(new Player(name));
    }

//turns
    /**
     * @param player
     *      a player.
     * @return
     *      if it is the given player turn.
     */
    @Override
    public boolean isPlayerTurn(final Player player) {
        return this.activePlayers.contains(player);
    }
    /**
     * @return
     *      the players playing the current turn.
     */
    @Override
    public List<P> getActivePlayers() {
        return new ArrayList<>(this.activePlayers);
    }
    /**
     * Sets the active player.
     * Notifyes observers.
     *
     * @param players
     *      the players that will be active.
     *
     * @throws IllegalArgumentException
     *      if one or more of the provided players weren't added before.
     */
    @Override
    public void setActivePlayer(final Player... players) {
        final List<P> newActive = new ArrayList<>();
        //con il Set rimuovo in fretta i duplicati
        for (final Player player : new HashSet<>(Arrays.asList(players))) {
            final Optional<P> actualPlayer = this.getActualPlayer(player);
            if (!actualPlayer.isPresent()) {
                throw new IllegalArgumentException(NO_PLAYER_ERR);
            }
            newActive.add(actualPlayer.get());
        }
        this.activePlayers = newActive;
        this.notifyObservers();
    }

//playing (più giocatori su stesso computer)
    /**
     * Sets the playing player (used for multiplayer).
     * Notifyes observers.
     *
     * @param player
     *      the player that will be playing.
     * @return
     *      if the active player was changed (the given player wasn't the playing player).
     *
     * @throws IllegalArgumentException
     *      if the provided player was not added before.
     */
    @Override
    public boolean setPlayingPlayer(final Player player) {
        Objects.requireNonNull(player);
        if (player.equals(playingPlayer)) {
            return false;
        }

        final Optional<P> actualPlayer = getActualPlayer(player);
        if (!actualPlayer.isPresent()) {
            throw new IllegalArgumentException(NO_PLAYER_ERR);
        }
        this.playingPlayer = actualPlayer.get();
        this.notifyObservers();
        return true;
    }
    /**
     * @return the playing player or an empty optional if it was not set yet.
     */
    @Override
    public Optional<P> getPlayingPlayer() {
        return Optional.ofNullable(this.playingPlayer);
    }

//PlayerHand
    /**
     * Adds a PlayerHand relative to a player.
     * Notifyes observers.
     *
     * @param player
     *      the player whose hand is to be added
     * @param playerHand
     *      the provided player hand
     *
     * @throws IllegalArgumentException 
     *      if the provided player was not added or the and relative to that player was already added.
     */
    @Override
    public void addPlayerHand(final Player player, final H playerHand) {
        if (playerHands.containsKey(player)) {
            throw new IllegalArgumentException("provided player already has an hand associated.");
        }
        final Optional<P> actualPlayer = this.getActualPlayer(player); 
        if (!actualPlayer.isPresent()) {
            throw new IllegalArgumentException(NO_PLAYER_ERR);
        }
        playerHands.put(actualPlayer.get(), playerHand);
        this.notifyObservers();
    }
    /**
     * @param player
     *      a player
     * @return
     *      the hand of the provided player or an empty optional if there is no hand associated with the provided player.
     */
    @Override
    public Optional<H> getPlayerHand(final Player player) {
        return Optional.ofNullable(playerHands.get(player));
    }

    /**
     * @return
     *      a map in which entry keys are players and values are their corresponding hand.
     *      If a player has no hand associated he will not be present as key.
     */
    @Override
    public Map<P, H> getAllPlayersHand() {
        return new HashMap<>(this.playerHands);
    }

    /**
     * Get the specific type of player from the generic one.
     *
     * @param player
     *      a player.
     * @return
     *      an optional containing the actual player, if present.
     */
    protected Optional<P> getActualPlayer(final Player player) {
        final int index = this.players.indexOf(player);
        if (index == -1) {
            return Optional.empty();
        }
        return Optional.of(this.players.get(index));
    }
}
