package oop.lit.test.view;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import oop.lit.model.Action;
import oop.lit.model.Player;
import oop.lit.model.actions.AbstractAction;
import oop.lit.model.game.Game;
import oop.lit.model.game.PlayerManager;
import oop.lit.model.game.PlayerManagerImpl;
import oop.lit.model.groups.GroupViewer;
import oop.lit.util.IllegalInputException;

//CHECKSTYLE:OFF
public class TestGame implements Game<TestBoard, PlayerManager<Player, TestGroup>> {
    private final GroupViewer gv = new GroupViewer();
    private final TestBoard board = new TestBoard();
    private final PlayerManager<Player, TestGroup> pManager = new PlayerManagerImpl<>();
    private final Player p1 = new Player("Player1");
    private final TestGroup group1 = new TestGroup(Optional.of("Gruppo 1"));
    private final TestGroup group2 = new TestGroup(Optional.of("Gruppo 2"));
    private final TestGroup group3 = new TestGroup(Optional.of("Gruppo 3"));
    private final TestElement e1 = new TestElement(Optional.of("e1"), "Alta.png");
    private final TestElement e2 = new TestElement(Optional.of("e1"), "Larga.png");
    private final TestElement e3 = new TestElement(Optional.of("e1"), "256.png");
    private final TestElement e4 = new TestElement(Optional.of("e1"), "1024.png");
    private final List<Runnable> coseDaFare = new ArrayList<>();
    /*private final List<Runnable> coseDaFare = Arrays.asList(() -> {
        pManager.addPlayer(p1);
        pManager.setPlayingPlayer(p1);
        pManager.setActivePlayer(p1);
        board.addElement(e3);
        //e3.move(new Vector2DImpl(-200,100));
        board.addElement(e2);
        e2.move(new Vector2DImpl(0,100));
    },
            () -> {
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
    });*/
    private int i;

    
    public TestGame() {
        super();
        coseDaFare.add(() -> {
            pManager.addPlayer(p1);
            pManager.setPlayingPlayer(p1);
            pManager.setActivePlayer(p1);
            board.addElement(e3);
            // e3.move(new Vector2DImpl(-200,100));
                board.addElement(e2);
                // e2.move(new Vector2DImpl(0, 100));
            });
        coseDaFare.add(() -> {
            gv.showGroup(group1);
        });
        coseDaFare.add(() -> {
            group1.addElement(e3);
            group1.addElement(e2);
            group1.addElement(e1);
        });
        coseDaFare.add(() -> {
            group1.removeElement(e3);
        });
        
        
    }

    @Override
    public TestBoard getBoard() {
        return this.board;
    }

    @Override
    public PlayerManager<Player, TestGroup> getPlayerManager() {
        return pManager;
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
        },
        new AbstractAction("2") {
            @Override
            public void perform() throws IllegalInputException {
                System.out.println(board.getSelected());
            }
        });
    }

    private void faiProssima() {
        coseDaFare.get(i++).run();
    }
}
