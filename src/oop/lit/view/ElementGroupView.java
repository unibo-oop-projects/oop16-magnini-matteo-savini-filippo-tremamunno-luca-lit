package oop.lit.view;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import oop.lit.model.ElementGroupModel;
import oop.lit.model.GameElementModel;
import oop.lit.util.Observer;

/**
 * A class used to update, in accordance to the Observer pattern, changes brought to groups of
 * objects of type GameElementView. 
 */
public class ElementGroupView implements Observer {

    private Tab tab;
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
     */
    public ElementGroupView(final ElementGroupModel group) {
        this.egm = group;
        this.egm.attach(this);
        this.viewBox = new VBox(10);
        this.tabScroll.setContent(this.viewBox);
        this.tabScroll.setFitToHeight(true);
        this.tabScroll.setFitToWidth(true);
        this.viewBox.getChildren().addAll(this.retrieveImageView(this.gevList));
    }

    /**
     * The Tab element containing the requested element group is initialized here.
     * 
     * @throws IllegalStateException if the Tab has already been initialized
     */
    public void initTab() throws IllegalStateException {
        if (this.tab == null) {
            this.tab = new Tab();
            this.tab.setContent(tabScroll);
            this.notifyChange();
        } else {
            throw new IllegalStateException("L'elemento di tipo Tab è già stato inizializzato!");
        }
    }

    /**
     * This method returns the tab containing the element group, but only if it was correctly
     * initialized, otherwise it throws an exception.
     * 
     * @return a new, correctly initialized Tab
     * 
     * @throws IllegalStateException if the Tab element was not initialized.
     */
    public Tab getTab() throws IllegalStateException {
        if (this.tab == null) {
            throw new IllegalStateException("L'elemento di tipo Tab non è stato inizializzato!");
        }
        return this.tab;
    }

    /**
     * This method prepares the provided GameElementModel for being displayed.
     * 
     * @param element
     *         to initialize a new GameElementView by supplying it to the class constructor
     *
     * @return
     *         a new GameElementView created from the supplied parameter
     */
    protected GameElementView getGameElementView(final GameElementModel element) {
        final GameElementView res = new GameElementView(element, this);
        res.getImageView().setPreserveRatio(true);
        res.getImageView().fitWidthProperty().bind(this.tabScroll.widthProperty());
        return res;
    }

    /**
     * This method receives in input a list of GameElementView, retrieves the ImageView field in
     * each and every one of its items and collects them all in a new list of ImageView. 
     * 
     * @param wrappers
     *         the list of GameElementView we want to extract the ImageViews from
     * @return 
     *         the list of ImageView we were looking for
     */
    protected final List<ImageView> retrieveImageView(final List<GameElementView> wrappers) {
        return wrappers.stream()
                      .map(e -> e.getImageView())
                      .collect(Collectors.toList());
    }

    /**
     * This method receives in input a list of GameElementModel and finds the gameElementView items in gevList
     * that have matching fields of type gameElementModel.
     * 
     * @param searched
     *         the list of gameElementModel we need to find their respective gameElementView
     * @return 
     *         a copy of gevList cleansed of the items that don't match the gameElementModel passed to
     *         this method
     */
    protected final List<GameElementView> retrieveGameElementView(final List<GameElementModel> searched) {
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

        final List<GameElementModel> added = new ArrayList<>(groupElements);
        added.removeAll(viewElements);
        final List<GameElementView> addedView = added.stream()
                                                     .map(element -> getGameElementView(element))
                                                     .collect(Collectors.toList());
        this.gevList.addAll(addedView);
        this.viewBox.getChildren().addAll(this.retrieveImageView(addedView));

        final List<GameElementModel> removed = new ArrayList<>(viewElements);
        removed.removeAll(groupElements);
        final List<GameElementView> removedGEV = this.retrieveGameElementView(removed);
        this.gevList.removeAll(removedGEV);
        this.viewBox.getChildren().removeAll(this.retrieveImageView(removedGEV));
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
