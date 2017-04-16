package oop.lit.view;

import javafx.scene.image.ImageView;
import oop.lit.model.GameElementModel;
import oop.lit.util.Observer;

/**
 * The class wraps a GameElementModel and also works as its observer. Moreover, it's the recipient
 * for all the event handlers supplied by the project's controller.
 */

public class GameElementView extends ImageView implements Observer {

    private final GameElementModel gem;

    /**
     * Public constructor for initializing the GameElementModel field, attaching an observer to it
     * (the class itself) and setting the image of this class (method inherited by ImageView) by
     * taking it from the GameElementModel via its getter.
     * 
     * @param gem
     *          to initialize a field which has access to all the methods of the GameElementModel interface
     */
    public GameElementView(final GameElementModel gem) {
        this.gem = gem;
        this.setImage(gem.getImage());
        this.gem.attach(this);
    }

    @Override
    public void notifyChange() {
        this.setImage(gem.getImage());
    }

    /**
     * A simple getter for the main field of this class.
     * 
     * @return
     *       the GameElementModel.
     */
    public GameElementModel getGameElementModel() {
        return this.gem;
    }

}
