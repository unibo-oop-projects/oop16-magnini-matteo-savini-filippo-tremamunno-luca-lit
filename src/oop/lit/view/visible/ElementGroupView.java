package oop.lit.view.visible;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.layout.VBox;
import oop.lit.model.ElementGroupModel;
import oop.lit.model.GameElementModel;
import oop.lit.util.Observer;
import oop.lit.view.fundamentals.GameElementView;

/**
 * A class used to update, in accordance to the Observer pattern, changes brought to groups of
 * objects of type GameElementView. 
 */
public class ElementGroupView implements Observer {

    private final Tab tab;
    // Per maggiore chiarezza, il tab contiene al suo interno uno scrollPane che gli permette di allungarsi
    // in profondit‡ a piacimento, mentre lo scrollPane contiene a sua volta una vertical box la quale fa in
    // modo che gli elementi visualizzati si impilino ordinatamente uno sopra l'altro.
    private final ScrollPane tabScroll = new ScrollPane();
    private final VBox viewBox;

    private final ElementGroupModel egm;
    private final List<GameElementView> gevList;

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
        this.gevList = this.egm.getElements().stream()
                                             .map(GameElementView::new)
                                             .collect(Collectors.toList());
        this.viewBox = new VBox(this.gevList.size()); //Non ha senso quello che hai scritto... perch√® la separazione tra 2 immagini in verticale dovrebbe essere la dimensione di una lista?
        this.tabScroll.setContent(viewBox);
        this.tabScroll.setFitToHeight(true);
        this.viewBox.setFillWidth(true);
        this.viewBox.getChildren().addAll(gevList);
    }

    /**
     * This method prepares the provided GameElementModel for being displayed.
     * 
     * @param element
     *         to initialize a new GameElementView by supplying it to the class constructor
     * @return
     *         a new GameElementView created from the supplied parameter
     */
    protected GameElementView getGameElement(final GameElementModel element) {
        return new GameElementView(element);
    }

    @Override
    public void notifyChange() {
        final List<GameElementModel> groupElements = new ArrayList<>(egm.getElements());
        final List<GameElementModel> viewElements = gevList.stream().map(GameElementView::getGameElementModel).collect(Collectors.toList());

        //TODO anche questo fa molto schifo, ma funziona; miglioralo
        final List<GameElementModel> added = new ArrayList<>(groupElements);
        added.removeAll(viewElements);
        final List<GameElementView> addedView = added.stream()
                .map(this::getGameElement) //se faccio il new mi perdo override di getGameElement; !ATTENTO!
                .collect(Collectors.toList());
        this.gevList.addAll(addedView);
        this.viewBox.getChildren().addAll(addedView);
        final List<GameElementModel> removed = new ArrayList<>(viewElements);
        removed.removeAll(groupElements);
        final List<GameElementView> removedView = this.viewBox.getChildren().stream()
                .filter(e -> {
                    return e instanceof GameElementView && removed.contains(((GameElementView) e).getGameElementModel());
                }).map(e -> (GameElementView) e).collect(Collectors.toList());
        this.viewBox.getChildren().removeAll(removedView);
        this.gevList.removeAll(removedView);
        /*
        // This method is called exclusively when the ElementGroupList undergo a change (addition or removal)
        // The first step of this method will use copies of the two lists (the one of GameElementModel objects
        // and the one of GameElementView objects to prevent possible data losses.
        final List<GameElementModel> fromGroupList = this.egm.getElements();
        final List<GameElementView> gevCopy = new ArrayList<>(this.gevList);
        final List<GameElementModel> fromViewList = gevCopy.stream()
                                                           .map(GameElementView::getGameElementModel)
                                                           .collect(Collectors.toList());
        // I now have to find out if there's any discrepancy between the two lists, since their elements are
        // supposed to be in bijective correspondence. If there are, the method updates the lists.
        if (fromViewList.size() > fromGroupList.size()) {
            // I first have to get the sub-list of elements in (the copy of) gevList who do not have a counterpart
            // in egm. Once I've found it, I turn its entries in objects of type GameElementView and remove them
            // from gevList and the tab.
            fromViewList.removeAll(fromGroupList);
            final List<GameElementView> temp = fromViewList.stream()
                                                           .map(GameElementView::new)
                                                           .collect(Collectors.toList());
            this.gevList.removeAll(temp);
            this.viewBox.getChildren().removeAll(temp);
        } else {
            // Same as above, with the difference that I must now find the elements in the egm group that do not
            // have a counterpart in gevList (i.e. not yet displayed). Once I get that sub-list, the method will
            // have to add its elements to gevList and the tab.
            fromGroupList.removeAll(fromViewList);
            this.gevList.addAll(fromGroupList.stream()
                                             .map(GameElementView::new)
                                             .collect(Collectors.toList()));
            this.viewBox.getChildren().addAll(fromGroupList.stream()
                                                           .map(GameElementView::new)
                                                           .collect(Collectors.toList()));
        }
        */
    }

    /**
     * The method removes the tab where the group is shown from the graphic interface and detaches the
     * observer (the class itself) from the ElementGroupModel.
     */
    public void delete() {
        this.closeTab(this.tab);
        this.egm.detach(this);
    }

    // Un metodo privato per gestire l'eliminazione del tab dal TabPane in modo dinamico.
    private void closeTab(final Tab tab) { //TODO Devi cavarlo anche dal model!
        final EventHandler<Event> handler = tab.getOnClosed();
        if (null != handler) {
            handler.handle(null);
        } else {
            tab.getTabPane().getTabs().remove(tab);
        }
    }

}
