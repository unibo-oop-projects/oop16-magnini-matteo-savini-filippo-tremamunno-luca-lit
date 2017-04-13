package oop.lit.model.game;

import java.util.List;

import oop.lit.model.GameElementModel;
import oop.lit.model.elements.GameElement;
import oop.lit.util.Observable;

/**
 * @param <I>
 *         the type of gameElements that can be added
 * @param <H>
 *         the type of gameElements held
 */
public interface ElementGroup<I extends GameElement, H extends GameElement> extends Observable {

    /**
     * @return all elements contained.
     */
    List<H> getElements();

    /**
     * Adds an element only if not already contained.
     * Should notify observers.
     *
     * @param element
     *      the element to be added.
     *
     * @return
     *      true if the element was added (it was not contained in this)
     */
    boolean addElement(I element);

    /**
     * Removes an element.
     * Should notify observers.
     *
     * @param element
     *      the element to be removed.
     *
     * @return
     *      true if the element was removed (it was contained in this).
     */
    boolean removeElement(GameElementModel element);
    //Usando GameElementModel permetto anche di utilizzare eventuali GameElement fittizi, oltre ad avere un migliore incapsulamento

}