package oop.lit.util;

/**
 * An exception to be thrown if inputs inserted by the user are invalid.
 */
public class IllegalInputException extends Exception {
    /**
     * 
     */
    private static final long serialVersionUID = 7106987166875828268L;

    /**
     * @param message
     *      why this exception was thrown.
     */
    public IllegalInputException(final String message) {
        super(message);
    }
}
