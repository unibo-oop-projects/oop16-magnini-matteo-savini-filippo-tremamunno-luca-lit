package oop.lit.controller.geometry;

import oop.lit.model.GameModel;

/**
 * The class allow to have singletons for any type of geometry transformation.
 */
public class GeometryCreator {

    private final DragAndDrop dragAndDrop;
    private final Resize resize;
    private final Rotation rotation;

    /**
     * @param gm
     *      GameModel needed.
     */
    public GeometryCreator(final GameModel gm) {
        super();
        this.dragAndDrop = new DragAndDropImpl(gm);
        this.resize = new ResizeImpl(gm);
        this.rotation = new RotationImpl(gm);
    }

    /**
     * @return the dragAndDrop
     */
    public final DragAndDrop getDragAndDrop() {
        return dragAndDrop;
    }

    /**
     * @return the resize
     */
    public final Resize getResize() {
        return resize;
    }

    /**
     * @return the rotation
     */
    public final Rotation getRotation() {
        return rotation;
    }
}
