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
    // BoardElementModel inside itself. The visible BEM is therefore assumed to
    // be always a square image, where the side is as long as the largest item
    // between its width and its height. The radius is then simply calculated as
    // the length of the side multiplied for the square root of 2 and divided by 2.
    private double getRadius() {

        if (this.bem.getSize().getX() >= this.bem.getSize().getY()) {
            return (this.bem.getSize().getX() * Math.sqrt(2.0) / 2.0);
        } else {
            return (this.bem.getSize().getY() * Math.sqrt(2.0) / 2.0);
        }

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
