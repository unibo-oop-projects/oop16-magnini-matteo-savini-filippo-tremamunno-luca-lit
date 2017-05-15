package oop.lit.test.view;

import java.util.List;

import oop.lit.model.Action;
import oop.lit.model.Player;
import oop.lit.model.groups.AbstractBoard;

public class TestBoard extends AbstractBoard<TestElement> {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Override
    public List<Action> getSelectedActions(Player playingPlayer, List<? extends Player> turnPlayers) {
        return null;
    }

}
