package oop.lit.model.simplegame.elements.builders;

import oop.lit.model.simplegame.SimpleBoard;
import oop.lit.model.simplegame.elements.BasicSBE;
import oop.lit.model.simplegame.elements.BasicSBEImpl;
import oop.lit.model.simplegame.elements.actions.BasicSBEActionFactory;
import oop.lit.model.util.images.ImageLoader.ModelImage;
import oop.lit.util.Vector2D;

/**
 * A BasicSBE builder.
 */
public class BasicSBEBuilder {
    private final SimpleBuilderCommonData sb = new SimpleBuilderCommonData();
    private boolean used; //= false;
    private final SimpleBoard board;
    private final BasicSBEActionFactory actionFactory;

    /**
     * @param board
     *      the board the built element belongs to.
     * @param actionFactory
     *      the action factory for the built element.
     */
    public BasicSBEBuilder(final SimpleBoard board, final BasicSBEActionFactory actionFactory) {
        this.board = board;
        this.actionFactory = actionFactory;
    }

    /**
     * Sets the name of the element that will be created;
     * if this is not set the element will have no name.
     * @param name
     *      the name of the element.
     * @return this
     */
    public BasicSBEBuilder setName(final String name) {
        sb.setName(name);
        return this;
    }
    /**
     * Sets the initial position of the element that will be created;
     * if this is not set the element will have a default position.
     * @param position
     *      the initial position of the element.
     * @return this
     */
    public BasicSBEBuilder setPosition(final Vector2D position) {
        sb.setPosition(position);
        return this;
    }
    /**
     * Sets the initial size of the element that will be created;
     * if this is not set, but an image was the element size will depend on the image size.
     * If neither this nor the image are set the element will have a default size.
     * @param size
     *      the initial size of the element.
     * @return this
     */
    public BasicSBEBuilder setSize(final Vector2D size) {
        sb.setSize(size);
        return this;
    }
    /**
     * Sets the initial rotation of the element that will be created;
     * if this is not set the element will have a default rotation.
     * @param rotation
     *      the initial rotation of the element.
     * @return this
     */
    public BasicSBEBuilder setRotation(final Double rotation) {
        sb.setRotation(rotation);
        return this;
    }
    /**
     * Sets the image of the element that will be created;
     * if this is not set the element will have a default image, chosen by the view.
     * @param image
     *      the image of the element.
     * @return this
     */
    public BasicSBEBuilder setImage(final ModelImage image) {
        sb.setImage(image);
        return this;
    }

    /**
     * Builds the element using the specified parameters.
     * @return
     *      the element.
     * @throws IllegalStateException
     *      if the builder has been already used.
     */
    public BasicSBE build() {
        if (this.used) {
            throw new IllegalStateException("Builder already used");
        }
        this.used = true;
        return new BasicSBEImpl(sb.getName(), sb.getPosition(), sb.getSize(), sb.getRotation(), sb.getImage(), this.board,
                this.actionFactory);
    }
}
