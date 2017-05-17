package oop.lit.view.controller.drag_and_drop;

import javafx.event.EventHandler;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import oop.lit.controller.Controller;
import oop.lit.model.BoardModel;
import oop.lit.model.GameModel;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.BoardElementView;
import oop.lit.view.SelectableElementGroupView;

/**
 * Completed implementation of all abstract methods.
 */
public class DragAndDropImpl extends AbstractDragAndDrop {

    private final Controller controller;
    private final GameModel gm;
    private Vector2D origin;
    private BoardElementView bevCopy;

    /**
     * @param controller
     *            Controller.
     * @param gm
     *            GameModel.
     */
    public DragAndDropImpl(final Controller controller, final GameModel gm) {
        super();
        this.controller = controller;
        this.gm = gm;
    }

    @Override
    protected EventHandler<MouseEvent> getOnDragDetected(final BoardElementView bev) {
        return new EventHandler<MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {

                /* Allow any transfer mode */
                bevCopy = bev;
                final BoardModel sourceGroup = ((BoardModel) ((SelectableElementGroupView) bev.getGroup())
                        .getGroupModel());
                if (sourceGroup.getSelected().contains(bev.getGameElementModel()) && gm.getPlayingPlayer().isPresent()
                        && gm.getBoard().canMoveSelected(gm.getPlayingPlayer().get(), gm.getActivePlayers()) && isInDraggableZone(e)) {
                    final Dragboard db = bev.startDragAndDrop(TransferMode.ANY);
                    final ClipboardContent content = new ClipboardContent();
                    content.putString("");
                    db.setContent(content);
                    bev.setResize(false);

                    /* Keep trace of the origin */
                    origin = new Vector2DImpl(e.getSceneX(), e.getSceneY());
                }
                e.consume();
            }
        };
    }

    @Override
    protected EventHandler<DragEvent> getOnDragDone(final BoardElementView bev) {
        return new EventHandler<DragEvent>() {

            @Override
            public void handle(final DragEvent e) {

                bev.setResize(true);
                e.consume();
            }
        };
    }

    @Override
    protected EventHandler<DragEvent> getOnDragOver() {
        return new EventHandler<DragEvent>() {

            @Override
            public void handle(final DragEvent e) {

                /* Allow for both copying and moving, whatever user chooses */
                e.acceptTransferModes(TransferMode.COPY_OR_MOVE);
                e.consume();
            }
        };
    }

    @Override
    protected EventHandler<DragEvent> getOnDragDropped() {
        return new EventHandler<DragEvent>() {

            @Override
            public void handle(final DragEvent e) {

                /*
                 * Keep trace of the vector distance between origin and
                 * destination
                 */
                controller.getTransforms().moveSelected(new Vector2DImpl(e.getSceneX(), e.getSceneY()).sub(origin));

                /*
                 * let the source know whether the image was successfully
                 * transferred and used
                 */
                e.setDropCompleted(true);
                e.consume();
            }
        };
    }

    private double getHeight() {
        return bevCopy.getHeight();
    }

    private double getWidth() {
        return bevCopy.getWidth();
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
        return new Vector2DImpl(bevCopy.getPosition().getX() - getWidthContributionA(), bevCopy.getPosition().getY()
                - getHeightContributionA());
    }

    private Vector2D getPointB() {
        return new Vector2DImpl(bevCopy.getPosition().getX() + getWidthContributionB(), bevCopy.getPosition().getY()
                - getHeightContributionB());
    }

    private Vector2D getPointC() {
        return getPointA().invertWithDifferentOrigin(bevCopy.getBoardElement().getPosition());
    }

    private Vector2D getPointD() {
        return getPointB().invertWithDifferentOrigin(bevCopy.getBoardElement().getPosition());
    }

    private boolean isInDraggableZone(final MouseEvent e) {
        return !(isNEResizeZone(e) || isNWResizeZone(e)
                || isSWResizeZone(e) || isSEResizeZone(e));
    }

    private boolean isNWResizeZone(final MouseEvent e) {
        return getPointA().isNearby((new Vector2DImpl(e.getSceneX(), e.getSceneY()).sub(new Vector2DImpl(260, 25))));
    }

    private boolean isNEResizeZone(final MouseEvent e) {
        return getPointB().isNearby((new Vector2DImpl(e.getSceneX(), e.getSceneY()).sub(new Vector2DImpl(260, 25))));
    }

    private boolean isSEResizeZone(final MouseEvent e) {
        return getPointC().isNearby((new Vector2DImpl(e.getSceneX(), e.getSceneY()).sub(new Vector2DImpl(260, 25))));
    }

    private boolean isSWResizeZone(final MouseEvent e) {
        return getPointD().isNearby((new Vector2DImpl(e.getSceneX(), e.getSceneY()).sub(new Vector2DImpl(260, 25))));
    }
}
