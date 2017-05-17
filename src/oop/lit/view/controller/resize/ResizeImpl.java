package oop.lit.view.controller.resize;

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
public class ResizeImpl extends AbstractResize {

    /**
     * All possible states for cursor.
     */
    public enum S {
        /**
         * Default, north-west, south-west, north-east, south-east, east, west,
         * north, south.
         */
        DEFAULT, NW, SW, NE, SE;
    }

    private static final double MIN_W = 50;
    private static final double MIN_H = 50;
    private S state = S.DEFAULT;
    private BoardElementView bevCopy;
    private final Controller controller;

    /**
     * @param controller
     *            Controller.
     */
    public ResizeImpl(final Controller controller) {
        super();
        this.controller = controller;
    }

    @Override
    protected EventHandler<MouseEvent> getOnMousePressed(final BoardElementView bev) {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                bevCopy = bev;
                if (isInResizeZone(e)) {
                    state = currentMouseState(e);
                    bevCopy.setDragAndDrop(false);
                } else {
                    state = S.DEFAULT;
                }
            }
        };
    }

    @Override
    protected EventHandler<MouseEvent> getOnMouseDragged() {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {

                double newH = bevCopy.getBoardElement().getScale().getX();
                double newW = bevCopy.getBoardElement().getScale().getY();
                final Vector2D mousePosition = new Vector2DImpl(e.getSceneX(), e.getSceneY());

                if (bevCopy.isResize()) {
                    // Top-Right Resize
                    if (state == S.NE) {
                        if (getPointB().isPositiveAngle(bevCopy.getBoardElement().getPosition(), mousePosition)) {
                            newH = 2 * mousePosition.getPointRectDistance(bevCopy.getBoardElement().getPosition(),
                                    -getAlfa());
                            newW = newH * getRatio();
                        } else {
                            newW = 2 * mousePosition.getPointRectDistance(bevCopy.getBoardElement().getPosition(),
                                    Math.PI / 2 - getAlfa());
                            newH = newW / getRatio();
                        }
                    }

                    // Down-Right Resize
                    if (state == S.SE) {
                        if (!getPointC().isPositiveAngle(bevCopy.getBoardElement().getPosition(), mousePosition)) {
                            newH = 2 * mousePosition.getPointRectDistance(bevCopy.getBoardElement().getPosition(),
                                    -getAlfa());
                            newW = newH * getRatio();
                        } else {
                            newW = 2 * mousePosition.getPointRectDistance(bevCopy.getBoardElement().getPosition(),
                                    Math.PI / 2 - getAlfa());
                            newH = newW / getRatio();
                        }
                    }

                    // Down-Left Resize
                    if (state == S.SW) {
                        if (!getPointD().isPositiveAngle(bevCopy.getBoardElement().getPosition(), mousePosition)) {
                            newW = 2 * mousePosition.getPointRectDistance(bevCopy.getBoardElement().getPosition(),
                                    Math.PI / 2 - getAlfa());
                            newH = newW / getRatio();
                        } else {
                            newH = 2 * mousePosition.getPointRectDistance(bevCopy.getBoardElement().getPosition(),
                                    -getAlfa());
                            newW = newH * getRatio();
                        }
                    }

                    // Down-Left Resize
                    if (state == S.NW) {
                        if (getPointA().isPositiveAngle(bevCopy.getBoardElement().getPosition(), mousePosition)) {
                            newW = 2 * mousePosition.getPointRectDistance(bevCopy.getBoardElement().getPosition(),
                                    Math.PI / 2 - getAlfa());
                            newH = newW / getRatio();
                        } else {
                            newH = 2 * mousePosition.getPointRectDistance(bevCopy.getBoardElement().getPosition(),
                                    -getAlfa());
                            newW = newH * getRatio();
                        }
                    }
                }
                if (!bevCopy.isDragAndDrop() && newW > MIN_W * getRatio() && newH > MIN_H) {
                    controller.getTransforms().resizeSelected(newW / bevCopy.getBoardElement().getScale().getX());
                }
            }
        };
    }

    @Override
    protected EventHandler<MouseEvent> getOnMouseMoved(final BoardElementView bev) {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                state = currentMouseState(e);
                bev.setCursor(getCursorForState(state));
            }
        };
    }

    @Override
    protected EventHandler<MouseEvent> getOnMouseReleased() {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                bevCopy.setCursor(Cursor.DEFAULT);
                state = S.DEFAULT;
                bevCopy.setDragAndDrop(true);
            }
        };
    }

    /*
     * =================== GEOMETRIC PRIVATE METHODS =======================
     */

    private double getHeight() {
        return bevCopy.getBoardElement().getScale().getY();
    }

    private double getWidth() {
        return bevCopy.getBoardElement().getScale().getX();
    }

    private double getRatio() {
        return getWidth() / getHeight();
    }

    private double getSemiDiag() {
        return Math.sqrt(Math.pow(getWidth(), 2) + Math.pow(getHeight(), 2)) / 2;
    }

    private double getAlfa() {
        return Math.toRadians(bevCopy.getBoardElement().getRotation());
    }

    private double getTheta() {
        return Math.asin(getHeight() / (2 * getSemiDiag()));
    }

    private double getHeightContributionA() {
        return Math.sin(getTheta() + getAlfa()) * getSemiDiag();
    }

    private double getWidthContributionA() {
        return Math.cos(getTheta() + getAlfa()) * getSemiDiag();
    }

    private double getHeightContributionB() {
        return Math.sin(getTheta() - getAlfa()) * getSemiDiag();
    }

    private double getWidthContributionB() {
        return Math.cos(getTheta() - getAlfa()) * getSemiDiag();
    }

    private Vector2D getPointA() {
        return new Vector2DImpl(bevCopy.getBoardElement().getPosition().getX() - getWidthContributionA(), bevCopy
                .getBoardElement().getPosition().getY()
                - getHeightContributionA());
    }

    private Vector2D getPointB() {
        return new Vector2DImpl(bevCopy.getBoardElement().getPosition().getX() + getWidthContributionB(), bevCopy
                .getBoardElement().getPosition().getY()
                - getHeightContributionB());
    }

    private Vector2D getPointC() {
        return getPointA().invertWithDifferentOrigin(bevCopy.getBoardElement().getPosition());
    }

    private Vector2D getPointD() {
        return getPointB().invertWithDifferentOrigin(bevCopy.getBoardElement().getPosition());
    }

    /*
     * ==================== CURSOR PRIVATE METHODS =========================
     */

    private S currentMouseState(final MouseEvent e) {
        state = S.DEFAULT;

        if (isNWResizeZone(e)) {
            state = S.NW;
        } else if (isSWResizeZone(e)) {
            state = S.SW;
        } else if (isNEResizeZone(e)) {
            state = S.NE;
        } else if (isSEResizeZone(e)) {
            state = S.SE;
        }

        return state;
    }

    private static Cursor getCursorForState(final S state) {
        switch (state) {
        case NW:
            return Cursor.NW_RESIZE;
        case SW:
            return Cursor.SW_RESIZE;
        case NE:
            return Cursor.NE_RESIZE;
        case SE:
            return Cursor.SE_RESIZE;
        default:
            return Cursor.DEFAULT;
        }
    }

    private boolean isInResizeZone(final MouseEvent e) {
        return isNEResizeZone(e) || isNWResizeZone(e) || isSWResizeZone(e) || isSEResizeZone(e);
    }

    private boolean isNWResizeZone(final MouseEvent e) {
        return getPointA().isNearby(new Vector2DImpl(e.getSceneX(), e.getSceneY()));
    }

    private boolean isNEResizeZone(final MouseEvent e) {
        return getPointB().isNearby(new Vector2DImpl(e.getSceneX(), e.getSceneY()));
    }

    private boolean isSEResizeZone(final MouseEvent e) {
        return getPointC().isNearby(new Vector2DImpl(e.getSceneX(), e.getSceneY()));
    }

    private boolean isSWResizeZone(final MouseEvent e) {
        return getPointD().isNearby(new Vector2DImpl(e.getSceneX(), e.getSceneY()));
    }
}
