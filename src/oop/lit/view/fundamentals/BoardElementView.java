package oop.lit.view.fundamentals;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import oop.lit.model.BoardElementModel;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;

/**
 * An object used to show a BoardElement to the user.
 */
public class BoardElementView extends GameElementView {

    private static final double RADIUS = 8.0;
    private static final double OFFSET = 16.0;
    private final BoardElementModel bem;
    private Vector2D oldPosition;
    private double oldRotation;
    private final double startingSemiDiagonal;
    private final double ratio;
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
        this.oldPosition = bem.getPosition();
        this.oldRotation = bem.getRotation();
        this.startingSemiDiagonal =
                Math.sqrt(Math.pow(bem.getSize().getX(), 2) + Math.pow(bem.getSize().getY(), 2)) / 2;
        this.ratio = Math.asin(bem.getSize().getY() / (2 * startingSemiDiagonal));
        setCircle();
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
        this.refresh();
    }

    private void refresh() {
        this.setTranslateX(getCardinalPoint().getX() + bem.getPosition().sub(oldPosition).getX());
        this.setTranslateY(getCardinalPoint().getY() + bem.getPosition().sub(oldPosition).getY());
        this.setScaleX(bem.getSize().getX());
        this.setScaleY(bem.getSize().getY());
        this.setRotate(oldRotation + bem.getRotation());
        this.setCircle();

        oldPosition = bem.getPosition();
        oldRotation = bem.getRotation();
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

    /*=================================================================================*/
    /*=== PRIVATE METHODES TO CALCULATE CARDINAL POINT, FOR MORE DETAILS READ BELOW ===*/
    /*=================================================================================*/

    /*
     * Return the current center of the element.
     */
    private Vector2D getPosition() {
        return new Vector2DImpl(getBoundsInParent().getMinX() + getBoundsInParent().getWidth() / 2,
                getBoundsInParent().getMinY() + getBoundsInParent().getHeight() / 2);
    }

    /*
     * The cardinal point is a peculiar point in scene space, it's individual for any ImageView
     * and it satisfies four rules:
     * 1- initially it's the same point of the North-East vertex of ImageView;
     * 2- it's immune to rotation transforms;
     * 3- it's immune to resize transforms;
     * 4- it changes to translate transforms.
     * The cardinal point is needed to perform correctly translate transforms.
     */
    private Vector2D getCardinalPoint() {
        return new Vector2DImpl(getPosition().getX() - Math.cos(ratio) * startingSemiDiagonal,
                getPosition().getY() - Math.sin(ratio) * startingSemiDiagonal);
    }
}
