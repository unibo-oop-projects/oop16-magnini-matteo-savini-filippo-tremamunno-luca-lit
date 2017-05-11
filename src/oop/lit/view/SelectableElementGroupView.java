package oop.lit.view;

import javafx.scene.Node;
import javafx.scene.control.Tab;
import oop.lit.controller.base.AbstractSelection;
import oop.lit.model.GameElementModel;
import oop.lit.model.GroupViewerModel;
import oop.lit.model.SelectableElementGroupModel;

/**
 * This class differs from ElementGroupView mostly because the objects of type GameElementView
 * which are going to be added must possess the EventHandler that makes selection possible.
 */
public class SelectableElementGroupView extends ElementGroupView {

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
     * @param viewer
     *         the element holding the groups that need to be shown
     */
    public SelectableElementGroupView(final SelectableElementGroupModel group, 
                                      final Tab tab, final GroupViewerModel viewer, 
                                      final AbstractSelection selection) {
        super(group, tab, viewer);
        this.select = selection;
    }

    // The method in ElementGroupView must be overridden so that it doesn't just return a new, bare-bones
    // GameElementView, but rather one with the required eventHandlers attached.
    @Override
    public GameElementView getGameElementView(final GameElementModel element, final Node parent) {
        final GameElementView selectableGEV = new GameElementView(element, this);
        select.makeSourceSelectable(selectableGEV);
        return selectableGEV;
    }

}