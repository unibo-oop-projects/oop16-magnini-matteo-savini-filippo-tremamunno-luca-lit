package oop.lit.view;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javafx.scene.control.Tab;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.shape.Rectangle;
import oop.lit.model.BoardElementModel;
import oop.lit.model.BoardModel;
import oop.lit.model.GameElementModel;
import oop.lit.util.Observer;
import oop.lit.view.controller.ViewControllerManagerImpl;

/**
 * Wrapper for Board Model. Un modo di vedere tutti gli elementi di una board, a
 * cui si attacca come observer. Più o meno fa quello che fa il SEGView, quindi
 * potrebbe anche estenderlo. La differenza principale è che mentre il SEGView
 * visualizza solo gli elementi in lista, qui devi visualizzare gli elementi con
 * posizioni e dimensioni specifiche. Visto che non si può vedere tutta, la
 * board deve avere metodi per muovere una sorta di telecamera virtuale, magari
 * anche con zoom, che si occuperà il controller di chiamare. Quindi la board
 * view in base alla posizione e zoom di questa telecamera deve anche decidere
 * come visualizzare gli elementi.
 */
public class BoardView extends Pane implements Observer {

    private final BoardModel board;
    private final SelectableElementGroupView boardGroup;
    private final List<BoardElementView> bevList = new ArrayList<>();
    private final ViewControllerManagerImpl vcm;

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
     *            the game board, which notifies observers when contained or
     *            selected elements change
     * @param boardTab
     *            a tab keeping trace of all the game elements currently on the
     *            board
     * @param vcm
     *            the ViewControllerManagerImpl behind this application's view.
     */
    public BoardView(final BoardModel board, final Tab boardTab, final ViewControllerManagerImpl vcm) {
        this.vcm = vcm;
        this.board = board;
        this.boardGroup = new SelectableElementGroupView(board, boardTab, vcm.getSelectionAndAction());
        this.board.attach(this);
        clipChildren(this);
        /*
         * vcm.getSelectionAndAction().editSelectionAndActionOnSource(gev);
         * vcm.getSelectionAndAction().editSelectionAndActionOnSource(gev2);
         * vcm.getDragAndDrop().makeSourceDraggableAndDroppable(gev);
         * vcm.getDragAndDrop().makeSourceDraggableAndDroppable(gev2);
         * vcm.getDragAndDrop().makeTargetFitDragAndDrop(this);
         * vcm.getSelectionAndAction().editMultiSelection(getScene());
         */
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
    protected List<BoardElementView> retrieveBoardElementView(final List<BoardElementModel> searched) {
        final List<BoardElementView> bevCopy = new ArrayList<>(this.getBevList());
        return bevCopy.stream().filter(e -> !searched.contains(e.getBoardElement())).collect(Collectors.toList());
    }

    @Override
    public void notifyChange() {
        for (final BoardElementView bev : this.bevList) {
            bev.setSelectionBorder(false);
        } /**/

        final List<BoardElementModel> boardElements = new ArrayList<>(this.board.getBoardElements());
        final List<BoardElementModel> viewElements = this.bevList.stream().map(BoardElementView::getBoardElement)
                .collect(Collectors.toList());

        final List<BoardElementModel> added = new ArrayList<>(boardElements);
        added.removeAll(viewElements);

        added.stream().map(this::setBEV).forEach(bev -> {
            this.bevList.add(bev);
            this.getChildren().add(bev.getRectangle());
            this.getChildren().add(bev);
            this.getChildren().add(bev.getCircle());
        });

        final List<GameElementModel> removed = new ArrayList<>(viewElements);
        removed.removeAll(boardElements);

        final List<BoardElementView> removedView = this.getChildren().stream().filter(e -> {
            return e instanceof BoardElementView && removed.contains(((BoardElementView) e).getBoardElement());
        }).map(e -> (BoardElementView) e).collect(Collectors.toList());
        this.getChildren().removeAll(removedView);
        this.bevList.removeAll(removedView);

        final List<BoardElementView> toSelect = this.retrieveBoardElementView(this.board.getSelectedBoardElements());
        for (final BoardElementView bev : toSelect) {
            bev.setSelectionBorder(true);
        } /**/
    }

    private BoardElementView setBEV(final BoardElementModel bem) {
        final BoardElementView bev = new BoardElementView(bem, this.boardGroup);
        vcm.getSelectionAndAction().editSelectionAndActionOnSource(bev);
        vcm.getDragAndDrop().makeSourceDraggableAndDroppable(bev);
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
