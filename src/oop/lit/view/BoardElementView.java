package oop.lit.view;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import oop.lit.model.BoardElementModel;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;

/**
 * An object used to show a BoardElement to the user.
 */
public class BoardElementView extends GameElementView {

    private static final double CIRCLE_RADIUS = 8.0;
    private static final double CIRCLE_OFFSET = 30.0;
    private static final double RECTANGLE_STROKE_WIDTH = 20;
    private final BoardElementModel bem;
    private final Circle circle;
    private final Rectangle rectangle;
    private boolean dragAndDrop = true;
    private boolean resize = true;
    private double width = this.getBoundsInParent().getWidth();
    private double height = this.getBoundsInParent().getHeight();

    /**
     * Public constructor for initializing the BoardElementModel field,
     * attaching an observer (the class itself) to it, defining its
     * characteristics (position, size and rotation angle) and those of the
     * field of type Circle.
     * 
     * @param bem
     *            to create a field which has access to all the methods of the
     *            BoardElementModel interface
     * @param group
     *            the group the BoardElementModel is associated to (needed for
     *            superclass constructor
     */
    public BoardElementView(final BoardElementModel bem, final ElementGroupView group) {
        super(bem, group);
        this.bem = bem;
        this.bem.attach(this);
        this.circle = new Circle();
        this.circle.setRadius(CIRCLE_RADIUS);
        this.circle.setFill(Color.GREEN);
        this.setCircle();
        this.rectangle = new Rectangle();
        this.rectangle.setFill(Color.AQUAMARINE);
        this.setRectangle();
        System.out.println("WIDTH: " + width);
        System.out.println("HEIGHT: " + height);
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

    // Esegue il "refresh", l'aggiornamento delle caratteristiche del
    // BoardElementModel alla situazione
    // corrente, poi fa lo stesso per i campi oldPosition e oldRotation che
    // serviranno alla prossima
    // trasformazione (di rotazione o traslazione).
    private void refresh() {
        this.setTranslateX(bem.getPosition().getX());
        this.setTranslateY(bem.getPosition().getY());
        this.width = this.getImage().getWidth() * bem.getScale();
        this.height = this.getImage().getHeight() * bem.getScale();
        this.setScaleX(bem.getScale());
        this.setScaleY(bem.getScale());
        this.setRotate(bem.getRotation());
        this.setCircle();
        this.setRectangle();
        System.out.println("WIDTH: " + width);
        System.out.println("HEIGHT: " + height);
        System.out.println("SCALE FACTOR: " + bem.getScale());
    }

    // L'override del metodo setSelectionBorder nella superclasse fa sì che
    // nella board gli elementi
    // selezionati non presentino solo il riquadro evidenziato, ma anche il
    // cerchietto che permette
    // all'utente di manipolarli.
    @Override
    public void setSelectionBorder(final boolean state) {
        super.setSelectionBorder(!state); // Ho dovuto negare state perchè
                                          // ottengo il comportamento
        this.circle.setVisible(!state); // inverso a quello che mi aspetto.
                                        // Controllare il punto
        this.rectangle.setVisible(!state); // in cui si chiama questo metodo !!!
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
     * @return the object (in this case a Rectangle) used to see margin element.
     */
    public Rectangle getRectangle() {
        return this.rectangle;
    }

    private void setCircle() {
        this.circle.setCenterX(getPosition().getX()
                + ((Math.sin(Math.toRadians(bem.getRotation()))) * ((height / 2) + CIRCLE_OFFSET * bem.getScale())));
        this.circle.setCenterY(getPosition().getY()
                - ((Math.cos(Math.toRadians(bem.getRotation()))) * ((height / 2) + CIRCLE_OFFSET * bem.getScale())));
        this.circle.setRadius(CIRCLE_RADIUS * Math.sqrt(bem.getScale()));
    }

    private void setRectangle() {
        this.rectangle.setWidth(getImage().getWidth() + RECTANGLE_STROKE_WIDTH);
        this.rectangle.setHeight(getImage().getHeight() + RECTANGLE_STROKE_WIDTH);
        this.rectangle.setTranslateX(this.translateXProperty().getValue() - RECTANGLE_STROKE_WIDTH / 2);
        this.rectangle.setTranslateY(this.translateYProperty().getValue() - RECTANGLE_STROKE_WIDTH / 2);
        this.rectangle.setRotate(this.rotateProperty().getValue());
        this.rectangle.setScaleX(this.scaleXProperty().getValue());
        this.rectangle.setScaleY(this.scaleYProperty().getValue());
    }

    /**
     * @return the distance between BoardElement center and the circle.
     */
    /*
     * public double getDistance() { return new
     * Vector2DImpl(circle.getCenterX(), circle.getCenterY()) .getDistance(new
     * Vector2DImpl(getBoardElement().getPosition().getX(),
     * getBoardElement().getPosition().getY())); }
     */

    /**
     * @return the value of the DragAndDrop boolean
     */
    public final boolean isDragAndDrop() {
        return dragAndDrop;
    }

    /**
     * @param dragAndDrop
     *            the dragAndDrop to set
     */
    public final void setDragAndDrop(final boolean dragAndDrop) {
        this.dragAndDrop = dragAndDrop;
    }

    /**
     * @return the vale of the isResize boolean
     */
    public final boolean isResize() {
        return resize;
    }

    /**
     * @param resize
     *            the resize to set
     */
    public final void setResize(final boolean resize) {
        this.resize = resize;
    }

    /**
     * @return the center position of this element.
     */
    public Vector2D getPosition() {
        return new Vector2DImpl(getBoundsInParent().getMinX() + getBoundsInParent().getWidth() / 2, getBoundsInParent()
                .getMinY() + getBoundsInParent().getHeight() / 2);
    }

    /**
     * @return the center position of this element.
     */
    public Vector2D getScreenPosition() {

        return getPosition();
    }

    /**
     * @return the actual height of the image.
     */
    public double getHeight() {
        return this.height;
    }

    /**
     * @return the actual width of the image.
     */
    public double getWidth() {
        return this.width;
    }
}
