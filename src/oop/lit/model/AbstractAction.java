package oop.lit.model;

import java.util.Objects;
import java.util.Set;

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
    public AbstractAction(final String label) {
        Objects.requireNonNull(label);
        this.label = label;
    }

    @Override
    public String getLabel() {
        return this.label;
    }

    @Override
    public final boolean isCompatible(final Action action) {
        Objects.requireNonNull(action);
        if (!this.canBeGroupPerformed() || !action.canBeGroupPerformed() || !this.equals(action)) {
            return false;
        }
        //check if both require the same input
        final Set<InputRequest<?>> thisInput = this.getRequests();
        final Set<InputRequest<?>> otherInput = action.getRequests();
        if (thisInput.size() != otherInput.size()) {
            return false;
        }
        for (final InputRequest<?> ir : thisInput) {
            if (!otherInput.contains(ir)) {
                return false;
            }
        }
        return true;
    }
  //TODO GroupAction

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((label == null) ? 0 : label.hashCode());
        return result;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof AbstractAction)) {
            return false;
        }
        final AbstractAction other = (AbstractAction) obj;
        if (label == null) {
            if (other.label != null) {
                return false;
            }
        } else if (!label.equals(other.label)) {
            return false;
        }
        return true;
    }
}
