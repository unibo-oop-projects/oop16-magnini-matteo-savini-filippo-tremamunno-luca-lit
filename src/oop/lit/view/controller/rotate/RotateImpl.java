package oop.lit.view.controller.rotate;

import javafx.event.EventHandler;
import javafx.scene.Cursor;
import javafx.scene.input.MouseEvent;
import oop.lit.controller.Controller;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.BoardElementView;

/**
 * Completed implementation of all abstract methods.
 */
public class RotateImpl extends AbstractRotate {

    private final Controller controller;
    private Vector2D origin = new Vector2DImpl();
    private Vector2D destination = new Vector2DImpl();

    /**
     * @param controller
     *            Controller.
     */
    public RotateImpl(final Controller controller) {
        super();
        this.controller = controller;
    }

    @Override
    protected EventHandler<MouseEvent> getOnMousePressed(final BoardElementView bev) {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                origin = new Vector2DImpl(e.getX(), e.getY());
                destination = origin; /* For security business */
                bev.getCircle().setCursor(Cursor.CLOSED_HAND);
                bev.setResize(false);

                e.consume();
            }
        };
    }

    @Override
    protected EventHandler<MouseEvent> getOnMouseReleased(final BoardElementView bev) {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                bev.getCircle().setCursor(Cursor.DEFAULT);
                bev.setResize(true);

                e.consume();
            }
        };
    }

    @Override
    protected EventHandler<MouseEvent> getOnMouseDragged(final BoardElementView bev) {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {

                destination = new Vector2DImpl(e.getX(), e.getY());
                if (!destination.isVeryNearby(bev.getPosition())) {
                    controller.getTransforms().rotateSelected((bev.getPosition().getAngle(origin, destination)));
                }
                origin = new Vector2DImpl(bev.getCircle().getCenterX(), bev.getCircle().getCenterY());

                e.consume();
            }
        };
    }

}
