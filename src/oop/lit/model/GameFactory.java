package oop.lit.model;

/**
 * A class used to build a game.
 */
public interface GameFactory {
    /**
     * Builds a game.
     * @return
     *      the GameModel.
     */
    GameModel getGame();

    /**
     * @return
     *      the game name.
     */
    String getName();
}
