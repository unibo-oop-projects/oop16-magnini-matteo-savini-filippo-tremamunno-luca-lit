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
    /*=========================== DRAG AND DROP CONSTRUCTOR ===========================*/
    /*=================================================================================*/
    /**
     * @return
     *      a DragAndDropEventHandler.
     */
    public DragAndDrop dragAndDropConstructor() {
        return new DragAndDropImpl(gm);
    }

    /*=================================================================================*/
    /*============================= SELECTION CONSTRUCTOR =============================*/
    /*=================================================================================*/
    /**
     * @return
     *      a SelectionEventHandler.
     */
    public Selection selectionConstructor() {
        return new SelectionImpl(gm);
    }

    /*=================================================================================*/
    /*============================== ROTATION CONSTRUCTOR =============================*/
    /*=================================================================================*/
    /**
     * @return
     *      a Rotation.
     */
    public Rotation rotationConstructor() {
        return new RotationImpl(gm);
    }

    /*=================================================================================*/
    /*============================== RESIZE CONSTRUCTOR ===============================*/
    /*=================================================================================*/
    /**
     * @return
     *      a Resize.
     */
    public Resize resizeConstructor() {
        return new ResizeImpl(gm);
    }
}