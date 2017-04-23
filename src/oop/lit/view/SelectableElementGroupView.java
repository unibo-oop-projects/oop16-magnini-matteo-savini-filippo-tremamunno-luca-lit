package oop.lit.view;

import oop.lit.model.GameElementModel;
import oop.lit.model.SelectableElementGroupModel;

/**
 * This class differs from ElementGroupView mostly because the objects of type GameElementView
 * which are going to be added must possess the eventHandler that makes selection possible.
 */
public class SelectableElementGroupView extends ElementGroupView {

    /**
     * Having no fields, the class constructor must only supply to its counterpart in the superclass
     * the parameter.
     * 
     * @param group
     *            the ElementGroupModel to be supplied to the constructor of the superclass
     */
    public SelectableElementGroupView(final SelectableElementGroupModel group) {
        super(group);
    }

    @Override
    public GameElementView getGameElement(final GameElementModel element) {
        return new GameElementView(element);
    }

}
