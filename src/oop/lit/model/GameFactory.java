package oop.lit.model;

import oop.lit.view.View;

/**
 * A class used to build a game.
 */
public interface GameFactory {
    /**
     * @param view
     *      a class providing basic methods used to show something to the user.
     * @return
     *      the GameModel.
     */
    GameModel getGame(View view);
}
