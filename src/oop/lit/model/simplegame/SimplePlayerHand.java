package oop.lit.model.simplegame;

import java.util.List;
import java.util.Optional;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.model.groups.AbstractSelectableElementGroup;
import oop.lit.model.simplegame.elements.BasicSBE;

/**
 * A group representing a player hand.
 */
public class SimplePlayerHand extends AbstractSelectableElementGroup<BasicSBE> { 
    /**
     * @param name
     *      this group name.
     */
    protected SimplePlayerHand(final Optional<String> name) {
        super(name);
    }

    @Override
    public List<Action> getSelectedActions(final Player playingPlayer, final List<Player> turnPlayers) {
        return null;
    }

}
