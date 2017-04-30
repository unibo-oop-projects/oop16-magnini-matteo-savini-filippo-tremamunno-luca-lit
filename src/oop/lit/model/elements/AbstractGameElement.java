package oop.lit.model.elements;

import java.util.Objects;
import java.util.Optional;

import oop.lit.util.AbstractObservable;

/**
 * A partial implementation of a GameElement, defining getName method.
 * Complete implementations need to implement getActions, getMainAction and getImage methods.
 */
public abstract class AbstractGameElement extends AbstractObservable implements GameElement {
    private final Optional<String> name;

    /**
     * Creates a new AbstractGameElement, assigning it automatically an id not used before.
     * @param name
     *      the name of this element.
     */
    protected AbstractGameElement(final Optional<String> name) {
        Objects.requireNonNull(name);
        this.name = name;
    }

    @Override
    public final Optional<String> getName() {
        return this.name;
    }

    @Override 
    public void removed() {
    }
}
