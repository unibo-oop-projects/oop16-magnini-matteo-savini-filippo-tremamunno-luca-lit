package oop.lit.view;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javafx.scene.Node;
import javafx.scene.control.Tab;
import oop.lit.controller.base.AbstractSelection;
import oop.lit.model.GameElementModel;
import oop.lit.model.SelectableElementGroupModel;

/**
 * This class differs from ElementGroupView mostly because the objects of type GameElementView
 * which are going to be added must possess the EventHandler that makes selection possible.
 */
public class SelectableElementGroupView extends ElementGroupView {
    private final SelectableElementGroupModel gm;
    private final AbstractSelection select;

    /**
     * The class constructor has to supply the parameter of type SelectableElementGroupModel (which extends
     * ElementGroupModel, so there are no compatibility problems) to its counterpart in the superclass and
     * initialize the field of type Selection.
     * 
     * @param group
     *         the ElementGroupModel to be supplied to the constructor of the superclass
     * @param tab
     *         the tab where the element group is going to be visualized
     * @param selection
     *         the instance of Selection that gives the class access to the method that allows
     *         us to attach the relative EventHandler
     */
    public SelectableElementGroupView(final SelectableElementGroupModel group, 
                                      final Tab tab, final AbstractSelection selection) {
        super(group, tab);
        this.gm = group;
        this.select = selection;
    }

    @Override
    public void notifyChange() {
        super.notifyChange();

        for (final GameElementView gev : super.getGevList()) {
            gev.setSelectionBorder(false);
        }
        final List<GameElementView> toSelect = this.retrieveGameElementView(this.gm.getSelected());
        for (final GameElementView gev : toSelect) {
            gev.setSelectionBorder(true);
        }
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
        final List<GameElementView> gevCopy = new ArrayList<>(super.getGevList());
        return gevCopy.stream()
                      .filter(e -> !searched.contains(e.getGameElementModel()))
                      .collect(Collectors.toList());
    }

    // The method in ElementGroupView must be overridden so that it doesn't just return a new, bare-bones
    // GameElementView, but rather one with the required eventHandlers attached.
    @Override
    public GameElementView getGameElementView(final GameElementModel element, final Node parent) {
        final GameElementView selectableGEV = new GameElementView(element, this);
        select.makeSourceSelectable(selectableGEV);
        return selectableGEV;
    }

    /**
     * A getter for the model of this view.
     * 
     * @return gm
     *         the SelectableElementGroupModel
     */
    public SelectableElementGroupModel getGroupModel() {
        return this.gm;
    }

}