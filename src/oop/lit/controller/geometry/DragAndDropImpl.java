package oop.lit.controller.geometry;

import javafx.event.EventHandler;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import oop.lit.model.GameModel;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.fundamentals.BoardElementView;
import oop.lit.view.fundamentals.BoardView;

/**
 * In this class ther're the methods that allow to have some EventHandler for drag and drop
 * operations. These methods return a specific EventHandler to use as argument when a setOnDrag*
 * is called.
 */
public class DragAndDropImpl implements DragAndDrop {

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

    @Override
    public void makeSourceDraggableAndDroppable(final BoardElementView bev) {
        bev.setOnDragDetected(getOnDragDetected(bev));
        bev.setOnDragDone(getOnDragDone(bev));
    }

    @Override
    public void makeTargetFitDragAndDrop(final BoardView bv) {
        bv.setOnDragOver(getOnDragOver());
        bv.setOnDragDropped(getOnDragDropped());
    }

    /*=================================================================================*/

    /*
     * Drag and drop active on source.
     * @param bev
     *      the BoardElementView that needs this specific EventHandler.
     * @return
     *      the specific EventHandler for the method setOnDragDetected.
     */
    private EventHandler<MouseEvent> getOnDragDetected(final BoardElementView bev) {

        return new EventHandler<MouseEvent>() {

               @Override
               public void handle(final MouseEvent e) {

                   /* Allow any transfer mode */
                   final Dragboard db = bev.startDragAndDrop(TransferMode.ANY);
                   final ClipboardContent content = new ClipboardContent();
                   content.putImage(bev.getImage());
                   db.setContent(content);
                   bev.setResize(false);

                   /* Keep trace of the origin */
                   origin = new Vector2DImpl(e.getX(), e.getY());

                   e.consume();
               }
           };
   }

    /*=================================================================================*/

    /*
     * Drag and drop ended on source.
     * @return
     *      the specific EventHandler for the method setOnDragDone.
     */
    private EventHandler<DragEvent> getOnDragDone(final BoardElementView bev) {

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

    /*
     * Drag and drop active on target.
     * @return
     *      the specific EventHandler for the method setOnDragOver (target).
     */
    private EventHandler<DragEvent> getOnDragOver() {

        return new EventHandler<DragEvent>() {

            @Override
            public void handle(final DragEvent e) {

                if (e.getDragboard().hasImage()) {
                    /* Allow for both copying and moving, whatever user chooses */
                    e.acceptTransferModes(TransferMode.COPY_OR_MOVE);
                }

                e.consume();
            }
        };
    }

    /*=================================================================================*/

    /*
     * Drag and drop ended on target.
     * @return
     *      the specific EventHandler for the method setOnDragDropped.
     */
    private EventHandler<DragEvent> getOnDragDropped() {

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
                final Vector2D distance = new Vector2DImpl(e.getX(), e.getY()).sub(origin);

                /* All selected elements are moved */
                if (gm.getPlayingPlayer().isPresent()
                        && gm.getBoard().canScaleSelected(gm.getPlayingPlayer().get(), gm.getActivePlayers())) {
                    gm.getBoard().moveSelected(distance);
                }

                /* let the source know whether the image was successfully transferred and used */
                e.setDropCompleted(success);

                e.consume();
            }
        };
    }
}
