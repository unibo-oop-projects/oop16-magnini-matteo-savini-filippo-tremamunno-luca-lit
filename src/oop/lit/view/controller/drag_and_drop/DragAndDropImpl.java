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
    private Vector2D origin = new Vector2DImpl();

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
                final BoardModel sourceGroup = ((BoardModel) ((SelectableElementGroupView) bev.getGroup())
                        .getGroupModel());
                if (sourceGroup.getSelected().contains(bev.getGameElementModel()) && gm.getPlayingPlayer().isPresent()
                        && gm.getBoard().canMoveSelected(gm.getPlayingPlayer().get(), gm.getActivePlayers())) {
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

}
