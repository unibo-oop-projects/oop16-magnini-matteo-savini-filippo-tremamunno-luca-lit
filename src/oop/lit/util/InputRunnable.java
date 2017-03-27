package oop.lit.util;

/**
 * A runnable (not for multi-threading) using some sort of input from the user, able to throw an IllegalInputException.
 */
public interface InputRunnable {
    /**
     * @throws IllegalInputException
     *      if user input is not valid
     */
    void run() throws IllegalInputException;
}
