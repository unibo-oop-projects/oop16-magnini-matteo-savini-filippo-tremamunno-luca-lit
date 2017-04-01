/* 
 * This is the class Controller. 
 * For the moment this class has the following methods:
 * getOnDragDetected;
 * getOnDragDropped;
 * getOnDragDone;
 * getOnDragOver.
 * They must be used as in place of their relative setOnDrag*.
 * (example: getOnDragDetected(...) instead of setOnDragDetected(...))
 * 
 * This class requires:
 * In package Model a class called GameElement that contains the methods getter and setter
 * for x and y (coordinates of an image (this isn't the Image class in JavaFX!)) and getter
 * for width and height (size of an image).
 * In package View a class called BoardElementView that extends ImageView and that implements
 * an observer. It must have a field for BoardElement.
 * In package View a class called BoardView that extends ImageView and that implements
 * an observer. It must have a field for Board. This is necessary to allow the board to receive
 * the boardElements; it's the same solution adopted for BoardElement.
 */
package oop.lit.controller;

import javafx.event.EventHandler;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import oop.lit.model.GameModel;
import oop.lit.view.BoardElementView; /*EXPECTED ERROR UNTIL THE REQUIREMENTS AREN'T SATISFIED!!!*/
import oop.lit.view.BoardView; /*EXPECTED ERROR UNTIL THE REQUIREMENTS AREN'T SATISFIED!!!*/

/**
 * The Controller receives from the View the user commands and it changes the Model.
 */
public class Controller {

    private final GameModel gm;

    /**
     * Constructor for Controller.
     * @param gm needed to initialize the relative field.
     * It's necessary for the following methods.
     */
    public Controller(final GameModel gm) {
        super();
        this.gm = gm;
    }

    /*+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++*/

    /* EXPECTED ERRORS UNTIL THE REQUIREMENTS AREN'T SATISFIED!!!*/
    /**
     * To use in place of setOnDragDetected. It's like calling setOnDragDetected with an Event
     * Handler already written for this particular case.
     * @param bev the BoardElementView (source) to call the setOnDragDetected.
     */
    public void getOnDragDetected(final BoardElementView bev) {

        bev.setOnDragDetected(new EventHandler <MouseEvent>() {

            @Override
            public void handle(final MouseEvent e) {

                /* allow any transfer mode */
                final Dragboard db = bev.startDragAndDrop(TransferMode.ANY);
                final ClipboardContent content = new ClipboardContent();
                content.putImage(bev.getImage());
                db.setContent(content);

                e.consume();
            }
        });
    }

    /*+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++*/

    /**
     * To use in place of setOnDragDropped. It's like calling setOnDragDetected with an Event
     * Handler already written for this particular case.
     * @param bv the BoardView (target) to call the setOnDragDropped.
     */
    public void getOnDragDropped(final BoardView bv) {

        bv.setOnDragDropped(new EventHandler <DragEvent>() {

            @Override
            public void handle(final DragEvent e) {

                /* If there is an image data on dragboard, read it and use it */
                final Dragboard db = e.getDragboard();
                boolean success = false;
                if (db.hasImage()) {
                    success = true;
                }

                /* Set the new image position, the image will be centered.
                 * This block operates on Model!
                 * EXPECTED ERRORS UNTIL THE REQUIREMENTS AREN'T SATISFIED!!!*/
                gm.getBoard().getSelected().setX(e.getX() - gm.getBoard().getSelected().getWidth() / 2);
                gm.getBoard().getSelected().setY(e.getY() - gm.getBoard().getSelected().getHeight() / 2);

                /* let the source know whether the image was successfully transferred and used */
                e.setDropCompleted(success);

                e.consume();
            }
        });
    }

    /*+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++*/

    /**
     * To use in place of setOnDragDone. It's like calling setOnDragDone with an Event Handler
     * already written for this particular case.
     * @param bev the BoardElementView (source) to call the setOnDragDone.
     */
    public void getOnDragDone(final BoardElementView bev) {

        bev.setOnDragDone(new EventHandler <DragEvent>() {

            @Override
            public void handle(final DragEvent e) {
                e.consume();
            }
        });
    }

    /*+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++*/

    /**
     * To use in place of setOnDragOver. It's like calling setOnDragOver with an Event
     * Handler already written for this particular case.
     * @param bv the BoardView (target) to call the setOnDragOver.
     */
    public void getOnDragOver(final BoardView bv) {

        bv.setOnDragOver(new EventHandler <DragEvent>() {

            @Override
            public void handle(final DragEvent e) {

                if (e.getDragboard().hasImage()) {
                    /* allow for both copying and moving, whatever user chooses */
                    e.acceptTransferModes(TransferMode.COPY_OR_MOVE);
                }

                e.consume();
            }
        });
    }
}