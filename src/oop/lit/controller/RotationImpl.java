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
public class RotationImpl implements Rotation {

    private final GameModel gm;
    private Vector2DImpl origin = new Vector2DImpl();
    private Vector2DImpl destination = new Vector2DImpl();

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
        bev.getCircle().setOnMousePressed(getOnMousePressed());
        bev.getCircle().setOnMouseReleased(getOnMouseReleased(bev));
        bev.getCircle().setOnMouseDragged(getOnMouseDragged(bev));
    }

    /*
     * Keep the starting point of the action.
     * @return
     *      the specific EventHandler for the method setOnMousePressed.
     */
    private EventHandler<MouseEvent> getOnMousePressed() {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                origin = new Vector2DImpl(e.getX(), e.getY());
                destination = origin; /* For security business */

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

                gm.getBoard().rotateSelected(bev.getBoardElement().getPosition().getAngle(origin, destination));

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
