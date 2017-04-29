package oop.lit.model.groups;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import oop.lit.model.GameElementModel;
import oop.lit.model.elements.GameElement;
import oop.lit.util.AbstractObservable;

/**
 * A partial implementation of an ElementGroup.
 * Complete implementantions need only to implement the "wrap" method.
 * @param <H>
 *         the type of gameElements held
 */
public class ElementGroupImpl<H extends GameElement> extends AbstractObservable implements ElementGroup<H> {
    private final List<H> elements;
    /**
     * Creates an empty ElementGroup.
     */
    public ElementGroupImpl() {
        this(Collections.emptyList());
    }

    /**
     * Creates an ElementGroup containing the specified elements.
     *
     * @param initialElements
     *      the elements this group will contain initially.
     */
    public ElementGroupImpl(final List<? extends H> initialElements) {
        this.elements = new ArrayList<>(initialElements);
    }

    @Override
    public List<H> getElements() {
        return new ArrayList<>(this.elements);
    }

    @Override
    public boolean addElement(final H element) {
        if (this.elements.contains(element)) {
            return false;
        } else {
            this.elements.add(element);
            //TODO potrebbe causare problemi?
            this.notifyObservers();
            return true;
        }
    }

    @Override
    public boolean removeElement(final GameElementModel element) {
        if (this.elements.remove(element)) {
            this.notifyObservers();
            return true;
        }
        return false;
    }

    @Override
    public boolean isVisualizable() {
        return true;
    }
}
