package oop.lit.model.game;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import oop.lit.model.GameElementModel;
import oop.lit.model.elements.GameElement;
import oop.lit.util.AbstractObservable;

/**
 * A partial implementation of an ElementGroup.
 * Complete implementantions need only to implement the "wrap" method.
 * @param <I>
 *         the type of gameElements that can be added
 * @param <H>
 *         the type of gameElements held
 */
public abstract class AbstractElementGroup<I extends GameElement, H extends GameElement> extends AbstractObservable implements ElementGroup<I, H> {
    private final List<H> elements;

    /**
     * Creates an empty ElementGroup.
     */
    public AbstractElementGroup() {
        this.elements = new ArrayList<>();
    }

    /**
     * Creates an ElementGroup containing the specified elements.
     *
     * @param initialElements
     *      the elements this group will contain initially.
     */
    public AbstractElementGroup(final List<? extends I> initialElements) {
        this.elements = initialElements.stream().map(i -> wrap(i)).collect(Collectors.toList());
    }

    /**
     * Obtain the element to be stored from an element that can be added.
     * @param element
     *      an element to which was asked to be added to this.
     * @return
     *      the element to be stored.
     */
    protected abstract H wrap(I element);

    @Override
    public List<H> getElements() {
        return new ArrayList<>(this.elements);
    }

    @Override
    public boolean addElement(final I element) {
        if (this.elements.contains(element)) {
            return false;
        } else {
            this.elements.add(this.wrap(element));
            //TODO potrebbe causare problemi?
            this.notifyObservers();
            return true;
        }
    }

    @Override
    public boolean removeElement(final GameElementModel element) {
        final boolean result = this.elements.remove(element);
        if (result) {
            this.notifyObservers();
        }
        return result;
    }

}
