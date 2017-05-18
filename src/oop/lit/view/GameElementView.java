package oop.lit.view;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.css.PseudoClass;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import oop.lit.model.GameElementModel;
import oop.lit.util.Observer;

/**
 * The class wraps a GameElementModel and also works as its observer.
 */

public class GameElementView extends ImageView implements Observer {

    private final GameElementModel gem;
    private final ElementGroupView egv;

    private final PseudoClass imageViewBorder;
    private final BorderPane imageViewWrapper = new BorderPane(this);
    private final BooleanProperty imageViewBorderActive;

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

        this.imageViewBorder = PseudoClass.getPseudoClass("border");
        this.imageViewWrapper.getStyleClass().add("image-view-wrapper");
        this.imageViewBorderActive = new SimpleBooleanProperty() {
            @Override
            protected void invalidated() {
                imageViewWrapper.pseudoClassStateChanged(imageViewBorder, get());
            }
        };

        this.setOnMouseClicked(ev -> imageViewBorderActive.set(!imageViewBorderActive.get()));
    }

    @Override
    public void notifyChange() {
        this.setImage(FXImageLoader.get().getFXImage(gem.getImage()));
    }

    /**
     * When this method is called, it activates or de-activates the border around the imageView of 
     * this gameElementView.
     *
     * @param state
     *         the selection state of the gameElementView
     */
    public void setSelectionBorder(final boolean state) {
        this.imageViewBorderActive.set(state);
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
}
