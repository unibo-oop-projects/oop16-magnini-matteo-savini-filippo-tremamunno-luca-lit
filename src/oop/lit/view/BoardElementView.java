package oop.lit.view;

import javafx.scene.shape.Circle;
import oop.lit.model.BoardElementModel;

/**
 * An object used to show a BoardElement to the user.
 */
public class BoardElementView extends GameElementView {

    private final BoardElementModel bem;
    private final Circle circle = new Circle();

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
        this.circle.setCenterX(this.bem.getPosition().getX());
        this.circle.setCenterY(this.bem.getPosition().getY());
        this.circle.setRadius(this.getRadius());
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
    }

    // The circle used to allow rotation must be big enough to hold the whole
    // BoardElementModel inside itself. Assuming that the image is a rectangle,
    // since it has both a height and a width, we can get the radius of the circle
    // by finding the length of the rectangle's diagonal with Pythagorean theorem.
    private double getRadius() {
        return Math.sqrt(Math.pow(this.bem.getSize().getX(), 2.0) + Math.pow(this.bem.getSize().getY(), 2.0));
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

    /**
     * @return the distance (is a constant) between the circle and the center of
     *         the image.
     */
    public double getDistance() {
        return (this.getRadius());
    }
}
