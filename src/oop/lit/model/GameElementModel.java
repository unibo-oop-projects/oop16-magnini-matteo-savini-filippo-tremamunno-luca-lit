package oop.lit.model;

import java.util.List;
import java.util.Optional;

import oop.lit.model.actions.Action;
import oop.lit.model.game.Player;
import oop.lit.util.Observable;

/**
 * A generic element of the game, which can perform some actions.
 * This interface is used to hide unnecessary methods to view and controller.
 */
public interface GameElementModel extends Observable {
    /**
     * @return the name of this element.
     */
    String getName();

    /**
     * @param playingPlayer
     *      the player asking the actions
     * @param turnPlayers
     *      the players playing the current turn
     *
     * @return the list of actions that can be performed by this element, by the given player, in this moment.
     */
    List<Action> getActions(Player playingPlayer, List<Player> turnPlayers);

    /**
     * Returns (if present) the main action that can be performed by this element by the given player in this moment (this way it can be executed by other means).
     * This action can also be present in the actions returned by method getActions().
     * 
     * @param playingPlayer
     *      the player asking the actions
     * @param turnPlayers
     *      the players playing the current turn
     * 
     * @return
     *      an optional containing the main action or an empty optional if this element has no main action.
     */
    Optional<Action> getMainAction(Player playingPlayer, List<Player> turnPlayers);

    //TODO metodo per chiedere l'immagine
}
