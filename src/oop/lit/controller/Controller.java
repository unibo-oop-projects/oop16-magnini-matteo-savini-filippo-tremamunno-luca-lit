/* 
 * This is the class Controller. 
 * For the moment this class has the following inner class:
 * GetOnDragDetected;
 * GetOnDragDropped;
 * GetOnDragDone;
 * GetOnDragOver.
 * They must be used as Event Handler in the relative methods
 * (example: GetOnDragDetected inside setOnDragDetected(...))
 * 
 * This class requires:
 * A class called Model (in package Model) that contains a method getSource (in future the
 * name could change in getSelected or something similar) that returns the Game/BoardElement
 * selected by the user in this moment. In package Model a class called GameElement that
 * contains the methods getter and setter for x and y (coordinates of an image (this isn't the
 * Image class in JavaFX!)) and getter for width and height (size of an image).
 * In package View a class called BoardElementView that extends ImageView and that implements
 * an observer. It must have a field for BoardElement. 
 */
package oop.lit.controller;

import javafx.event.EventHandler;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import oop.lit.model.Model; /*EXPECTED ERROR UNTIL THE REQUIREMENTS AREN'T SATISFIED!!!*/
import oop.lit.view.View; /*EXPECTED ERROR UNTIL THE REQUIREMENTS AREN'T SATISFIED!!!*/

/**
 * The Controller receives from the View the user commands and it changes the Model.
 */
public class Controller {

    /*EXPECTED ERROR UNTIL THE REQUIREMENTS AREN'T SATISFIED!!!*/
    private final Model m;

    /*EXPECTED ERROR UNTIL THE REQUIREMENTS AREN'T SATISFIED!!!*/
    /**
     * Constructor for Controller.
     * @param m needed to initialize the relative field.
     * It's necessary for the following methods.
     */
    public Controller(Model m) {
        super();
        this.m = m;
    }

    /*+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++*/

    /* EXPECTED ERRORS UNTIL THE REQUIREMENTS AREN'T SATISFIED!!!*/
    /**
     * Event Handler to use into the method setOnDragDetected.
     * The element (source) must call setOnDragDetected with this class as argument
     * if it can be dragged and dropped on an other element (target).
     */
    public class GetOnDragDetected implements EventHandler<MouseEvent> {

        private final BoardElementView gew;

        /**
         * Constructor for Controller.
         * @param gew needed to initialize the relative field.
         * It's necessary to know the source.
         */
        public GetOnDragDetected(final BoardElementView gew) {
            super();
            this.gew = gew;
        }

        @Override
        public void handle(final MouseEvent e) {

            /* allow any transfer mode */
            Dragboard db = gew.startDragAndDrop(TransferMode.ANY);
            final ClipboardContent content = new ClipboardContent();
            content.putImage(gew.getImage());
            db.setContent(content);

            e.consume();
        }
    }

    /*+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++*/

    /**
     * Event Handler to use into the method setOnDragDropped.
     * The object (target) that take the element (source)
     * must call setOnDragDropped with this class as argument.
     */
    public class GetOnDragDropped implements EventHandler<DragEvent> {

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
            m.getSource().setX(e.getX()-m.getSource().getWidth()/2);
            m.getSource().setY(e.getY()-m.getSource().getHeight()/2);

            /* let the source know whether the image was successfully transferred and used */
            e.setDropCompleted(success);

            e.consume();
        }
    }

    /*+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++*/

    /**
     * Event Handler to use into the method setOnDragDone.
     * The element (source) must call setOnDragDone with this class as argument
     * if it can be dragged and dropped on an other element (target).
     */
    public class GetOnDragDone implements EventHandler<DragEvent> {

        @Override
        public void handle(final DragEvent e) {
            e.consume();
        }
    }

    /*+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++*/

    /**
     * Event Handler to use into the method setOnDragOver.
     * The object (target) that take the element (source)
     * must call setOnDragOver with this class as argument.
     */
    public class GetOnDragOver implements EventHandler<DragEvent> {

        @Override
        public void handle(final DragEvent e) {

            if (e.getDragboard().hasImage()) {
                /* allow for both copying and moving, whatever user chooses */
                e.acceptTransferModes(TransferMode.COPY_OR_MOVE);
            }

            e.consume();
        }
    }
}