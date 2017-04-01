/* 
 * This is the class Controller. 
 * Using this class the View can call all the other methods that it needs. They're implemented
 * in the rest of the classes inside this package.
 */
package oop.lit.controller;

import javafx.event.EventHandler;
import javafx.scene.input.DragEvent;
import javafx.scene.input.MouseEvent;
import oop.lit.model.GameModel;
/*EXPECTED ERROR UNTIL THE REQUIREMENTS OF DRAGANDDROPEVENTHANDLER AREN'T SATISFIED!!!*/
import oop.lit.view.BoardElementView;

/**
 * The Controller receives from the View the user commands and it changes the Model.
 */
public class Controller {

    private final GameModel gm;
    private static DragAndDropEventHandler dadeh = new DragAndDropEventHandler();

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
    /*             BLOCK FOR CALLING THE METHODS OF DragAndDropEventHandler            */
    /*+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++---+++*/

    /**
     * Drag and drop active on source.
     * @param bev the BoardElementView that needs this specific EventHandler.
     * @return the return of getOnDragDetectedEH.
     */
    public EventHandler <MouseEvent> getOnDragDetected(final BoardElementView bev) {
        return dadeh.getOnDragDetectedEH(bev);
    }

    /**
     * Drag and drop ended on source.
     * @return the specific EventHandler for the method setOnDragDone.
     */
    public EventHandler <DragEvent> getOnDragDone() {
        return dadeh.getOnDragDoneEH();
    }

    /**
     * Drag and drop active on target.
     * @return the specific EventHandler for the method setOnDragOver (target).
     */
    public EventHandler <DragEvent> getOnDragOver() {
        return dadeh.getOnDragOverEH();
    }

    /**
     * Drag and drop ended on target.
     * @return the specific EventHandler for the method setOnDragDropped.
     */
    public EventHandler <DragEvent> getOnDragDropped() {
        return dadeh.getOnDragDroppedEH(gm);
    }
}