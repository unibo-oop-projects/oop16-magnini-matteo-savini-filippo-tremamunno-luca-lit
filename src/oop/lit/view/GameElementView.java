package oop.lit.view;

import javafx.scene.image.ImageView;
import oop.lit.model.GameElementModel;
import oop.lit.util.Observer;

public class GameElementView extends ImageView implements Observer {

    private final GameElementModel gem;

    public GameElementView(GameElementModel gem) {
        this.gem = gem;
        this.setImage(gem.getImage());
        this.gem.attach(this);
    }

    @Override
    public void notifyChange() {
        this.setImage(gem.getImage());
    }

    public GameElementModel getGameElementModel() {
        return this.gem;
    }

}
