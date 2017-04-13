package oop.lit.model.elements;

import java.util.List;

import oop.lit.model.GameElementModel;
import oop.lit.model.actions.Action;
import oop.lit.model.game.Player;

/**
 * A generic element of the game, which can perform some actions.
 */
public interface GameElement extends GameElementModel {
    /**
     * @param playingPlayer
     *      the player asking the actions
     * @param turnPlayers
     *      the players playing the current turn
     *
     * @return the list of actions that can be performed by this element, by the given player, in this moment.
     */
    List<Action> getActions(Player playingPlayer, List<Player> turnPlayers);
}
