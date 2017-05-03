package oop.lit.model.simplegame;

import java.util.List;
import java.util.stream.Collectors;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.model.groups.AbstractBoard;
import oop.lit.model.simplegame.elements.GroupSBE;
import oop.lit.model.simplegame.elements.SimpleBoardElement;

/**
 * A board of simple board elements.
 */
public class SimpleBoard extends AbstractBoard<SimpleBoardElement> {
    /**
     * @return
     *      A list containing all the group board elements in this.
     */
    public List<GroupSBE> getGroups() {
        return this.getElements().stream().filter(element -> element instanceof GroupSBE)
                .map(element -> (GroupSBE) element).collect(Collectors.toList());
    }
    @Override
    public List<Action> getSelectedActions(final Player playingPlayer, final List<Player> turnPlayers) {
        // TODO Auto-generated method stub
        return null;
    }

}
