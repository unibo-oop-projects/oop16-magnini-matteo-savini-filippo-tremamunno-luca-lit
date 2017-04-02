package oop.lit.model;

import java.util.List;

/**
 * Main model interface.
 */
public interface GameModel {
    /**
     * @return this game board.
     */
    Board getBoard();

    /**
     * @return this game players.
     */
    List<Player> getPlayers();
}
