package oop.lit.model.elements;

import java.util.Optional;

import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;

/**
 * A partial implementation of a BoardElement.
 * Complete implementations need to implement getActions, getMainAction, getImage, canMove, canScale and canRotate methods.
 */
public abstract class AbstractBoardElement extends AbstractGameElement implements BoardElement {
    /**
     * 
     */
    private static final long serialVersionUID = 9134953918367122768L;
    private static final Vector2D DEFAULT_POSITION = new Vector2DImpl(0, 0);
    private static final Vector2D DEFAULT_SIZE = new Vector2DImpl(1, 1);
    private static final double DEFAULT_ROTATION = 0;

    private Vector2D position;
    private Vector2D size;
    private double rotation;

    /**
     * @param name
     *      the name of this element.
     * @param initialPosition
     *      the initial position of this board element. If the optional is empty a default value will be used.
     * @param initialSize
     *      the initial size of this board element. If the optional is empty a default value will be used.
     * @param initialRotation
     *      the initial rotation of this board element. If the optional is empty a default value will be used.
     */
    protected AbstractBoardElement(final Optional<String> name, final Optional<Vector2D> initialPosition,
            final Optional<Vector2D> initialSize, final Optional<Double> initialRotation) {
        super(name);
        this.position = initialPosition.orElse(DEFAULT_POSITION);
        this.size = initialSize.orElse(DEFAULT_SIZE);
        this.rotation = initialRotation.orElse(DEFAULT_ROTATION);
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
