package oop.lit.model;

import java.util.Collections;
import java.util.List;

import oop.lit.model.game.ElementGroup;
import oop.lit.util.Observable;
import oop.lit.util.Observer;

/**
 * A wrapper class for ElementGroup, hiding unnecessary methods to view and controller.
 * Notifies observers when contained elements change.
 */
public class ElementGroupModel implements Observable {
    private final ElementGroup<?, ? extends GameElementModel> group;
    /**
     * @param group
     *      the group to be wrapped
     */
    public ElementGroupModel(final ElementGroup<?, ? extends GameElementModel> group) {
        this.group = group;
    }

    /**
     * Adds an observer.
     * Holds a weak reference of the observed object.
     *
     * @param o
     *      an object that will be notified when this changes.
     */
    @Override
    public void attach(final Observer o) {
        group.attach(o);
    }
    /**
     * Removes an observer.
     *
     * @param o
     *      an object that does not want to be notified anymore.
     */
    @Override
    public void detach(final Observer o) {
        group.detach(o);
    }

    /**
     * @return a unmodifiablelist containing all the elements in this group
     * @see oop.lit.model.game.ElementGroup#getElements()
     */
    public List<GameElementModel> getElements() {
        return Collections.unmodifiableList(group.getElements());
    }

}
