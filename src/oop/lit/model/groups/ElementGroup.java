package oop.lit.model.groups;

import java.util.List;
import java.util.Optional;

import oop.lit.model.GameElementModel;
import oop.lit.model.elements.GameElement;
import oop.lit.util.Observable;

/**
 * @param <H>
 *         the type of gameElements held
 */
public interface ElementGroup<H extends GameElement> extends Observable {
    /** 
     * @return the unique identifier of this group.
     */
    int getId();

    /**
     * @return all elements contained.
     */
    List<H> getElements();

    /**
     * Adds an element only if not already contained.
     * Notifies observers.
     *
     * @param element
     *      the element to be added.
     *
     * @return
     *      true if the element was added (it was not contained in this)
     *
     * @throws IllegalArgumentException
     *      if the provided element is a DummyElement
     */
    boolean addElement(H element);

    /**
     * Removes an element from this group, without calling its remove method.
     * Notifies observers.
     * @param element
     *      an element to be removed from this group.
     * @return
     *      an optional containing the removed element or an empty optional if there was no such element.
     */
    Optional<H> getAndRemove(GameElementModel element);
    /**
     * Removes an element from the group and the game.
     * Notifies observers.
     * On elements removed by this method will be called the remove method, so they shouldn't be used anymore.
     * If you want to use the element and just remove it from this group use methdo getAndRemove().
     *
     * @param element
     *      the element to be removed.
     *
     * @return
     *      true if the element was removed (it was contained in this).
     */
    boolean removeElement(GameElementModel element);
    //Usando GameElementModel permetto anche di utilizzare eventuali GameElement fittizi, oltre ad avere un migliore incapsulamento

    /**
     * @return
     *      if this group can be shown to the user. If this changes observers will be notified.
     */
    boolean isVisualizable();
    //TODO ElementGroup come classe interna al BoardElementGroup; ha anche modo di cambiare se visualizzabile.
}