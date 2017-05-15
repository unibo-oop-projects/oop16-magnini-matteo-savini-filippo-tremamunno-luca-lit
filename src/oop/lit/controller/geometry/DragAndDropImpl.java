package oop.lit.controller.geometry;

import javafx.event.EventHandler;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import oop.lit.model.BoardModel;
import oop.lit.model.GameModel;
import oop.lit.model.SelectableElementGroupModel;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.BoardElementView;
import oop.lit.view.SelectableElementGroupView;

/**
 * Drag and drop EventHandlers implementation.
 */
public class DragAndDropImpl extends DragAndDrop {

    private final GameModel gm;
    private Vector2D origin = new Vector2DImpl();

    /**
     * Constructor of this class.
     * @param gm
     *      needed to allow to operate on Model.
     */
    protected DragAndDropImpl(final GameModel gm) {
        super();
        this.gm = gm;
    }

    private Vector2D getOrigin() {
        return this.origin;
    }

    private void setOrigin(final Vector2D origin) {
        this.origin = origin;
    }
    /*=================================================================================*/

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
                    setOrigin(new Vector2DImpl(e.getSceneX(), e.getSceneY()));
                }
                e.consume();
            }
        };
    }

    /*=================================================================================*/

    @Override
    protected EventHandler<DragEvent> getOnDragDone(final BoardElementView bev) {

        /* Nothing in particular */
        return new EventHandler<DragEvent>() {

            @Override
            public void handle(final DragEvent e) {

                bev.setResize(true);
                e.consume();
            }
        };
    }

    /*=================================================================================*/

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

    /*=================================================================================*/

    @Override
    protected EventHandler<DragEvent> getOnDragDropped() {

        return new EventHandler<DragEvent>() {

            @Override
            public void handle(final DragEvent e) {

                /* If there is an image data on dragboard, read it and use it */
                final Dragboard db = e.getDragboard();
                boolean success = false;
                if (db.hasImage()) {
                    success = true;
                }

                /* Keep trace of the vector distance between origin and destination */
                final Vector2D distance = new Vector2DImpl(e.getSceneX(), e.getSceneY()).sub(getOrigin());

                /* All selected elements are moved */
                if (gm.getPlayingPlayer().isPresent()
                        /*&& gm.getBoard().canScaleSelected(gm.getPlayingPlayer().get(), gm.getActivePlayers())*/) {
                    gm.getBoard().moveSelected(distance);
                    System.out.println("ARRIVO: " + new Vector2DImpl(e.getSceneX(), e.getSceneY()));
                    System.out.println("ORIGINE: " + getOrigin());
                    System.out.println("SPOSTAMENTO: " + distance);
                }

                /* let the source know whether the image was successfully transferred and used */
                e.setDropCompleted(success);

                e.consume();
            }
        };
    }
}
