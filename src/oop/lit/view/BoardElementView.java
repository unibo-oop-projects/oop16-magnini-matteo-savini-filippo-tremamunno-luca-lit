package oop.lit.view;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import oop.lit.model.BoardElementModel;
import oop.lit.util.Vector2D;
import oop.lit.util.Vector2DImpl;

/**
 * An object used to show a BoardElement to the user.
 */
public class BoardElementView extends GameElementView {

    private static final double CIRCLE_RADIUS = 8.0;
    private static final double CIRCLE_OFFSET = 16.0;
    private final BoardElementModel bem;
    private final Pane clipPane = new Pane();
<<<<<<< HEAD
    private Vector2D oldPosition;
    private double oldRotation;
    private double startingSemiDiagonal;
    private double ratio;
=======

    private final double startingSemiDiagonal;
    private final double ratio;
>>>>>>> cc3b0d35db2854957dbc373c239899cfd2367640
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
     * @param group
     *         the group the BoardElementModel is associated to (needed for superclass constructor
     */
    public BoardElementView(final BoardElementModel bem, final ElementGroupView group) {
        super(bem, group);
        this.bem = bem;
        this.bem.attach(this);
        this.refresh();
<<<<<<< HEAD
        this.oldPosition = bem.getPosition();
        this.oldRotation = bem.getRotation();
        //this.startingSemiDiagonal = Math.sqrt(Math.pow(getImage().getWidth(), 2) + Math.pow(getImage().getHeight(), 2)) / 2;
        //this.ratio = Math.asin(bem.getSize().getY() / (2 * startingSemiDiagonal));
=======
        this.startingSemiDiagonal = Math.sqrt(Math.pow(bem.getSize().getX(), 2) + Math.pow(bem.getSize().getY(), 2)) / 2;
        this.ratio = Math.asin(bem.getSize().getY() / (2 * startingSemiDiagonal));
>>>>>>> cc3b0d35db2854957dbc373c239899cfd2367640
        //setCircle();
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
        this.startingSemiDiagonal = Math.sqrt(Math.pow(getImage().getWidth(), 2) + Math.pow(getImage().getHeight(), 2)) / 2;
        this.ratio = Math.asin(bem.getSize().getY() / (2 * startingSemiDiagonal));
        this.setTranslateX(bem.getPosition().getX());
        this.setTranslateY(bem.getPosition().getY());
        this.setScaleX(bem.getSize().getX());
        this.setScaleY(bem.getSize().getY());
<<<<<<< HEAD
        this.setRotate(/*oldRotation +*/ bem.getRotation());
        this.setCircle();
        System.out.println("REAL POSITION: " + getPosition());
        System.out.println("ROTAZIONE: " + bem.getRotation());

        oldPosition = bem.getPosition();
        oldRotation = bem.getRotation();
=======
        this.setRotate(bem.getRotation());
        this.setCircle();
>>>>>>> cc3b0d35db2854957dbc373c239899cfd2367640
    }

    /**
     * @return 
     *       the wrapped element.
     */
    public BoardElementModel getBoardElement() {
        return this.bem;
    }

    /**
     * @return 
     *       the object (in this case a Circle) used to allow rotation.
     */
    public Circle getCircle() {
        return this.circle;
    }

    private void setCircle() {
<<<<<<< HEAD
        this.circle.setRadius(RADIUS);
        this.circle.setFill(Color.GREEN);
        this.circle.setCenterX(getPosition().getX()
                + (Math.sin(Math.toRadians(bem.getRotation())) * ((getImage().getWidth() / 2) + OFFSET)));
        this.circle.setCenterY(getPosition().getY()
                - (Math.cos(Math.toRadians(bem.getRotation())) * ((getImage().getHeight() / 2) + OFFSET)));
        /*this.circle.setCenterX(getPosition().getX());
        this.circle.setCenterY(getPosition().getY());*/
        System.out.println("X POSITION: " + getPosition().getX());
        System.out.println("CERCHIO: X = " + circle.getCenterX() + " Y = " + circle.getCenterY());
=======
        this.circle.setRadius(CIRCLE_RADIUS);
        this.circle.setFill(Color.GREEN);
        /*this.circle.setCenterX(bem.getPosition().getX()
                + Math.sin(Math.toRadians(bem.getRotation()) * (bem.getSize().getX() / 2) + OFFSET));
        this.circle.setCenterY(bem.getPosition().getY()
                + Math.cos(Math.toRadians(bem.getRotation()) * (bem.getSize().getY() / 2) + OFFSET));*/
        this.circle.setCenterX(getCardinalPoint().getX());
        this.circle.setCenterY(getCardinalPoint().getY());
        System.out.println("SEMIDIAGONALE: " + startingSemiDiagonal);
>>>>>>> cc3b0d35db2854957dbc373c239899cfd2367640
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
     * @return 
     *       the value of the DragAndDrop boolean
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
     * @return 
     *       the vale of the isResize boolean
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

    // Di qui in poi si trovano due metodi privati che servono a calcolare il punto
    // cardinale. Maggiori informazioni nei commenti sopra ciascun metodo.

    // Restituisce la posizione corrente del centro del cerchio.
    private Vector2D getPosition() {
        return new Vector2DImpl(getBoundsInParent().getMinX() + getBoundsInParent().getWidth() / 2,
                getBoundsInParent().getMinY() + getBoundsInParent().getHeight() / 2);
    }

    // Il punto cardinale è un punto peculiare nello spazio della scena ed è individuale per ogni
    // ImageView. Soddisfa le seguenti 4 regole:
    // 1) all'inizio � nello stesso punto del vertice nord-est dell'ImageView;
    // 2) � immune a trasformazioni di rotazione;
    // 3) � immune a trasformazioni di ridimensionamento;
    // 4) cambia in caso di trasformazioni di traslazione.
    // Il punto cardinale è necessario al fine di eseguire correttamente operazioni di traslazione.
    private Vector2D getCardinalPoint() {
        return new Vector2DImpl(getPosition().getX() - Math.cos(ratio) * startingSemiDiagonal,
                getPosition().getY() - Math.sin(ratio) * startingSemiDiagonal);
    }
}
