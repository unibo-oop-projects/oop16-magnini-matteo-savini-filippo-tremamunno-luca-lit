package oop.lit.model.elements;

import java.util.List;

import oop.lit.model.GameElementModel;
import oop.lit.model.Player;
import oop.lit.model.actions.Action;

/**
 * A generic element of the game, which can perform some actions.
 */
public interface GameElement extends GameElementModel {
    /**
     * @return this GameElement unique identifier
     */
    int getId();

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
     * A method to be called when the element is to be removed.
     * When this method is called the element should not be used anymore.
     */
    void remove();
}
