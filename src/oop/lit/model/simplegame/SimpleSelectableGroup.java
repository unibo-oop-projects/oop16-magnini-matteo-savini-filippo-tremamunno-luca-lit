package oop.lit.model.simplegame;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.model.groups.OrderedSelectableGroup;
import oop.lit.model.simplegame.elements.SimpleElement;

/**
 * A SelectableGroup of SimpleElements.
 *
 * @param <H>
 *      the type of elements held.
 */
public class SimpleSelectableGroup<H extends SimpleElement> extends OrderedSelectableGroup<H> {
    private final GroupActionFactory actionFactory;

    /**
     * @param name
     *      the group name.
     * @param actionFactory
     *      the actionFactory for the elements contained in the group.
     */
    protected SimpleSelectableGroup(final Optional<String> name, final GroupActionFactory actionFactory) {
        super(name);
        this.actionFactory = actionFactory;
    }

    @Override
    public List<Action> getSelectedActions(final Player playingPlayer, final List<Player> turnPlayers) {
        final List<Action> res = new ArrayList<>(super.getSelectedActions(playingPlayer, turnPlayers));
        res.addAll(actionFactory.getGroupActions(this.getSelected(), playingPlayer, turnPlayers));
        return res;
    }

}
