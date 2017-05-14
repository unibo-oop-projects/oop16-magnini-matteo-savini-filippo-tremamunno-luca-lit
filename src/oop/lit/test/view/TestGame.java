package oop.lit.test.view;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import oop.lit.model.Action;
import oop.lit.model.Player;
import oop.lit.model.actions.AbstractAction;
<<<<<<< HEAD
=======
import oop.lit.model.actions.Actions;
>>>>>>> cc3b0d35db2854957dbc373c239899cfd2367640
import oop.lit.model.game.Game;
import oop.lit.model.game.PlayerManager;
import oop.lit.model.game.PlayerManagerImpl;
import oop.lit.model.groups.GroupViewer;
<<<<<<< HEAD
import oop.lit.util.IllegalInputException;
=======
import oop.lit.util.CollectionsUtils;
import oop.lit.util.IllegalInputException;
import oop.lit.util.InputRequest;
import oop.lit.util.InputRequestsFactory;
import oop.lit.util.Vector2DImpl;
>>>>>>> cc3b0d35db2854957dbc373c239899cfd2367640

//CHECKSTYLE:OFF
public class TestGame implements Game<TestBoard, PlayerManager<Player, TestGroup>> {
    private enum TestEnum {
        A, BC, DEF, LIT
    }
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
<<<<<<< HEAD
    private final List<Runnable> coseDaFare = new ArrayList<>();
    /*private final List<Runnable> coseDaFare = Arrays.asList(() -> {
=======
    private final List<Runnable> coseDaFare = Arrays.asList(() -> {
>>>>>>> cc3b0d35db2854957dbc373c239899cfd2367640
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
    });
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
        }, new AbstractAction("p") {
            private InputRequest<String> stringIR;
            @Override
            public List<InputRequest<?>> getRequests(InputRequestsFactory irFactory) {
                final List<InputRequest<?>> r = new ArrayList<>();
                this.stringIR = irFactory.getStringInputRequest("nome", Optional.of("mariangiangiangela"));
                r.add(this.stringIR);
                r.add(irFactory.getDoubleInputRequest("D", Optional.of(2002.2)));
                r.add(irFactory.getIntInputRequest("I", Optional.of(3)));
                r.add(irFactory.getBooleanInputRequest("bool T", Optional.of(true)));
                r.add(irFactory.getBooleanInputRequest("bool F", Optional.of(false)));
                r.add(irFactory.getBooleanInputRequest("bool", Optional.empty()));
                        r.add(irFactory.getChoiceInputRequest("testChoice", CollectionsUtils.mapWithDifferentStrings(
                                Arrays.asList(TestEnum.values()), e -> e.toString()), Optional.empty()));
                return r;
            }
            @Override
            public void perform() throws IllegalInputException {
                pManager.addPlayer(new Player(Actions.checkPresentAndGet(Optional.ofNullable(stringIR))));
            }
        });
    }

    private void faiProssima() {
        coseDaFare.get(i++).run();
    }
}
