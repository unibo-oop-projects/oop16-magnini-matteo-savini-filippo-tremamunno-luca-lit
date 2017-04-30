/* 
 * This is the class Controller. 
 * Using this class the View can call all the other methods that it needs. They're implemented
 * in the rest of the classes inside this package.
 */
package oop.lit.controller;

import oop.lit.controller.base.BaseCreator;
import oop.lit.controller.geometry.GeometryCreator;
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
    /*================================ GEOMETRY CREATOR ===============================*/
    /*=================================================================================*/
    /**
     * @return
     *      a GeometryCreator.
     */
    public GeometryCreator geometryCreator() {
        return new GeometryCreator(gm);
    }

    /*=================================================================================*/
    /*================================== BASE CREATOR =================================*/
    /*=================================================================================*/
    /**
     * @return
     *      a BaseCreator.
     */
    public BaseCreator baseConstructor() {
        return new BaseCreator(gm);
    }
}