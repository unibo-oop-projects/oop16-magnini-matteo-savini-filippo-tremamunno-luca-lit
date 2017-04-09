package oop.lit.model.actions;

import java.util.Objects;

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
        if (!(obj instanceof Action)) {
            return false;
        }
        final Action other = (Action) obj;
        if (label == null) {
            if (other.getLabel() != null) {
                return false;
            }
        } else if (!label.equals(other.getLabel())) {
            return false;
        }
        return true;
    }
}
