package oop.lit.util;

/**
 * An object that notifies all attached observers when this changes.
 */
public interface Observable {
    /**
     * Adds an observer.
     * Holds a weak reference of the observed object.
     *
     * @param o
     *      an object that will be notified when this changes.
     */
    void attach(Observer o);
    //TODO tengo una weak reference perché così se per esempio un boardElement viene spostato dalla Board ad una PlayerHand il BoardElementView relativo muore

    /**
     * Removes an observer.
     *
     * @param o
     *      an object that does not want to be notified anymore.
     */
    void detach(Observer o);
}
