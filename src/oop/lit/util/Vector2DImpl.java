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

    @Override
    public double getAngle(final Vector2D origin, final Vector2D destination) {
        /*
         * The formula below is : angle = arcos( (a^2 + b^2 - c^2) / 2ab ).
         * Where angle is the angle in front of c and a, b, c are the sides of the triangle.
         */
        final double angle = Math.acos((Math.pow(getDistance(this, origin), 2)
                + Math.pow(getDistance(this, destination), 2)
                - Math.pow(getDistance(origin, destination), 2))
                / (2 * getDistance(this, origin) * getDistance(this, destination)));

        if (isPositiveAngle(this, origin, destination)) {
            return Math.toDegrees(angle);
        } else {
            return Math.toDegrees(angle - Math.PI);
        }
    }

    /*
     * Return the distance between two points.
     */
    private double getDistance(final Vector2D a, final Vector2D b) {
        return Math.sqrt(Math.pow(a.getX() - b.getX(), 2) + Math.pow(a.getY() - b.getY(), 2));
    }

    /*
     * Check if the angle is positive or negative.
     * You really don't want to know how it works in detail.
     */
    private static Boolean isPositiveAngle(final Vector2D center, final Vector2D origin, final Vector2D destination) {
        final Vector2D realOrigin = new Vector2DImpl(origin.getX(), origin.getY()).sub(center);
        final Vector2D realDestination = new Vector2DImpl(destination.getX(), destination.getY()).sub(center);
        final double a = (-realOrigin.getY()) / realOrigin.getX();

        if (realOrigin.getX() > 0 && -realDestination.getY() < a * realDestination.getX()) {
            return true;
        }

        if (realOrigin.getX() < 0 && -realDestination.getY() > a * realDestination.getX()) {
            return true;
        }

        return false;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp;
        temp = Double.doubleToLongBits(x);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(y);
        result = prime * result + (int) (temp ^ (temp >>> 32));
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
        if (!(obj instanceof Vector2DImpl)) {
            return false;
        }
        final Vector2DImpl other = (Vector2DImpl) obj;
        return (Double.doubleToLongBits(x) == Double.doubleToLongBits(other.x)) && (Double.doubleToLongBits(y) == Double.doubleToLongBits(other.y));
    }

    @Override
    public String toString() {
        return "Vector2D [x=" + x + ", y=" + y + "]";
    }
}
