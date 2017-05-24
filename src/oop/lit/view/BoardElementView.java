package oop.lit.view;

import javafx.geometry.Bounds;
import javafx.scene.image.ImageView;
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
    private final BoardElementModel bem;
    private final Circle circle;
    private boolean dragAndDrop = true;
    private boolean resize = true;
    private double width = this.getBoardElementImage().getBoundsInParent().getWidth();
    private double height = this.getBoardElementImage().getBoundsInParent().getHeight();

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
        this.refresh();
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

    // Esegue il "refresh", l'aggiornamento delle caratteristiche del BoardElementModel alla situazione
    // corrente, poi fa lo stesso per i campi oldPosition e oldRotation che serviranno alla prossima
    // trasformazione (di rotazione o traslazione).
    private void refresh() {
        super.getImageView().setTranslateX(bem.getPosition().getX());
        super.getImageView().setTranslateY(bem.getPosition().getY());
        this.width = this.getWidth() * bem.getScale();
        this.height = this.getHeight() * bem.getScale();
        super.getImageView().setScaleX(bem.getScale());
        super.getImageView().setScaleY(bem.getScale());
        super.getImageView().setRotate(bem.getRotation());
        this.setCircle();
        this.setSelectionBorder();
    }

    // L'override del metodo setSelectionBorder nella superclasse fa sì che nella board gli elementi
    // selezionati non presentino solo il riquadro evidenziato, ma anche il cerchietto che permette
    // all'utente di manipolarli.
    @Override
    public void setSelectionItems(final boolean state) {
        super.setSelectionItems(!state); // Ho dovuto negare state perchè
                                         // ottengo il comportamento inverso a quello che mi aspetto.
        this.circle.setVisible(!state);  // Controllare il punto in cui si chiama questo metodo !!!
    }

    // The rectangular selection border, after having been initialized in the superclass, is made translatable,
    // rotatable and resizable.
    private void setSelectionBorder() {
        super.setRectangle();
        super.getRectangle().setTranslateX(this.getImageView().translateXProperty().getValue() 
                - GameElementView.RECTANGLE_STROKE_WIDTH / 2);
        super.getRectangle().setTranslateY(this.getImageView().translateYProperty().getValue() 
                - GameElementView.RECTANGLE_STROKE_WIDTH / 2);
        super.getRectangle().setRotate(this.getImageView().rotateProperty().getValue());
        super.getRectangle().setScaleX(this.getImageView().scaleXProperty().getValue());
        super.getRectangle().setScaleY(this.getImageView().scaleYProperty().getValue());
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
    public Rectangle getSelectionBorder() {
        return super.getRectangle();
    }

    private void setCircle() {
        this.circle.setCenterX(getPosition().getX()
                + ((Math.sin(Math.toRadians(bem.getRotation()))) * ((height / 2) + CIRCLE_OFFSET
                        * super.getImageView().scaleXProperty().getValue())));
        this.circle.setCenterY(getPosition().getY()
                - ((Math.cos(Math.toRadians(bem.getRotation()))) * ((height / 2) + CIRCLE_OFFSET
                        * super.getImageView().scaleXProperty().getValue())));
        this.circle.setRadius(CIRCLE_RADIUS * Math.sqrt(super.getImageView().scaleXProperty().getValue()));
    }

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
     * @return the ImageView associated to this BoardElementView.
     */
    public ImageView getBoardElementImage() {
        return super.getImageView();
    }

    /**
     * @return the center position of this element.
     */
    public Vector2D getPosition() {
        return new Vector2DImpl(super.getImageView().getBoundsInParent().getMinX() + super.getImageView().getBoundsInParent().getWidth() / 2, 
                                super.getImageView().getBoundsInParent().getMinY() + super.getImageView().getBoundsInParent().getHeight() / 2);
    }

    /**
     * @return the center position of this element.
     */
    public Vector2D getScenePosition() {
        final Bounds boundsInScene = super.getImageView().localToScene(super.getImageView().getBoundsInLocal());
        return new Vector2DImpl(boundsInScene.getMinX() + boundsInScene.getWidth() / 2, boundsInScene.getMinY()
                + boundsInScene.getHeight() / 2);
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
