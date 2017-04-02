package oop.lit.controller;

import javafx.event.EventHandler;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import oop.lit.model.GameModel;
import oop.lit.util.Vector2DImpl;
import oop.lit.view.BoardElementView;

/**
 * In this class ther're the methods that allow to have some EventHandler for drag and drop
 * operations. In fact these methods return a specific EventHandler to use as argument when
 * a setOnDrag* is called.
 */
public class DragAndDropEventHandler {

    private Vector2DImpl origin = new Vector2DImpl();

    /**
     * Drag and drop active on source. Should be used only by Controller.
     * @param bev the BoardElementView that needs this specific EventHandler.
     * @return the specific EventHandler for the method setOnDragDetected.
     */
    protected EventHandler<MouseEvent> getOnDragDetectedEH(final BoardElementView bev) {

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

    /*+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++*/

    /**
     * Drag and drop ended on source, nothing in particular. Should be used only by Controller.
     * @return the specific EventHandler for the method setOnDragDone.
     */
    protected EventHandler<DragEvent> getOnDragDoneEH() {

        return new EventHandler<DragEvent>() {

            @Override
            public void handle(final DragEvent e) {

                e.consume();
            }
        };
    }

    /*+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++*/

    /**
     * Drag and drop active on target. Should be used only by Controller.
     * @return the specific EventHandler for the method setOnDragOver (target).
     */
    protected EventHandler<DragEvent> getOnDragOverEH() {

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

    /*+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++*/

    /**
     * Drag and drop ended on target, changing of source coordinates.
     * Should be used only by Controller.
     * @param gm the GameModel is needed to allow the position change of the element.
     * @return the specific EventHandler for the method setOnDragDropped.
     */
    protected EventHandler<DragEvent> getOnDragDroppedEH(final GameModel gm) {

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
                final Vector2DImpl distance = new Vector2DImpl(e.getX()
                        - origin.getX(), e.getY() - origin.getY());

                /* All selected elements are moved */
                gm.getBoard().getSelected().forEach(i -> i.move(distance));

                /* let the source know whether the image was successfully transferred and used */
                e.setDropCompleted(success);

                e.consume();
            }
        };
    }
}
