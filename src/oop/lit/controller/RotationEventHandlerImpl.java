package oop.lit.controller;

import oop.lit.model.GameModel;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.BoardElementView;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;

/**
 * In this class ther're the methods that allow to have some EventHandler for rotation operations.
 * These methods return a specific EventHandler to use as argument when a setOnMouse* is called.
 */
public class RotationEventHandlerImpl implements RotationEventHandler {

    private final GameModel gm;
    private Vector2DImpl origin = new Vector2DImpl();
    private Vector2DImpl destination = new Vector2DImpl();

    /**
     * Constructor of this class.
     * @param gm
     *      needed to allow to operate on Model.
     */
    protected RotationEventHandlerImpl(final GameModel gm) {
        super();
        this.gm = gm;
    }

    @Override
    public EventHandler<MouseEvent> getOnMousePressed() {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                origin = new Vector2DImpl(e.getX(), e.getY());
                destination = origin; /* For security business */

                e.consume();
            }
        };
    }

    @Override
    public EventHandler<MouseEvent> getOnMouseReleased(final BoardElementView bev) {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {

                gm.getBoard().rotateSelected(bev.getBoardElement().getPosition().getAngle(origin, destination));

                e.consume();
            }
        };
    }

    @Override
    public EventHandler<MouseEvent> getOnMouseDragged(final BoardElementView bev) {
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
