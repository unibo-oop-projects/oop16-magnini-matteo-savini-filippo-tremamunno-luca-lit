package oop.lit.controller.geometry;

import javafx.event.EventHandler;
import javafx.scene.Cursor;
import javafx.scene.input.MouseEvent;
import oop.lit.model.GameModel;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.fundamentals.BoardElementView;

/*=================================================================================*/
/*========== ATTENZIONE: LA RESIZE NON E' ANCORA DEL TUTTO ROTATE SAFE ============*/
/*=================================================================================*/

/**
 * Specific implementation of the interface Resize.
 */
public class ResizeImpl implements Resize {

    /**
     * All possible states for cursor.
     */
    public enum S {
        /**
         * Default, north-west, south-west, north-east, south-east, east, west, north, south.
         */
        DEFAULT, NW, SW, NE, SE;
    }

    private final GameModel gm;
    private static final double MIN_W = 50;
    private static final double MIN_H = 50;
    private BoardElementView bev;
    private S state = S.DEFAULT;

    /**
     * Constructor of this class.
     * @param gm
     *      needed to allow to operate on Model.
     */
    protected ResizeImpl(final GameModel gm) {
        super();
        this.gm = gm;
    }

    @Override
    public void makeSourceResizable(final BoardElementView bev) {
        bev.setOnMousePressed(getOnMousePressed(bev));
        bev.setOnMouseDragged(getOnMouseDragged());
        bev.setOnMouseMoved(getOnMouseMoved(bev));
        bev.setOnMouseReleased(getOnMouseReleased());
    }

    private EventHandler<MouseEvent> getOnMousePressed(final BoardElementView bevCopy) {

        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                bev = bevCopy;
                if (isInResizeZone(e)) {
                    setNewBoardElementView(e);
                    state = currentMouseState(e);
                    bev.setDragAndDrop(false);
                } else {
                    state = S.DEFAULT;
                }
            }
        };
    }

    private EventHandler<MouseEvent> getOnMouseDragged() {

        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {

                double newH = bev.getBoardElement().getSize().getX();
                double newW = bev.getBoardElement().getSize().getY();
                final Vector2D mousePosition = new Vector2DImpl(e.getSceneX(), e.getSceneY());

                if (bev.isResize()) {
                    // Top-Right Resize
                    if (state == S.NE) {
                        if (getPointB().isPositiveAngle(bev.getBoardElement().getPosition(), mousePosition)) {
                            newH = 2 * mousePosition.getPointRectDistance(bev.getBoardElement().getPosition(), -getAlfa());
                            newW = newH * getRatio();
                        } else {
                            newW = 2 * mousePosition.getPointRectDistance(bev.getBoardElement().getPosition(), Math.PI / 2 - getAlfa());
                            newH = newW / getRatio();
                        }
                    }

                    // Down-Right Resize
                    if (state == S.SE) {
                        if (!getPointC().isPositiveAngle(bev.getBoardElement().getPosition(), mousePosition)) {
                            newH = 2 * mousePosition.getPointRectDistance(bev.getBoardElement().getPosition(), -getAlfa());
                            newW = newH * getRatio();
                        } else {
                            newW = 2 * mousePosition.getPointRectDistance(bev.getBoardElement().getPosition(), Math.PI / 2 - getAlfa());
                            newH = newW / getRatio();
                        }
                    }

                    // Down-Left Resize
                    if (state == S.SW) {
                        if (!getPointD().isPositiveAngle(bev.getBoardElement().getPosition(), mousePosition)) {
                            newW = 2 * mousePosition.getPointRectDistance(bev.getBoardElement().getPosition(), Math.PI / 2 - getAlfa());
                            newH = newW / getRatio();
                        } else {
                            newH = 2 * mousePosition.getPointRectDistance(bev.getBoardElement().getPosition(), -getAlfa());
                            newW = newH * getRatio();
                        }
                    }

                    // Down-Left Resize
                    if (state == S.NW) {
                        if (getPointA().isPositiveAngle(bev.getBoardElement().getPosition(), mousePosition)) {
                            newW = 2 * mousePosition.getPointRectDistance(bev.getBoardElement().getPosition(), Math.PI / 2 - getAlfa());
                            newH = newW / getRatio();
                        } else {
                            newH = 2 * mousePosition.getPointRectDistance(bev.getBoardElement().getPosition(), -getAlfa());
                            newW = newH * getRatio();
                        }
                    }
                }
                if (!bev.isDragAndDrop()
                        && newW > MIN_W * getRatio() && newH > MIN_H
                        && gm.getPlayingPlayer().isPresent()
                        && gm.getBoard().canScaleSelected(gm.getPlayingPlayer().get(), gm.getActivePlayers())) {
                    gm.getBoard().scaleSelected(newW / bev.getBoardElement().getSize().getX());
                }
            }
        };
    }

    private EventHandler<MouseEvent> getOnMouseMoved(final BoardElementView bev) {

        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                state = currentMouseState(e);
                bev.setCursor(getCursorForState(state));
            }
        };
    }

    private EventHandler<MouseEvent> getOnMouseReleased() {

        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                bev.setCursor(Cursor.DEFAULT);
                state = S.DEFAULT;
                bev.setDragAndDrop(true);
            }
        };
    }

    private void setNewBoardElementView(final MouseEvent e) {
        if (e.getSource() instanceof BoardElementView) {
            this.bev = (BoardElementView) e.getSource();
        } else {
            this.bev = null;
        }
    }

    /*=================================================================================*/
    /*========================== GEOMETRIC PRIVATE METHODES ===========================*/
    /*=================================================================================*/

    private double getHeight() {
        return bev.getBoardElement().getSize().getY();
    }

    private double getWidth() {
        return bev.getBoardElement().getSize().getX();
    }

    private double getRatio() {
        return getWidth() / getHeight();
    }

    private double getSemiDiag() {
        return Math.sqrt(Math.pow(getWidth(), 2) + Math.pow(getHeight(), 2)) / 2;
    }

    private double getAlfa() {
        return Math.toRadians(bev.getBoardElement().getRotation());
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
        return new Vector2DImpl(bev.getBoardElement().getPosition().getX() - getWidthContributionA(),
                bev.getBoardElement().getPosition().getY() - getHeightContributionA());
    }

    private Vector2D getPointB() {
        return new Vector2DImpl(bev.getBoardElement().getPosition().getX() + getWidthContributionB(),
                bev.getBoardElement().getPosition().getY() - getHeightContributionB());
    }

    private Vector2D getPointC() {
        return getPointA().invertWithDifferentOrigin(bev.getBoardElement().getPosition());
    }

    private Vector2D getPointD() {
        return getPointB().invertWithDifferentOrigin(bev.getBoardElement().getPosition());
    }

    /*=================================================================================*/
    /*============================ CURSOR PRIVATE METHODES ============================*/
    /*=================================================================================*/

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
        return isNEResizeZone(e) || isNWResizeZone(e)
                || isSWResizeZone(e) || isSEResizeZone(e);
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