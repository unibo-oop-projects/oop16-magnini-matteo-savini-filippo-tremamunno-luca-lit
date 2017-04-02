package oop.lit.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import oop.lit.util.InputRequest;
import oop.lit.util.InputRunnable;

/**
 * main implementation of input requester.
 */
public class InputRequesterImpl implements InputRequester {
    private final List<Runnable> storeFuncs = new ArrayList<>();
    private InputRunnable onConfirmAction;
    private boolean shown;

    /**
     * creates an InputRequester.
     */
    public InputRequesterImpl() {
        //TODO inizializzare i componenti della dialog
        //TODO il pulsante di conferma dovrà prima effettuare le varie store, poi la onConfirmAction
    }

    @Override
    public void addRequest(final InputRequest<?> request) {
        Objects.requireNonNull(request);
        this.checkShown();
        //TODO usare request.getPane() per costruire man mano la dialog
        storeFuncs.add(() -> request.storeValue());
    }

    @Override
    public void setOnConfirmAction(final InputRunnable task) {
        Objects.requireNonNull(task);
        this.checkShown();
        this.onConfirmAction = task;
    }

    @Override
    public void show() {
        this.checkShown();
        if (storeFuncs.isEmpty() || onConfirmAction == null) {
            throw new IllegalStateException("No requests or onConfirmActions not set");
        }
        this.shown = true;
        //TODO mostrare la dialog
    }

    private void checkShown() {
        if (this.shown) {
            throw new IllegalStateException("Dialog is being shown");
        }
    }
}
