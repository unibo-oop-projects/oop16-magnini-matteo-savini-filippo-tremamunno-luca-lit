package oop.lit.model.simplegame;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import oop.lit.model.Action;
import oop.lit.model.ElementGroupModel;
import oop.lit.model.actions.AbstractAction;
import oop.lit.model.actions.Actions;
import oop.lit.model.game.Game;
import oop.lit.model.groups.GroupViewer;
import oop.lit.model.simplegame.elements.actions.FlippableSBEActionFactory;
import oop.lit.model.simplegame.elements.actions.GroupSBEActionFactory;
import oop.lit.model.util.images.ImageLoader;
import oop.lit.util.FileType;
import oop.lit.util.IllegalInputException;
import oop.lit.util.InputRequest;
import oop.lit.util.InputRequestsFactory;
import oop.lit.util.ObservableImpl;
import oop.lit.util.Observer;

/**
 * Main class for a simple game.
 */
public class SimpleGame extends ObservableImpl implements Serializable, Game<SimpleBoard, SimplePlayerManager> {
    /**
     * 
     */
    private static final long serialVersionUID = 5120464345297557866L;
    private final SimpleBoard board;
    private final SimplePlayerManager pManager;
    private final GroupViewer gViewer;
    private final SimpleGameActionFactory actionFactory;
    private transient List<Action> gmOnlyActions;
    private transient Action changePlayerAction;
    private transient Action addPlayerAction;
    private transient Action showHandAction;

    /**
     * 
     */
    public SimpleGame() {
        this.pManager = new SimplePlayerManager();
        this.gViewer = new GroupViewer();
        final FlippableSBEActionFactory flippableActionFactory = new FlippableSBEActionFactory(this.pManager);
        final GroupSBEActionFactory groupElementActionFactory = new GroupSBEActionFactory(this.pManager, this.gViewer);
        final GroupActionFactory groupActionFactory = new GroupActionFactory(flippableActionFactory, groupElementActionFactory);
        this.board = new SimpleBoard(groupActionFactory);
        this.actionFactory = new SimpleGameActionFactory(this.board, this.pManager, this.gViewer,
                flippableActionFactory, groupElementActionFactory, groupActionFactory, new ImageLoader());

        this.initTransient();
    }
    @Override
    public SimpleBoard getBoard() {
        return this.board;
    }

    @Override
    public SimplePlayerManager getPlayerManager() {
        return this.pManager;
    }

    @Override
    public GroupViewer getGroupViewer() {
        return gViewer;
    }

    @Override
    public List<Action> getActions() {
        final List<Action> res = new ArrayList<>();
        if (!pManager.getPlayingPlayer().isPresent()) {
            res.add(this.addPlayerAction);
        } else if (pManager.getPlayingPlayer().get().isGM()) {
            res.addAll(this.gmOnlyActions);
            res.add(this.showHandAction);
            res.add(this.addPlayerAction);
        } else {
            res.add(this.showHandAction);
        }
        res.add(this.changePlayerAction);

        //DEBUG ACTIONS
        res.add(new AbstractAction("Print board selected") {
            @Override
            public void perform() throws IllegalInputException {
                System.out.println("Elementi selezionati");
                System.out.println(board.getSelected().stream().map(e -> e.getName().orElse("(no name set)")).collect(Collectors.toList()));
            }
        });
        res.add(new AbstractAction("Print board selected actions") {
            @Override
            public void perform() throws IllegalInputException {
                System.out.println("Azioni elementi selezionati");
                System.out.println(board.getSelectedActions(pManager.getPlayingPlayer().get(), pManager.getActivePlayers()).stream().map(Action::getLabel).collect(Collectors.toList()));
            }
        });
        res.add(new AbstractAction("Print board selected actions first element") {
            @Override
            public void perform() throws IllegalInputException {
                System.out.println("Azioni primo selezionato");
                System.out.println(board.getSelected().get(0).getActions(pManager.getPlayingPlayer().get(), pManager.getActivePlayers()).stream().map(Action::getLabel).collect(Collectors.toList()));
            }
        });
        res.add(new AbstractAction("Save") {
            private Optional<InputRequest<File>> fileIR = Optional.empty();
            public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
                this.fileIR = Optional.of(irFactory.getFileInputRequest("Save to", true, FileType.ANY));
                return Arrays.asList(this.fileIR.get());
            }
            @Override
            public void perform() throws IllegalInputException {
                final File saveFile = Actions.checkPresentAndGet(this.fileIR);
                try (ObjectOutputStream outputStream = new ObjectOutputStream(
                        new BufferedOutputStream(new FileOutputStream(saveFile)));) {
                    outputStream.writeObject(SimpleGame.this);
                } catch (Exception e) {
                    e.printStackTrace();
                } 
            }
        });

        res.add(new AbstractAction("Print gViewer data") {
            @Override
            public void perform() throws IllegalInputException {
                System.out.println("Group viewer info");
                System.out.println("Selectable");
                System.out.println(gViewer.getSelectableGroups().stream().map(ElementGroupModel::getName).collect(Collectors.toList()));
                System.out.println("Non selectable");
                System.out.println(gViewer.getNonSelectableGroups().stream().map(ElementGroupModel::getName).collect(Collectors.toList()));
            }
        });
        return res.stream().filter(Action::canBePerformed).collect(Collectors.toList());
    }

    private void initTransient() {
        this.gmOnlyActions = new ArrayList<>();
        this.gmOnlyActions.add(actionFactory.getAddBasicElementAction());
        this.gmOnlyActions.add(actionFactory.getAddFlippableElementAction());
        this.gmOnlyActions.add(actionFactory.getAddGroupElementAction());
        this.gmOnlyActions.add(actionFactory.getRemovePlayerAction());
        this.gmOnlyActions.add(actionFactory.getLoadImageAction());
        this.gmOnlyActions.add(actionFactory.getSetTurnAction());
        this.showHandAction = actionFactory.getShowHandAction();
        this.changePlayerAction = actionFactory.getChangePlayerAction();
        this.addPlayerAction = actionFactory.getAddPlayerAction();

        new PMObserver();
    }

    private void readObject(final ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        this.initTransient();
    }

    private final class PMObserver implements Observer {
        protected PMObserver() {
            SimpleGame.this.pManager.attach(this);
        }
        @Override
        public void notifyChange() {
            SimpleGame.this.notifyObservers();
        }
    }
}
