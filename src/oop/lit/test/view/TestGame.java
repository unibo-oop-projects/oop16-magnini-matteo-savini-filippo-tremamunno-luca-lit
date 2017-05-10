package oop.lit.test.view;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import oop.lit.model.Action;
import oop.lit.model.Player;
import oop.lit.model.actions.AbstractAction;
import oop.lit.model.elements.BoardElement;
import oop.lit.model.elements.GameElement;
import oop.lit.model.game.Game;
import oop.lit.model.game.PlayerManager;
import oop.lit.model.groups.Board;
import oop.lit.model.groups.GroupViewer;
import oop.lit.model.groups.SelectableElementGroup;
import oop.lit.util.IllegalInputException;

//CHECKSTYLE:OFF
public class TestGame implements Game<Board<BoardElement>, PlayerManager<Player, SelectableElementGroup<GameElement>>> {
    private final GroupViewer gv = new GroupViewer();
    private final TestGroup group1 = new TestGroup(Optional.of("Gruppo 1"));
    private final TestGroup group2 = new TestGroup(Optional.of("Gruppo 2"));
    private final TestGroup group3 = new TestGroup(Optional.of("Gruppo 3"));
    private final TestElement e1 = new TestElement(Optional.of("e1"), "Alta.png");
    private final TestElement e2 = new TestElement(Optional.of("e1"), "Larga.png");
    private final TestElement e3 = new TestElement(Optional.of("e1"), "256.png");
    private final TestElement e4 = new TestElement(Optional.of("e1"), "1024.png");
    private final List<Runnable> coseDaFare = Arrays.asList(() -> {
        gv.showGroup(group1);
    }, () -> {
        group1.addElement(e3);
        group1.addElement(e2);
        group1.addElement(e1);
    }, () -> {
        group1.removeElement(e3);
    }, () -> {
        gv.stopShowing(group1);
    }, () -> {
    	gv.showGroup(group1);
    	gv.showGroup(group2);
    }, () -> {
    	group2.addElement(e1);
    	group2.addElement(e2);
    	group2.addElement(e3);
    	group2.addElement(e4);
    	group2.addElement(new TestElement(Optional.of("ciao"), "256.png"));
    	group2.addElement(new TestElement(Optional.of("ciao"), "Alta.png"));
    	group2.addElement(new TestElement(Optional.of("ciao"), "128.png"));
    });
    private int i;

    @Override
    public Board<BoardElement> getBoard() {
        return null;
    }

    @Override
    public PlayerManager<Player, SelectableElementGroup<GameElement>> getPlayerManager() {
        return null;
    }

    @Override
    public GroupViewer getGroupViewer() {
        return gv;
    }

    @Override
    public List<Action> getActions() {
        return Arrays.asList(new AbstractAction("Ehi") {
            @Override
            public void perform() throws IllegalInputException {
                faiProssima();
            }
        });
    }

    private void faiProssima() {
        coseDaFare.get(i++).run();
    }
}
