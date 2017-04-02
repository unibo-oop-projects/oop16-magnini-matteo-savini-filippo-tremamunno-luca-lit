package oop.lit.view;

import java.util.Observable;
import java.util.Observer;

import javafx.scene.image.ImageView;

/**
 * A wrapper for class ElementView. It allows to use methods that are implemented only for class
 * ImageView, this is necessary for many operations.
 *
 */
public class BoardElementView extends ImageView implements Observer {

    @Override
    public void update(final Observable o, final Object arg) {
        // TODO Auto-generated method stub
    }
}
