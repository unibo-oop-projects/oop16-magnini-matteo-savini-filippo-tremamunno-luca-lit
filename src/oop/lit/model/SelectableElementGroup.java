package oop.lit.model;

import java.util.List;

import oop.lit.util.Observable;

/**
 * A group of GameElements. Elements may be selected, and actions can be performed on selected elements.
 * @param <T>
 *      the type of the elements
 */
public interface SelectableElementGroup<T extends GameElement> extends Observable {
    /**
     * @return a list containing all elements held.
     */
    List<T> getElements();

    /**
     * Adds an element.
     * Should notify observers.
     *
     * @param element
     *      the element to be added.
     */
    void addElement(T element);

    /**
     * Removes an element.
     * Should notify observers.
     *
     * @param element
     *      the element to be removed.
     */
    void removeElement(GameElement element);
    //TODO equals dovrebbe usare instanceof, quindi posso rimuovere più semplicemente gli elementi (anche con gameElement fittizio)

    /**
     * Adds an element to the selection.
     * Should notify observers.
     *
     * @param element
     *      the element to be selected.
     *
     * @throws IllegalArgumentException
     *      if there is no such element
     */
    void select(T element);
    //TODO qua cosa usare? GameElement o T?

    /**
     * Removes all elements from selection.
     */
    void clearSelection();

    /**
     * @return all selected board elements
     */
    List<T> getSelected();

    /**
     * @return a list of action that can be performed by the selected elements
     */
    List<Action> getSelectedActions();
}
