package oop.lit.view;

import javafx.scene.layout.Pane;

/**
 * A request for an input by the user, to be used with an input requester.
 *
 * @param <T> the type of input needed
 */
public interface InputRequest<T> {
    /**
     * @return the pane to be shown to the user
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
