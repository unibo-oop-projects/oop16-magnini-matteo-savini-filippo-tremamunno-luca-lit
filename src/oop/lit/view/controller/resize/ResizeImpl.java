package oop.lit.view.controller.resize;

import javafx.event.EventHandler;
import javafx.scene.Cursor;
import javafx.scene.input.MouseEvent;
import oop.lit.controller.Controller;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.BoardElementView;
import oop.lit.view.controller.Vertex;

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

    private static final double MIN_D = 50;
    private static final double MAX_D = 500;
    private S state = S.DEFAULT;
    private BoardElementView bevCopy;
    private final Controller controller;
    private final Vertex vertex = new Vertex();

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
                    // System.out.println("MOUSE PRESSED");
                    setNewMyElement(e);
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

                double newH = bevCopy.getHeight();
                double newW = bevCopy.getWidth();
                final Vector2D mousePosition = new Vector2DImpl(e.getSceneX(), e.getSceneY()).sub(new Vector2DImpl(260,
                        0));

                if (bevCopy.isResize()) {
                    // Top-Right Resize
                    if (state == S.NE) {
                        if (vertex.getPointB(bevCopy).isPositiveAngle(bevCopy.getPosition(), mousePosition)) {
                            newH = 2 * mousePosition.getPointRectDistance(bevCopy.getPosition(), -getAlfa());
                            newW = newH * getRatio();
                        } else {
                            newW = 2 * mousePosition.getPointRectDistance(bevCopy.getPosition(), Math.PI / 2
                                    - getAlfa());
                            newH = newW / getRatio();
                        }
                    }

                    // Down-Right Resize
                    if (state == S.SE) {
                        if (!vertex.getPointC(bevCopy).isPositiveAngle(bevCopy.getPosition(), mousePosition)) {
                            newH = 2 * mousePosition.getPointRectDistance(bevCopy.getPosition(), -getAlfa());
                            newW = newH * getRatio();
                        } else {
                            newW = 2 * mousePosition.getPointRectDistance(bevCopy.getPosition(), Math.PI / 2
                                    - getAlfa());
                            newH = newW / getRatio();
                        }
                    }

                    // Down-Left Resize
                    if (state == S.SW) {
                        if (!vertex.getPointD(bevCopy).isPositiveAngle(bevCopy.getPosition(), mousePosition)) {
                            newW = 2 * mousePosition.getPointRectDistance(bevCopy.getPosition(), Math.PI / 2
                                    - getAlfa());
                            newH = newW / getRatio();
                        } else {
                            newH = 2 * mousePosition.getPointRectDistance(bevCopy.getPosition(), -getAlfa());
                            newW = newH * getRatio();
                        }
                    }

                    // Down-Left Resize
                    if (state == S.NW) {
                        if (vertex.getPointA(bevCopy).isPositiveAngle(bevCopy.getPosition(), mousePosition)) {
                            newW = 2 * mousePosition.getPointRectDistance(bevCopy.getPosition(), Math.PI / 2
                                    - getAlfa());
                            newH = newW / getRatio();
                        } else {
                            newH = 2 * mousePosition.getPointRectDistance(bevCopy.getPosition(), -getAlfa());
                            newW = newH * getRatio();
                        }
                    }
                }
                if (!bevCopy.isDragAndDrop() && newW > MIN_D * getRatio() && newH > MIN_D && newW < MAX_D * getRatio()
                        && newH < MAX_D) {
                    controller.getTransforms().resizeSelected(newW / bevCopy.getWidth());
                }
                // System.out.println("MOUSE DRAGGED");
            }
        };
    }

    @Override
    protected EventHandler<MouseEvent> getOnMouseMoved(final BoardElementView bev) {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {
                    bevCopy = bev;
                //if (((SelectableElementGroupView) (bev.getGroup())).getGroupModel().getSelected().contains(bev)) {
                    state = currentMouseState(e);
                    bev.setCursor(getCursorForState(state));
                    // System.out.println("MOUSE MOVED");
                //}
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
                // System.out.println("MOUSE RELEASED");
            }
        };
    }

    private void setNewMyElement(final MouseEvent e) {
        if (e.getSource() instanceof BoardElementView) {
            this.bevCopy = (BoardElementView) e.getSource();
        } else {
            this.bevCopy = null;
        }
    }

    private double getRatio() {
        return bevCopy.getWidth() / bevCopy.getHeight();
    }

    private double getAlfa() {
        return Math.toRadians(bevCopy.getBoardElement().getRotation());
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
        System.out.println("POINT A: " + vertex.getPointA(bevCopy));
        System.out.println("POINT B: " + vertex.getPointB(bevCopy));
        System.out.println("POINT C: " + vertex.getPointC(bevCopy));
        System.out.println("POINT D: " + vertex.getPointD(bevCopy));
        System.out.println("CENTER: " + bevCopy.getPosition());
        System.out.println("POINT MOUSE: "
                + (new Vector2DImpl(e.getSceneX(), e.getSceneY())).sub(new Vector2DImpl(260, 0)));

        return isNEResizeZone(e) || isNWResizeZone(e) || isSWResizeZone(e) || isSEResizeZone(e);
    }

    private boolean isNWResizeZone(final MouseEvent e) {
        return vertex.getPointA(bevCopy).isNearby((new Vector2DImpl(e.getSceneX(), e.getSceneY()).sub(new Vector2DImpl(260, 0))));
    }

    private boolean isNEResizeZone(final MouseEvent e) {
        return vertex.getPointB(bevCopy).isNearby((new Vector2DImpl(e.getSceneX(), e.getSceneY()).sub(new Vector2DImpl(260, 0))));
    }

    private boolean isSEResizeZone(final MouseEvent e) {
        return vertex.getPointC(bevCopy).isNearby((new Vector2DImpl(e.getSceneX(), e.getSceneY()).sub(new Vector2DImpl(260, 0))));
    }

    private boolean isSWResizeZone(final MouseEvent e) {
        return vertex.getPointD(bevCopy).isNearby((new Vector2DImpl(e.getSceneX(), e.getSceneY()).sub(new Vector2DImpl(260, 0))));
    }
}
