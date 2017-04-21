package oop.lit.model.groups;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import oop.lit.model.GameElementModel;
import oop.lit.model.elements.DummyElement;
import oop.lit.model.elements.GameElement;
import oop.lit.util.AbstractObservable;

/**
 * A partial implementation of an ElementGroup.
 * Complete implementantions need only to implement the "wrap" method.
 * @param <H>
 *         the type of gameElements held
 */
public class ElementGroupImpl<H extends GameElement> extends AbstractObservable implements ElementGroup<H> {
    private static final AtomicInteger CURR_ID = new AtomicInteger();
    private final List<H> elements;
    private final int id = CURR_ID.getAndIncrement();
    /**
     * Creates an empty ElementGroup.
     */
    public ElementGroupImpl() {
        this.elements = new ArrayList<>();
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
    public int getId() {
        return this.id;
    }

    @Override
    public List<H> getElements() {
        return new ArrayList<>(this.elements);
    }

    @Override
    public boolean addElement(final H element) {
        if (element instanceof DummyElement) {
            throw new IllegalArgumentException("can't add DummyElements to group");
        }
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
    public Optional<H> getAndRemove(final GameElementModel element) {
        final int index = this.elements.indexOf(element);
        if (index == -1) {
            return Optional.empty();
        }
        final Optional<H> res = Optional.of(this.elements.remove(index));
        this.notifyObservers();
        return res;
    } 

    @Override
    public boolean removeElement(final GameElementModel element) {
        final int index = this.elements.indexOf(element);
        if (index == -1) {
            return false;
        }
        this.elements.remove(index).remove();
        this.notifyObservers();
        return true;
    }

    @Override
    public boolean isVisualizable() {
        return true;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + this.id;
        return result;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof ElementGroupImpl<?>)) {
            return false;
        }
        return this.id == ((ElementGroupImpl<?>) obj).getId();
    }
}
