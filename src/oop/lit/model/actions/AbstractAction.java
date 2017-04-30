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
    protected AbstractAction(final String label) {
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
        result = prime * result + ((this.label == null) ? 0 : this.label.hashCode());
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
        if (this.label == null) {
            if (other.label != null) {
                return false;
            }
        } else if (!this.label.equals(other.label)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "AbstractAction [label=" + this.label + "]";
    }
}
