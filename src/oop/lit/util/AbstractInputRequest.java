package oop.lit.util;

import java.util.Optional;

/**
 * Partial implementation defining the constructor and the getLabel, getStoredValue, hashcode and equals methods.
 *
 * @param <T>
 *      the type of input needed.
 */
public abstract class AbstractInputRequest<T> implements InputRequest<T> {
    private final String label;
    private Optional<T> value = Optional.empty();

    /**
     * @param label
     *      a description of what the input will be used for
     */
    protected AbstractInputRequest(final String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return this.label;
    }

    @Override
    public Optional<T> getStoredValue() {
        return this.value;
    }

    /**
     * Sets the stored value.
     * @param value
     *      the value inserted by the user.
     */
    protected void setStoredValue(final Optional<T> value) {
        this.value = value;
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
        if (!(obj instanceof AbstractInputRequest)) {
            return false;
        }
        final InputRequest<?> other = (InputRequest<?>) obj;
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
