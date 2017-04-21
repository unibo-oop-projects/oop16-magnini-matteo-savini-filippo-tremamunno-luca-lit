package oop.lit.model.game;

import oop.lit.model.elements.GameElement;
import oop.lit.model.groups.SelectableElementGroup;

/**
 * A group of elements held by a player.
 * @param <H>
 *      the type of gameElements held
 */
public interface PlayerHand<H extends GameElement> extends SelectableElementGroup<H> {
    /**
     * @return
     *      the name of the player.
     */
    String getPlayerName();

    /**
     * A method to be called when the player relative to this hand is removed from the game.
     */
    void playerRemoved();
}
