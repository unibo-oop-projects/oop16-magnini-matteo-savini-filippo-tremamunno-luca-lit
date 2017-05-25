package oop.lit.view.controller.rotate;

import javafx.event.EventHandler;
import javafx.geometry.Bounds;
import javafx.scene.Cursor;
import javafx.scene.input.MouseEvent;
import oop.lit.controller.Controller;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.BoardElementView;
import oop.lit.view.controller.Status;

/**
 * Completed implementation of all abstract methods.
 */
public class RotateImpl extends AbstractRotate {

    private final Controller controller;
    private final Status status;
    private Vector2D origin = new Vector2DImpl();
    private Vector2D destination = new Vector2DImpl();

    /**
     * @param controller
     *            Controller.
     * @param status
     *            Status.
     */
    public RotateImpl(final Controller controller, final Status status) {
        super();
        this.controller = controller;
        this.status = status;
    }

    @Override
    protected EventHandler<MouseEvent> getOnMousePressed(final BoardElementView bev) {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                origin = new Vector2DImpl(e.getX(), e.getY());
                destination = origin; /* For security business */
                bev.getRotateVisualization().setCursor(Cursor.CLOSED_HAND);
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
                bev.getRotateVisualization().setCursor(Cursor.DEFAULT);
                bev.setResize(true);
                RotateImpl.this.status.setSelectionStarted(false);

                e.consume();
            }
        };
    }

    @Override
    protected EventHandler<MouseEvent> getOnMouseDragged(final BoardElementView bev) {
        final Bounds bounds = bev.getRotateVisualization().getBoundsInLocal();
        final Bounds screenBounds = bev.getRotateVisualization().localToScene(bounds);
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {

                destination = new Vector2DImpl(e.getX(), e.getY());
                if (!destination.isVeryNearby(bev.getPosition())) {
                    controller.getTransforms().rotateSelected((bev.getPosition().getAngle(origin, destination)));
                }
                origin = new Vector2DImpl((screenBounds.getMinX() + screenBounds.getMaxX()) / 2,
                                          (screenBounds.getMinY() + screenBounds.getMaxY()) / 2);

                e.consume();
            }
        };
    }

}
