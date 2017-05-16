package oop.lit.test.view;

import java.util.List;
import java.util.Optional;

import oop.lit.model.Action;
import oop.lit.model.Player;
import oop.lit.model.groups.AbstractSelectableElementGroup;
//CHECKSTYLE:OFF
public class TestGroup extends AbstractSelectableElementGroup<TestElement> {
    public TestGroup(Optional<String> name) {
        super(name);
    }

    @Override
    public List<Action> getSelectedActions(Player playingPlayer, List<? extends Player> turnPlayers) {
        return null;
    }

}
