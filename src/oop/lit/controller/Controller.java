/* 
 * This is the class Controller. 
 * Using this class the View can call all the other methods that it needs. They're implemented
 * in the rest of the classes inside this package.
 */
package oop.lit.controller;

import oop.lit.model.GameModel;

/**
 * The Controller receives from the View the user commands and it changes the Model.
 */
public class Controller {

    private final GameModel gm;

    /**
     * Constructor for Controller.
     * @param gm
     *      needed to initialize the relative field.
     * It's necessary for the following methods.
     */
    public Controller(final GameModel gm) {
        super();
        this.gm = gm;
    }

    /*=================================================================================*/
    /*================== DRAG AND DROP EVENT HANDLER IMPL CONSTRUCTOR =================*/
    /*=================================================================================*/
    /**
     * Constructor for DragAndDropEventHandler.
     * @return
     *      a DragAndDropEventHandler.
     */
    public DragAndDropEventHandler dragAndDropConstructor() {
        return new DragAndDropEventHandlerImpl(gm);
    }

    /*=================================================================================*/
    /*==================== SELECTION EVENT HANDLER IMPL CONSTRUCTOR ===================*/
    /*=================================================================================*/
    /**
     * Constructor for SelectionEventHandler.
     * @return
     *      a SelectionEventHandler.
     */
    public SelectionEventHandler selectionConstructor() {
        return new SelectionEventHandlerImpl(gm);
    }

    /*=================================================================================*/
    /*==================== ROTATION EVENT HANDLER IMPL CONSTRUCTOR ====================*/
    /*=================================================================================*/
    /**
     * Constructor for RotationEventHandler.
     * @return
     *      a RotationEventHandler.
     */
    public RotationEventHandler rotationConstructor() {
        return new RotationEventHandlerImpl(gm);
    }
}