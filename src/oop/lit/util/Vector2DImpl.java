package oop.lit.util;

/**
 * An implemented bidimentional vector.
 */
public class Vector2DImpl implements Vector2D {

    private final double x;
    private final double y;

    /**
     * Default constructor that set x and y to 0.
     */
    public Vector2DImpl() {
        super();
        this.x = 0;
        this.y = 0;
    }

    /**
     * Constructor.
     * @param x
     *      coordinates.
     * @param y
     *      coordinates.
     */
    public Vector2DImpl(final double x, final double y) {
        super();
        this.x = x;
        this.y = y;
    }

    @Override
    public double getX() {
        return x;
    }

    @Override
    public double getY() {
        return y;
    }

    @Override
    public Vector2D invert() {
        return new Vector2DImpl(-this.getX(), -this.getY());
    }

    @Override
    public Vector2D add(final Vector2D v) {
        return new Vector2DImpl(x + v.getX(), y + v.getY());
    }

    @Override
    public Vector2D sub(final Vector2D v) {
        return this.add(v.invert());
    }

    @Override
    public Vector2D scale(final double scalar) {
        if (scalar < 0) {
            throw new IllegalArgumentException();
        }
        return new Vector2DImpl(this.x * scalar, this.y * scalar);
    }
}
