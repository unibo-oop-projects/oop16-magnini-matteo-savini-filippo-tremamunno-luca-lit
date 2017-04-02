package oop.lit.util;

import javafx.scene.layout.Pane;

/**
 * A request for an input by the user.
 *
 * @param <T> the type of input needed
 */
public interface InputRequest<T> {
    //TODO divisibile in inputRequest e InputRequestView
    /**
     * @return  a description of what the input will be used for
     */
    String getLabel();

    /**
     * @return a javafx pane containing all nodes necessary to the user for providing the input
     */
    Pane getPane();

    /**
     * stores the value inserted by the user.
     */
    void storeValue();

    /**
     * 
     * @return the stored value.
     */
    T getStoredValue();
}
