package oop.lit.model.simplegame.elements.builders;

import java.util.Objects;
import java.util.Optional;

import oop.lit.model.simplegame.SimpleBoard;
import oop.lit.model.simplegame.elements.FlippableSBE;
import oop.lit.model.simplegame.elements.FlippableSBEImpl;
import oop.lit.model.simplegame.elements.actions.FlippableSBEActionFactory;
import oop.lit.model.util.images.ImageLoader.ModelImage;
import oop.lit.util.Vector2D;

/**
 * A FlippableSBE builder.
 */
public class FlippableSBEBuilder {
    private final SimpleBuilderCommonData sb = new SimpleBuilderCommonData();
    private boolean used; //= false;
    private final SimpleBoard board;
    private final FlippableSBEActionFactory actionFactory;
    private Optional<ModelImage> backFace = Optional.empty();

    /**
     * @param board
     *      the board the built element belongs to.
     * @param actionFactory
     *      the action factory for the built element.
     */
    public FlippableSBEBuilder(final SimpleBoard board, final FlippableSBEActionFactory actionFactory) {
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
    public FlippableSBEBuilder setName(final String name) {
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
    public FlippableSBEBuilder setPosition(final Vector2D position) {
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
    public FlippableSBEBuilder setSize(final Vector2D size) {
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
    public FlippableSBEBuilder setRotation(final Double rotation) {
        sb.setRotation(rotation);
        return this;
    }
    /**
     * Sets the image of the front face of the element that will be created;
     * if this is not set the element will have a default image, chosen by the view.
     * @param image
     *      the image of the element's front face.
     * @return this
     */
    public FlippableSBEBuilder setFrontImage(final ModelImage image) {
        sb.setImage(image);
        return this;
    }
    /**
     * Sets the image of the back face of the element that will be created;
     * if this is not set the element will have a default image, chosen by the view.
     * @param image
     *      the image of the element's back face.
     * @return this
     */
    public FlippableSBEBuilder setBackImage(final ModelImage image) {
        Objects.requireNonNull(image);
        this.backFace = Optional.of(image);
        return this;
    }

    /**
     * Builds the element using the specified parameters.
     * @return
     *      the element.
     * @throws IllegalStateException
     *      if the builder has been already used.
     */
    public FlippableSBE build() {
        if (this.used) {
            throw new IllegalStateException("Builder already used");
        }
        this.used = true;
        return new FlippableSBEImpl(sb.getName(), sb.getPosition(), sb.getSize(), sb.getRotation(), sb.getImage(),
                this.backFace, this.board, this.actionFactory);
    }
}
