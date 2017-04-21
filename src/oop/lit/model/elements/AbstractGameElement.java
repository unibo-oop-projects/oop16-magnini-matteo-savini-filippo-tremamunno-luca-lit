package oop.lit.model.elements;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import oop.lit.util.AbstractObservable;

/**
 * A partial implementation of a GameElement, overriding equals method.
 * Complete implementations need to implement getActions, getMainAction and getImage methods.
 */
public abstract class AbstractGameElement extends AbstractObservable implements GameElement {
    private static final AtomicInteger CURR_ID = new AtomicInteger(0);
    private final int id;
    private final Optional<String> name;

    /**
     * Creates a new AbstractGameElement, assigning it automatically an id not used before.
     * @param name
     *      the name of this element, can be null.
     */
    public AbstractGameElement(final String name) {
        this.id = CURR_ID.getAndIncrement();
        this.name = Optional.ofNullable(name);
    }


    @Override
    public final int getId() {
        return this.id;
    }

    @Override
    public final Optional<String> getName() {
        return this.name;
    }

    @Override 
    public void remove() {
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
        if (!(obj instanceof AbstractGameElement) && !(obj instanceof DummyElement)) {
            return false;
        }
        return this.id == ((GameElement) obj).getId();
    }
}
