package oop.lit.model;

import java.util.List;

import oop.lit.model.actions.Action;
import oop.lit.model.game.Player;

/**
 * Main model interface.
 */
public interface GameModel {
    /**
     * @return this game board.
     */
    BoardModel getBoard();

    /**
     * @return this game players.
     */
    List<Player> getPlayers();

    /**
     * @return the players playing this turn
     */
    List<Player> getActivePlayers();
    //In alcuni casi l'ordine della lista potrebbe avere un significato

    /**
     * @return the playing player
     */
    Player getPlayingPlayer();

    /**
     * @return the list of actions that can be performed on this game
     */
    List<Action> getActions();
}
