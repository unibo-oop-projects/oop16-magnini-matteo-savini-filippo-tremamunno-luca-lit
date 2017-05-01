package oop.lit.view.fundamentals;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import oop.lit.model.BoardElementModel;
import oop.lit.util.Vector2DImpl;

/**
 * An object used to show a BoardElement to the user.
 */
public class BoardElementView extends GameElementView {

    private final BoardElementModel bem;
    private static final double RADIUS = 8.0;
    private static final double OFFSET = 16.0;
    private final Circle circle = new Circle();
    private boolean dragAndDrop = true;
    private boolean resize = true;

    /**
     * Public constructor for initializing the BoardElementModel field, attaching an observer (the class
     * itself) to it, defining its characteristics (position, size and rotation angle) and those of the
     * field of type Circle.
     * 
     * @param bem
     *         to create a field which has access to all the methods of the BoardElementModel interface
     */
    public BoardElementView(final BoardElementModel bem) {
        super(bem);
        this.bem = bem;
        this.bem.attach(this);
        this.setCharacteristics();
    }

    /**
     * The main method for the correct implementation of the Observer pattern.
     * First, it calls the method of the same name in the superclass to update
     * the GameElementModel, then the setCharacteristics() method to notify the
     * changes in size, location and rotation of the BoardElementModel.
     */
    @Override
    public void notifyChange() {
        super.notifyChange();
        this.setCharacteristics();
    }

    // A private method that updates location, size and rotation of the
    // BoardElementModel each time it's called. It's private because it's also
    // used by the constructor at the moment of creating the new instance of
    // BoardElementModel and constructors want exclusively private methods.
    private void setCharacteristics() {
        this.relocate(bem.getPosition().getX(), bem.getPosition().getY());
        this.resize(bem.getSize().getX(), bem.getSize().getY());
        this.setRotate(bem.getRotation());
        this.setCircle();
    }

    /**
     * @return the wrapped element.
     */
    public BoardElementModel getBoardElement() {
        return this.bem;
    }

    /**
     * @return the object (in this case a Circle) used to allow rotation.
     */
    public Circle getCircle() {
        return this.circle;
    }

    private void setCircle() {
        this.circle.setRadius(RADIUS);
        this.circle.setFill(Color.GREEN);
        this.circle.setCenterX(bem.getPosition().getX()
                + Math.sin(Math.toRadians(bem.getRotation()) * (bem.getSize().getX() / 2) + OFFSET));
        this.circle.setCenterY(bem.getPosition().getY()
                + Math.cos(Math.toRadians(bem.getRotation()) * (bem.getSize().getY() / 2) + OFFSET));
    }

    /**
     * @return
     *      the distance between BoardElement center and the circle.
     */
    public double getDistance() {
        return new Vector2DImpl(circle.getCenterX(), circle.getCenterY())
            .getDistance(new Vector2DImpl(getBoardElement().getPosition().getX(), getBoardElement().getPosition().getY()));
    }

    /**
     * @return the isDragAndDrop
     */
    public final boolean isDragAndDrop() {
        return dragAndDrop;
    }

    /**
     * @param dragAndDrop the dragAndDrop to set
     */
    public final void setDragAndDrop(final boolean dragAndDrop) {
        this.dragAndDrop = dragAndDrop;
    }

    /**
     * @return the isResize
     */
    public final boolean isResize() {
        return resize;
    }

    /**
     * @param resize the resize to set
     */
    public final void setResize(final boolean resize) {
        this.resize = resize;
    }
}
