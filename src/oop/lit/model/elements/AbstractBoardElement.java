package oop.lit.model.elements;

import java.util.Optional;

import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;

/**
 * A partial implementation of a BoardElement.
 * Complete implementations need to implement getActions, getMainAction, getImage, canMove, canScale and canRotate methods.
 */
public abstract class AbstractBoardElement extends AbstractGameElement implements BoardElement {
    private Vector2D position = new Vector2DImpl(0, 0);
    private Vector2D size = new Vector2DImpl(1, 1); //TODO deve essere sulla base dell'immagine.
    private double rotation;
    /**
     * @param name
     *      the name of this element.
     */
    public AbstractBoardElement(final Optional<String> name) {
        super(name);
    }

    @Override
    public Vector2D getPosition() {
        return this.position;
    }

    @Override
    public Vector2D getSize() {
        return this.size;
    }

    @Override
    public double getRotation() {
        return this.rotation;
    }

    @Override
    public void move(final Vector2D delta) {
        this.position = this.position.add(delta);
        this.notifyObservers();
    }

    @Override
    public void scale(final double scalar) {
        this.size = this.size.scale(scalar);
        this.notifyObservers();
    }

    @Override
    public void rotate(final double angle) {
        this.rotation += angle;
        this.rotation %= 360;
        if (this.rotation < 0) {
            this.rotation += 360;
        }
        this.notifyObservers();
    }
}
