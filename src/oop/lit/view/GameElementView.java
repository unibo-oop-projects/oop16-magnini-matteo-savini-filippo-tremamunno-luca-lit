package oop.lit.view;

import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import oop.lit.model.GameElementModel;
import oop.lit.util.Observer;

/**
 * The class wraps a GameElementModel and also works as its observer.
 */

public class GameElementView extends ImageView implements Observer {

    private static final double RECTANGLE_STROKE_WIDTH = 10.0;

    private final GameElementModel gem;
    private final ElementGroupView egv;
    private final Rectangle rectangle;

    /**
     * Public constructor for initializing the GameElementModel field, attaching an observer to it
     * (the class itself) and setting the image of this class (method inherited by ImageView) by
     * taking it from the GameElementModel via its getter.
     * 
     * @param gem
     *          to initialize a field which has access to all the methods of the GameElementModel interface
     * @param group
     *         the group the GameElementModel is associated to
     */
    public GameElementView(final GameElementModel gem, final ElementGroupView group) {
        this.gem = gem;
        this.setImage(FXImageLoader.get().getFXImage(gem.getImage()));
        this.gem.attach(this);
        this.egv = group;
        this.rectangle = new Rectangle();
        this.rectangle.setFill(Color.TRANSPARENT);
        this.rectangle.setStrokeWidth(RECTANGLE_STROKE_WIDTH);
        this.rectangle.setStroke(Color.AQUAMARINE);
        this.rectangle.setTranslateX(this.translateXProperty().getValue() - RECTANGLE_STROKE_WIDTH / 2);
        this.rectangle.setTranslateY(this.translateYProperty().getValue() - RECTANGLE_STROKE_WIDTH / 2);
    }

    @Override
    public void notifyChange() {
        this.setImage(FXImageLoader.get().getFXImage(gem.getImage()));
    }

    /**
     * The method adapts the rectangle containing the ImageView to the latter's size. Another method in a
     * subclass will then enable resizing it, rotating it, etc.
     */
    protected void setRectangle() {
        this.rectangle.setTranslateX(this.translateXProperty().getValue() - RECTANGLE_STROKE_WIDTH / 2);
        this.rectangle.setTranslateY(this.translateYProperty().getValue() - RECTANGLE_STROKE_WIDTH / 2);
        this.rectangle.setWidth(getImage().getWidth() + RECTANGLE_STROKE_WIDTH);
        this.rectangle.setHeight(getImage().getHeight() + RECTANGLE_STROKE_WIDTH);
    }

    /**
     * When this method is called, it activates or de-activates the border around the imageView of 
     * this gameElementView.
     *
     * @param state
     *         the selection state of the gameElementView
     */
    public void setSelectionItems(final boolean state) {
        this.rectangle.setVisible(state);
    }

    /**
     * A simple getter for the main field of this class.
     * 
     * @return
     *         the GameElementModel.
     */
    public GameElementModel getGameElementModel() {
        return this.gem;
    }

    /**
     * @return
     *         the ElementGroupView to which GameElementView belongs.
     */
    public ElementGroupView getGroup() {
        return this.egv;
    }

    /**
     * @return 
     *         the object (in this case a Rectangle) used to see margin element.
     */
    public Rectangle getRectangle() {
        return this.rectangle;
    }

    /**
     * @return
     *         the static field defining the width of the ImageView border rectangle.
     */
    public double getStrokeWidth() {
        return RECTANGLE_STROKE_WIDTH;
    }
}
