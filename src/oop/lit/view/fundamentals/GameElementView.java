package oop.lit.view.fundamentals;

import javafx.scene.image.ImageView;
import oop.lit.model.GameElementModel;
import oop.lit.util.Observer;
import oop.lit.view.visible.ElementGroupView;

/**
 * The class wraps a GameElementModel and also works as its observer.
 */

public class GameElementView extends ImageView implements Observer {

    private final GameElementModel gem;
    private ElementGroupView egv;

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
        this.setImage(FXImageLoader.get().getFXImage(gem.getImage()));
        this.gem.attach(this);
    }

    @Override
    public void notifyChange() {
        this.setImage(FXImageLoader.get().getFXImage(gem.getImage()));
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

    /**
     * @return
     *      the ElementGroupView to which GameElementView belongs.
     */
    public ElementGroupView getGroup() {
        /*
         * Unwritten field: oop.lit.view.fundamentals.GameElementView.egv
         * [Troubling(12), Normal confidence]
         * 
         * Questo perchè non è istanziato egv da nessuna parte. Quando si crea un
         * GameElementModel questo campo dovrà contenere il gruppo al quale è
         * associato. Necessario per permettere le operazioni del Controller.
         */
        return this.egv;
    }
}
