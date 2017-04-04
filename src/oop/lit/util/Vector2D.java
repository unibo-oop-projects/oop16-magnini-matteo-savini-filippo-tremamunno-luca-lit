package oop.lit.util;

/**
 *  A bidimensional vector.
 */
public interface Vector2D {

    /**
     * @return
     *      the x coordinate of this vector.
     */
    double getX();

    /**
     * @return
     *      the x coordinate of this vector.
     */
    double getY();

    /**
     * @return
     *      the vector inverted.
     */
    Vector2D invert();

    /**
     * @param v
     *      the second vector.
     * @return
     *      a new vector, result of the addition between the argument and this vector.
     */
    Vector2D add(Vector2D v);

    /**
     * 
     * @param v
     *      the second vector.
     * @return
     *      a new vector, result of the subtraction between this vector and the argument.
     */
    Vector2D sub(Vector2D v);

    /**
     * @param scalar
     *      the scalar, must be greater than 0;
     * @return
     *      a new vector, result of scaling this by the given scalar.
     * @throws IllegalArgumentException
     *      if the scalar isn't greater than 0.
     */
    Vector2D scale(double scalar);
}
