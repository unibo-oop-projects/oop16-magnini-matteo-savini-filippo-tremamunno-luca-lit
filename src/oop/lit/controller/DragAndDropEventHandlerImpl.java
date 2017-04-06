package oop.lit.controller;

import javafx.event.EventHandler;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import oop.lit.model.GameModel;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.BoardElementView;

/**
 * In this class ther're the methods that allow to have some EventHandler for drag and drop
 * operations. In fact these methods return a specific EventHandler to use as argument when
 * a setOnDrag* is called.
 */
public class DragAndDropEventHandlerImpl implements DragAndDropEventHandler {

    private final GameModel gm;
    private Vector2DImpl origin = new Vector2DImpl();

    /**
     * Constructor of this class.
     * @param gm
     *      needed to allow to operate on Model.
     */
    public DragAndDropEventHandlerImpl(final GameModel gm) {
        super();
        this.gm = gm;
    }

    /*=================================================================================*/

    @Override
    public EventHandler<MouseEvent> getOnDragDetected(final BoardElementView bev) {

        return new EventHandler<MouseEvent>() {

               @Override
               public void handle(final MouseEvent e) {

                   /* Allow any transfer mode */
                   final Dragboard db = bev.startDragAndDrop(TransferMode.ANY);
                   final ClipboardContent content = new ClipboardContent();
                   content.putImage(bev.getImage());
                   db.setContent(content);

                   /* Keep trace of the origin */
                   origin = new Vector2DImpl(e.getX(), e.getY());

                   e.consume();
               }
           };
   }

    /*=================================================================================*/

    @Override
    public EventHandler<DragEvent> getOnDragDone() {

        /* Nothing in particular */
        return new EventHandler<DragEvent>() {

            @Override
            public void handle(final DragEvent e) {

                e.consume();
            }
        };
    }

    /*=================================================================================*/

    @Override
    public EventHandler<DragEvent> getOnDragOver() {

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

    @Override
    public EventHandler<DragEvent> getOnDragDropped() {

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
                gm.getBoard().moveSelected(distance);

                /* let the source know whether the image was successfully transferred and used */
                e.setDropCompleted(success);

                e.consume();
            }
        };
    }
}
