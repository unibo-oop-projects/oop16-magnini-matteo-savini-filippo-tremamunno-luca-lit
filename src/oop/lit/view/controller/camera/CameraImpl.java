package oop.lit.view.controller.camera;

import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

/**
 * A Camera Implementation.
 */
public class CameraImpl implements Camera {

    @Override
    public void editCamera(final Scene s) {
        s.setOnKeyTyped(getOnKeyTyped());
    }

    private EventHandler<KeyEvent> getOnKeyTyped() {
        return new EventHandler<KeyEvent>() {

            @Override
            public void handle(final KeyEvent e) {
                if (e.getCode().equals(KeyCode.W)) {
                    // TODO
                }
                if (e.getCode().equals(KeyCode.A)) {
                    // TODO
                }
                if (e.getCode().equals(KeyCode.S)) {
                    // TODO
                }
                if (e.getCode().equals(KeyCode.D)) {
                    // TODO
                }
                e.consume();
            }
        };
    }
}
