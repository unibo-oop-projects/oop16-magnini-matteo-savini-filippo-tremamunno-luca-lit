package oop.lit.model.actions;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

import oop.lit.util.InputRequest;

/**
 * A partial implementation of an Action.
 */
public abstract class AbstractAction implements Action {
    private final String label;

    /**
     * @param label
     *      a brief description of the action.
     */
    protected AbstractAction(final String label) {
        Objects.requireNonNull(label);
        this.label = label;
    }

    @Override
    public String getLabel() {
        return this.label;
    }

    @Override
    public boolean canBePerformed() {
        return true;
    }

    @Override
    public List<InputRequest<?>> getRequests() {
        return Collections.emptyList();
    }
}
