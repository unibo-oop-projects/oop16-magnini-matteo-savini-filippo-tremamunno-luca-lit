package oop.lit.view;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.layout.VBox;
import oop.lit.model.ElementGroupModel;
import oop.lit.model.GameElementModel;
import oop.lit.util.Observer;

/**
 * A class used to update, in accordance to the Observer pattern, changes brought to groups of
 * objects of type GameElementView. 
 */
public class ElementGroupView implements Observer {

    private final Tab tab;
    // Per maggiore chiarezza, il tab contiene al suo interno uno scrollPane che gli permette di allungarsi
    // in profondità a piacimento, mentre lo scrollPane contiene a sua volta una vertical box la quale fa in
    // modo che gli elementi visualizzati si impilino ordinatamente uno sopra l'altro.
    private final ScrollPane tabScroll = new ScrollPane();
    private final VBox viewBox;

    private final ElementGroupModel egm;
    private final List<GameElementView> gevList = new ArrayList<>();

    /**
     * Public constructor to initialize the ElementGroupModel field, plus attaching the observer (the class
     * itself) to it and to build elementList as a group of elements in bijective correspondence to those
     * contained in the ElementGroupModel. 
     * 
     * @param group
     *         the ElementGroupModel supplied to the ElementGroupView class
     * @param tab
     *         the tab where the element group is going to be visualized
     */
    public ElementGroupView(final ElementGroupModel group, final Tab tab) {
        this.tab = tab;
        this.tab.setContent(tabScroll);
        this.egm = group;
        this.egm.attach(this);
        for (final GameElementModel em : this.egm.getElements()) {
            this.gevList.add(new GameElementView(em, this));
        }
        this.viewBox = new VBox(10);
        this.tabScroll.setContent(viewBox);
        this.tabScroll.setFitToHeight(true);
        this.tabScroll.setFitToWidth(true);
        this.viewBox.getChildren().addAll(gevList);
    }

    /**
     * This method prepares the provided GameElementModel for being displayed.
     * 
     * @param element
     *         to initialize a new GameElementView by supplying it to the class constructor
     * @param parent
     *         the parent node which hosts the GameElementView in the GUI
     * @return
     *         a new GameElementView created from the supplied parameter
     */
    protected GameElementView getGameElementView(final GameElementModel element, final Node parent) {
        final GameElementView res = new GameElementView(element, this);
        res.setPreserveRatio(true);
        res.fitWidthProperty().bind(this.tabScroll.widthProperty());
        return res;
    }

    /**
     * This method receives in input a list of gameElementModel and finds the gameElementView items in gevList
     * that have matching fields of type gameElementModel.
     * 
     * @param searched
     *         the list of gameElementModel we need to find their respective gameElementView
     * @return 
     *         a copy of gevList cleansed of the items that don't match the gameElementModel passed to
     *         this method
     */
    protected List<GameElementView> retrieveGameElementView(final List<GameElementModel> searched) {
        final List<GameElementView> gevCopy = new ArrayList<>(this.getGevList());
        return gevCopy.stream()
                      .filter(e -> !searched.contains(e.getGameElementModel()))
                      .collect(Collectors.toList());
    }

    @Override
    public void notifyChange() {
        final List<GameElementModel> groupElements = new ArrayList<>(this.egm.getElements());
        final List<GameElementModel> viewElements = this.gevList.stream()
                                                                .map(GameElementView::getGameElementModel)
                                                                .collect(Collectors.toList());

        //TODO anche questo fa molto schifo, ma funziona; miglioralo
        final List<GameElementModel> added = new ArrayList<>(groupElements);
        added.removeAll(viewElements);
        final List<GameElementView> addedView = added.stream()
                                                     .map(element -> getGameElementView(element, viewBox))
                                                     .collect(Collectors.toList());
        this.gevList.addAll(addedView);
        this.viewBox.getChildren().addAll(addedView);
        final List<GameElementModel> removed = new ArrayList<>(viewElements);
        removed.removeAll(groupElements);
        final List<GameElementView> removedView = this.viewBox.getChildren().stream()
                                                                            .filter(e -> {
                                                                                return e instanceof GameElementView
                                                                                && removed.contains(((GameElementView) e)
                                                                                .getGameElementModel());
                                                                          }).map(e -> (GameElementView) e)
                                                                            .collect(Collectors.toList());
        this.viewBox.getChildren().removeAll(removedView);
        this.gevList.removeAll(removedView);
    }

    /**
     * To be called when the tab is closed.
     */
    public void removed() {
        this.egm.detach(this);
    }

    /**
     * Closes the tab relative to this ElementGroup.
     */
    public void closeTab() {
        if (this.tab.getTabPane() != null) { //se non è null vuol dire che non è stato l'utente a chiuderlo, ma il model a richiederlo; devo quindi effettivamente rimuovere il tab.
            final EventHandler<Event> handler = this.tab.getOnClosed();
            this.tab.getTabPane().getTabs().remove(this.tab);
            if (null != handler) {
                handler.handle(null);
            }
        }
    }

    /**
     * A getter for the gevList field.
     * 
     * @return the list of gameElementView items
     */
    protected List<GameElementView> getGevList() {
        return this.gevList;
    }

}
