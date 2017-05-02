package oop.lit.controller.geometry;

import oop.lit.model.GameModel;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.fundamentals.BoardElementView;
import javafx.event.EventHandler;
import javafx.scene.Cursor;
import javafx.scene.input.MouseEvent;

/**
 * In this class ther're the methods that allow to have some EventHandler for rotation operations.
 * These methods return a specific EventHandler to use as argument when a setOnMouse* is called.
 */
public class RotationImpl implements Rotation {

    private final GameModel gm;
    private Vector2D origin = new Vector2DImpl();
    private Vector2D destination = new Vector2DImpl();

    /**
     * Constructor of this class.
     * @param gm
     *      needed to allow to operate on Model.
     */
    protected RotationImpl(final GameModel gm) {
        super();
        this.gm = gm;
    }

    @Override
    public void makeSourceRotatable(final BoardElementView bev) {
        bev.getCircle().setOnMousePressed(getOnMousePressed(bev));
        bev.getCircle().setOnMouseReleased(getOnMouseReleased(bev));
        bev.getCircle().setOnMouseDragged(getOnMouseDragged(bev));
    }

    /*
     * Keep the starting point of the action.
     * @return
     *      the specific EventHandler for the method setOnMousePressed.
     */
    private EventHandler<MouseEvent> getOnMousePressed(final BoardElementView bev) {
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

    /*
     * Communicate to model that a rotation has been performed.
     * @param bev
     *      the BoardElementView to be rotated.
     * @return
     *      the specific EventHandler for the method setOnMousepressed.
     */
    private EventHandler<MouseEvent> getOnMouseReleased(final BoardElementView bev) {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {

                bev.getCircle().setCursor(Cursor.DEFAULT);
                if (gm.getPlayingPlayer().isPresent()
                        && gm.getBoard().canRotateSelected(gm.getPlayingPlayer().get(), gm.getActivePlayers())) {
                    gm.getBoard().rotateSelected(bev.getBoardElement().getPosition().getAngle(origin, destination));
                }

                e.consume();
            }
        };
    }

    /*
     * Activate the rotation on the object that appears when its relative element is selected.
     * @param bev
     *      the BoardElementView to be rotated.
     * @return
     *      the specific EventHandler for the method setOnMouseDragged.
     */
    private EventHandler<MouseEvent> getOnMouseDragged(final BoardElementView bev) {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {

                destination = new Vector2DImpl(e.getX(), e.getY());

                bev.getCircle().setCenterX(bev.getBoardElement().getPosition().getX()
                        + bev.getDistance() * Math.sin(bev.getBoardElement().getRotation())
                        + Math.toRadians(bev.getBoardElement().getPosition().getAngle(origin, destination)));

                bev.getCircle().setCenterY(bev.getBoardElement().getPosition().getY()
                        + bev.getDistance() * Math.cos(bev.getBoardElement().getRotation())
                        + Math.toRadians(bev.getBoardElement().getPosition().getAngle(origin, destination)));

                e.consume();
            }
        };
    }
}
