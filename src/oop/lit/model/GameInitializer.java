package oop.lit.model;

import oop.lit.view.View;

/**
 * A class used to initialize a game.
 */
public interface GameInitializer {
    /**
     * @param view
     *      a class providing basic methods used to show something to the user.
     */
    void initGame(View view);

    /**
     * @return
     *      the game.
     * @throws IllegalStateException
     *      if the game was not yet initialized.
     */
    GameModel getGame();
}
