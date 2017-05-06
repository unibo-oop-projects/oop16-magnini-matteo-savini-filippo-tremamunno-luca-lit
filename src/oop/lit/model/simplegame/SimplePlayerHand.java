package oop.lit.model.simplegame;

import java.util.Optional;

import oop.lit.model.Player;
import oop.lit.model.simplegame.elements.BasicSBE;

/**
 * A group representing a player hand.
 */
public class SimplePlayerHand extends SimpleSelectableGroup<BasicSBE> {
    /**
     * @param player
     *      this player this hand belongs to.
     * @param actionFactory
     *      an actionFactory for BasicSBE.
     */
    protected SimplePlayerHand(final Player player, final GroupActionFactory actionFactory) {
        super(Optional.of(player.getName() + "'s hand"), actionFactory);
    }
}
