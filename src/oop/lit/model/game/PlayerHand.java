package oop.lit.model.game;

import oop.lit.model.elements.GameElement;

/**
 * A group of elements held by a player.
 * @param <I>
 *      the type of gameElements that can be added
 * @param <H>
 *      the type of gameElements held
 */
public interface PlayerHand<I extends GameElement, H extends GameElement> extends SelectableElementGroup<I, H> {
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
