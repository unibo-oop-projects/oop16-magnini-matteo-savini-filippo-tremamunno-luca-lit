package oop.lit.view;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.shape.Rectangle;
import oop.lit.model.BoardElementModel;
import oop.lit.model.BoardModel;
import oop.lit.util.Observer;
import oop.lit.view.controller.ViewControllerManager;

/**
 * Wrapper for Board Model.
 */
public class BoardView extends SelectableElementGroupView implements Observer {

    private Pane boardPane;
    private final BoardModel board;
    private final List<BoardElementView> bevList = new ArrayList<>();
    private final ViewControllerManager vcm;

    /*
     * private final ElementGroupModel groupT = new ElementGroupModel(new
     * TestGroup(Optional.of("Gruppo generico"))); private final
     * ElementGroupView egv = new ElementGroupView(groupT, new Tab()); private
     * final TestElement test = new TestElement(Optional.of("Im256"),
     * "256.png"); private final TestElement test2 = new
     * TestElement(Optional.of("Im256"), "256.png"); private final
     * BoardElementView gev = new BoardElementView(test, egv); private final
     * BoardElementView gev2 = new BoardElementView(test2, egv);
     */

    /**
     * The class constructor.
     *
     * @param board
     *         the game board, which notifies observers when contained or
     *         selected elements change
     * @param vcm
     *         the ViewControllerManagerImpl behind this application's view.
     */
    public BoardView(final BoardModel board, final ViewControllerManager vcm) {
        super(board, vcm.getSelectionAndAction());
        this.vcm = vcm;
        this.board = board;
    }

    // Questo metodo fa sì che gli elementi di gioco siano visualizzabili solo ed esclusivamente all'interno
    // della BoardView.
    private static void clipChildren(final Region region) {
        final Rectangle outputClip = new Rectangle();
        region.setClip(outputClip);
        region.layoutBoundsProperty().addListener((ov, oldValue, newValue) -> {
            outputClip.setWidth(newValue.getWidth());
            outputClip.setHeight(newValue.getHeight());
        });
    }

    /**
     * The Pane element representing the game board of this application is initialized here. 
     * 
     * @throws IllegalStateException if the Pane has already been initialized
     */
    public void initPane() throws IllegalStateException {
        if (this.boardPane == null) {
            this.boardPane = new Pane();
            clipChildren(this.boardPane);
            this.board.attach(this);
            this.notifyChange();
        } else {
            throw new IllegalArgumentException("L'elemento di tipo Pane è già stato inizializzato!");
        }
    }

    /**
     * 
     * 
     * @return a new, correctly initialized TabPane
     * 
     * @throws IllegalStateException if the TabPane element was not initialized.
     */
    public Pane getPane() throws IllegalStateException {
        if (this.boardPane == null) {
            throw new IllegalStateException("L'elemento di tipo TabPane non è stato inizializzato!");
        }
        return this.boardPane;
    }

    /**
     * This method receives in input a list of boardElementModel and finds the
     * boardElementView items in bevList that have matching fields of type
     * boardElementModel.
     * 
     * @param searched
     *            the list of boardElementModel we need to find their respective
     *            boardElementView
     * @return a copy of bevList cleansed of the items that don't match the
     *         boardElementModel passed to this method
     */
    protected final List<BoardElementView> retrieveBoardElementView(final List<BoardElementModel> searched) {
        final List<BoardElementView> bevCopy = new ArrayList<>(this.getBevList());
        return bevCopy.stream().filter(e -> !searched.contains(e.getBoardElement())).collect(Collectors.toList());
    }

    @Override
    public void notifyChange() {
        for (final BoardElementView bev : this.bevList) {
            bev.setSelectionItems(false);
            this.board.getSelectedBoardElements().remove(bev.getCircle());
            this.board.getSelectedBoardElements().remove(bev.getSelectionBorder());
        }

        final List<BoardElementModel> boardElements = new ArrayList<>(this.board.getBoardElements());
        final List<BoardElementModel> viewElements = this.bevList.stream().map(BoardElementView::getBoardElement)
                .collect(Collectors.toList());

        final List<BoardElementModel> added = new ArrayList<>(boardElements);
        added.removeAll(viewElements);

        added.stream().map(this::setBEV).forEach(bev -> {
            this.bevList.add(bev);
            this.boardPane.getChildren().add(bev.getRectangle());
            this.boardPane.getChildren().add(bev.getBoardElementImage());
            this.boardPane.getChildren().add(bev.getCircle());
        });

        final List<BoardElementModel> removed = new ArrayList<>(viewElements);
        removed.removeAll(boardElements);
        final List<BoardElementView> removedBEV = this.retrieveBoardElementView(removed);
        this.bevList.removeAll(removedBEV);
        for (final BoardElementView element : removedBEV) {
            this.boardPane.getChildren().remove(element.getBoardElementImage());
        }

        final List<BoardElementView> toSelect = this.retrieveBoardElementView(this.board.getSelectedBoardElements());
        for (final BoardElementView bev : toSelect) {
            bev.setSelectionItems(true);
        }
    }

    private BoardElementView setBEV(final BoardElementModel bem) {
        final BoardElementView bev = new BoardElementView(bem, this);
        vcm.getSelectionAndAction().editSelectionAndActionOnSource(bev, this.board);
        vcm.getDragAndDrop().makeSourceDraggableAndDroppable(bev, this.board);
        vcm.getRotate().makeSourceRotatable(bev);
        vcm.getResize().makeSourceResizable(bev);
        return bev;
    }

    /**
     * A getter for the bevList field.
     * 
     * @return the list of boardElementView items
     */
    public List<BoardElementView> getBevList() {
        return this.bevList;
    }
}
