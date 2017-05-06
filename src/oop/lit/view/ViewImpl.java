package oop.lit.view;

import java.util.Optional;

import javafx.scene.Scene;
import oop.lit.model.actions.Action;
import oop.lit.util.InputRequestsFactory;

/**
 * A class providing some basic view methods.
 */
public class ViewImpl implements View {

    private final Scene scene;

    /**
     * The class constructor.
     * 
     * @param scene
     *         the scene supplied from the MainApp
     */
    public ViewImpl(final Scene scene) {
        this.scene = scene;
    }

    @Override
    public InputRequestsFactory getInputRequestsFactory() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void showDialog(final String text, final Optional<Runnable> onConfirm) {
    // TODO Auto-generated method stub

    }

    @Override
    public void showAction(final Optional<String> text, final Action action) {
        // TODO Auto-generated method stub

    }

}
