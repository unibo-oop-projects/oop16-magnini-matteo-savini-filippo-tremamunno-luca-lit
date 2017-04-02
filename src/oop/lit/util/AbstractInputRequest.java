package oop.lit.util;

/**
 * Partial implementation defining the constructor and the getLabel, getStoredValue, hashcode and equals methods.
 *
 * @param <T>
 *      the type of input needed.
 */
public abstract class AbstractInputRequest<T> implements InputRequest<T> {
    private final String label;
    private T value;

    /**
     * @param label
     *      a description of what the input will be used for
     */
    public AbstractInputRequest(final String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return this.label;
    }

    @Override
    public T getStoredValue() {
        return this.value;
    }

    /**
     * Sets the stored value.
     * @param value
     *      the value inserted by the user.
     */
    protected void setStoredValue(final T value) {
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
        if (getClass() != obj.getClass()) {
            return false;
        }
        final AbstractInputRequest<?> other = (AbstractInputRequest<?>) obj;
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
