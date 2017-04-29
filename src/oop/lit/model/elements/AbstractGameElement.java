package oop.lit.model.elements;

import java.util.List;
import java.util.Optional;

import javafx.scene.image.Image;
import oop.lit.model.util.WrappedImage;
import oop.lit.util.AbstractObservable;

/**
 * A partial implementation of a GameElement, overriding equals method.
 * Complete implementations need to implement getActions and getMainAction methods.
 */
public abstract class AbstractGameElement extends AbstractObservable implements GameElement {
    private final Optional<String> name;

    /**
     * Creates a new AbstractGameElement, assigning it automatically an id not used before.
     * @param name
     *      the name of this element.
     */
    public AbstractGameElement(final Optional<String> name) {
        this.name = name;
    }

    @Override
    public final Optional<String> getName() {
        return this.name;
    }

    @Override 
    public void removed() {
    }

    @Override
    public Image getImage() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<WrappedImage> getNeededImages() {
        // TODO Auto-generated method stub
        return null;
    }
}
