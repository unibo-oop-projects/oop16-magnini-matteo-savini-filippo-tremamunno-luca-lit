package oop.lit.controller.geometry;

import oop.lit.model.GameModel;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.BoardElementView;
import javafx.event.EventHandler;
import javafx.scene.Cursor;
import javafx.scene.input.MouseEvent;

/**
 * Rotation EventHandlers implementation.
 */
public class RotationImpl extends Rotation {

    private final GameModel gm;
    private Vector2D origin = new Vector2DImpl();
    private Vector2D destination = new Vector2DImpl();

    /**
     * Constructor of this class.
     * 
     * @param gm
     *            needed to allow to operate on Model.
     */
    protected RotationImpl(final GameModel gm) {
        super();
        this.gm = gm;
    }

    @Override
    protected EventHandler<MouseEvent> getOnMousePressed(final BoardElementView bev) {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                origin = new Vector2DImpl(e.getX(), e.getY());
                destination = origin; /* For security business */
                bev.getCircle().setCursor(Cursor.CLOSED_HAND);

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
                if (gm.getPlayingPlayer().isPresent()
                        && gm.getBoard().canRotateSelected(gm.getPlayingPlayer().get(), gm.getActivePlayers())) {
                    gm.getBoard().rotateSelected((bev.getPosition().getAngle(origin, destination)));
                }
                System.out.println("ORIGINE: " + origin);
                System.out.println("DESTINAZIONE: " + destination);
                System.out.println("POSIZIONE: " + bev.getPosition());
                origin = new Vector2DImpl(bev.getCircle().getCenterX(), bev.getCircle().getCenterY());
                System.out.println("ROTAZIONE: " + (bev.getPosition().getAngle(origin, destination)));
                e.consume();
            }
        };
    }
}
