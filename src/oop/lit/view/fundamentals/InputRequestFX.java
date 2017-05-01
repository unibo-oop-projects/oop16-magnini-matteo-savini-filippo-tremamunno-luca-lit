package oop.lit.view.fundamentals;

import javafx.scene.layout.Pane;
import oop.lit.util.InputRequest;

/**
 * An input request using javafx to ask user for input.
 *
 * @param <T> the type of input needed
 */
public interface InputRequestFX<T> extends InputRequest<T> {
    /**
     * @return a javafx pane containing all nodes necessary to the user for providing the input
     */
    Pane getFXPane();
}
