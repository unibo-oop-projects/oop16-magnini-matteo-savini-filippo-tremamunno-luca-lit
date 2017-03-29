package oop.lit.model;

/**
 * Main model interface.
 */
public interface GameModel {
    /**
     * @return this game board.
     */
    Board getBoard();

    /**
     * @return this game turn manager.
     */
    TurnManager getTurnManager();

    //TODO players, playerhand, altro?
}
