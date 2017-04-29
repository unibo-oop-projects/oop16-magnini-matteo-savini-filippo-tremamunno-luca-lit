package oop.lit.controller;

import javafx.event.EventHandler;
import javafx.scene.Cursor;
import javafx.scene.input.MouseEvent;
import oop.lit.model.GameModel;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.BoardElementView;
import oop.lit.view.FXImageLoader;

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
        DEFAULT, NW, SW, NE, SE, E, W, N, S;
    }

    private final GameModel gm;
    private static final double MARGIN = 10;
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
        bev.setOnMouseMoved(getOnMouseMoved());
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

                double newX = getPointA().getX();
                double newY = getPointA().getY();
                double newH = bev.getBoardElement().getSize().getX();
                double newW = bev.getBoardElement().getSize().getY();

                /* 
                 * If the image of the element doesn't preserve its ratio dimension,
                 * then it can be resized in any way and direction.
                 */
                if (!FXImageLoader.get().getFXImage(bev.getBoardElement().getImage()).isPreserveRatio()) {
                    // Right Resize
                    if (state == S.E || state == S.NE || state == S.SE) {
                        newW = e.getX() - newX;
                    }

                    // Left Resize
                    if (state == S.W || state == S.NW || state == S.SW) {
                        newX = e.getX();
                        newW += bev.getBoardElement().getPosition().getX() - newX;
                    }

                    // Bottom Resize
                    if (state == S.S || state == S.SE || state == S.SW) {
                        newH = e.getY() - newY;
                    }

                    // Top Resize
                    if (state == S.N || state == S.NW || state == S.NE) {
                        newY = e.getY();
                        newH += bev.getBoardElement().getPosition().getY() - newY;
                    }

                    // min valid rect Size Check
                    if (newW < MIN_W) {
                        if (state == S.W || state == S.NW || state == S.SW) {
                            newX = newX - MIN_W + newW;
                        }
                        newW = MIN_W;
                    }

                    if (newH < MIN_H) {
                        if (state == S.N || state == S.NW || state == S.NE) {
                            newY = newY + newH - MIN_H;
                        }
                        newH = MIN_H;
                    }
                } else {
                    final Vector2D mousePosition = new Vector2DImpl(e.getX(), e.getY());

                    // Top-Right Resize
                    if (state == S.NE) {
                        if (getPointB().isPositiveAngle(bev.getBoardElement().getPosition(), mousePosition)) {
                            newH += newY - e.getY();
                            newY = e.getY();
                            newW = newH * getRatio();
                        } else {
                            newW += e.getX() - getPointB().getX();
                            newH = newW / getRatio();
                            newY += bev.getBoardElement().getSize().getY() - newH;
                        }
                    }

                    // Down-Right Resize
                    if (state == S.SE) {
                        if (!getPointC().isPositiveAngle(bev.getBoardElement().getPosition(), mousePosition)) {
                            newH = e.getY() - getPointA().getY();
                            newW = newH * getRatio();
                        } else {
                            newW = e.getX() - getPointD().getX();
                            newH = newW / getRatio();
                        }
                    }

                    // Down-Left Resize
                    if (state == S.SW) {
                        if (!getPointD().isPositiveAngle(bev.getBoardElement().getPosition(), mousePosition)) {
                            newX = e.getX();
                            newW += getPointA().getX() - newX;
                            newH = newW / getRatio();
                        } else {
                            newH += e.getY() - getPointD().getY();
                            newW = newH * getRatio();
                            newX += bev.getBoardElement().getSize().getX() - newW;
                        }
                    }

                    // Down-Left Resize
                    if (state == S.NW) {
                        if (getPointA().isPositiveAngle(bev.getBoardElement().getPosition(), mousePosition)) {
                            newX = e.getX();
                            newW += e.getX() - newX;
                            newH = newW / getRatio();
                            newY += bev.getBoardElement().getSize().getY() - newH;
                        } else {
                            newH += e.getY() - getPointD().getY();
                            newW = newH * getRatio();
                            newX += bev.getBoardElement().getSize().getX() - newW;
                        }
                    }
                }

              // Allow to preserve a minimum size
                if (newW < MIN_W * getRatio()) {
                    if (state == S.W || state == S.NW || state == S.SW) {
                        newX = newX - MIN_W + newW;
                    }
                    newW = bev.getBoardElement().getSize().getX();
                    if (FXImageLoader.get().getFXImage(bev.getBoardElement().getImage()).isPreserveRatio()) {
                        newX = getPointA().getX();
                        newY = getPointA().getY();
                        newH = newW / getRatio();
                    }
                }

                if (newH < MIN_H) {
                    if (state == S.N || state == S.NW || state == S.NE) {
                        newY = newY + newH - MIN_H;
                    }
                    newH = bev.getBoardElement().getSize().getY();
                    if (FXImageLoader.get().getFXImage(bev.getBoardElement().getImage()).isPreserveRatio()) {
                        newY = getPointA().getY();
                        newW = newH * getRatio();
                    }
                }
                setNodeSize(bev, newX, newY, /*newH,*/ newW);
            }
        };
    }

    private EventHandler<MouseEvent> getOnMouseMoved() {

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

    /* 
     * Avoid unused method parameters such as 'newH'.
     * Quando sarà disponibile una resize che non mantiene il ratio costante allora verrà utilizzato 'newH'.
     */
    private void setNodeSize(final BoardElementView bev, final double newX, final double newY, /*final double newH,*/ final double newW) {
        if (gm.getPlayingPlayer().isPresent()
                && gm.getBoard().canMoveSelected(gm.getPlayingPlayer().get(), gm.getActivePlayers())
                && gm.getBoard().canScaleSelected(gm.getPlayingPlayer().get(), gm.getActivePlayers())) {

            gm.getBoard().moveSelected(new Vector2DImpl(newX, newY).sub(bev.getBoardElement().getPosition()));
            if (FXImageLoader.get().getFXImage(bev.getBoardElement().getImage()).isPreserveRatio()) {
                gm.getBoard().scaleSelected(newW / bev.getBoardElement().getSize().getX());
            }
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
        return Math.asin(getHeight() / (2 * getSemiDiag())) + getAlfa();
    }

    private double getHeightContributionA() {
        return Math.sin(getTheta()) * getSemiDiag();
    }

    private double getWidthContributionA() {
        return Math.cos(getTheta()) * getSemiDiag();
    }

    private double getHeightContributionB() {
        return Math.sin(getAlfa()) * getWidth();
    }

    private double getWidthContributionB() {
        return Math.cos(getAlfa()) * getHeight();
    }

    private Vector2D getPointA() {
        return new Vector2DImpl(bev.getBoardElement().getPosition().getX() - getWidthContributionA(),
                bev.getBoardElement().getPosition().getY() - getHeightContributionA());
    }

    private Vector2D getPointB() {
        return new Vector2DImpl(getPointA().getX() + getWidthContributionB(),
                getPointA().getY() - getHeightContributionB());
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
        final boolean left = isLeftResizeZone(e);
        final boolean right = isRightResizeZone(e);
        final boolean top = isTopResizeZone(e);
        final boolean bottom = isBottomResizeZone(e);

        if (left && top) {
            state = S.NW;
        } else if (left && bottom) {
            state = S.SW;
        } else if (right && top) {
            state = S.NE;
        } else if (right && bottom) {
            state = S.SE;
        } else if (right) {
            state = S.E;
        } else if (left) {
            state = S.W;
        } else if (top) {
            state = S.N;
        } else if (bottom) {
            state = S.S;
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
            case E:
                return Cursor.E_RESIZE;
            case W:
                return Cursor.W_RESIZE;
            case N:
                return Cursor.N_RESIZE;
            case S:
                return Cursor.S_RESIZE;
            default:
                return Cursor.DEFAULT;
        }
    }

    private boolean isInResizeZone(final MouseEvent e) {
        return isLeftResizeZone(e) || isRightResizeZone(e)
                || isBottomResizeZone(e) || isTopResizeZone(e);
    }

    private boolean isLeftResizeZone(final MouseEvent e) {
        return intersect(bev.getBoardElement().getPosition().getX(), e.getX());
    }

    private boolean isRightResizeZone(final MouseEvent e) {
        return intersect(bev.getBoardElement().getSize().getX()
                + bev.getBoardElement().getPosition().getX(), e.getX());
    }

    private boolean isTopResizeZone(final MouseEvent e) {
        return intersect(bev.getBoardElement().getPosition().getY(), e.getY());
    }

    private boolean isBottomResizeZone(final MouseEvent e) {
        return intersect(bev.getBoardElement().getSize().getY()
                + bev.getBoardElement().getPosition().getY(), e.getY());
    }

    private boolean intersect(final double side, final double point) {
        return side + MARGIN > point && side - MARGIN < point;
    }
}
