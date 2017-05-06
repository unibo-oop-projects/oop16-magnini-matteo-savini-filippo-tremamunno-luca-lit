package oop.lit.util;

import java.io.Serializable;
import java.util.Objects;

/**
 * A simple immutable pair.
 *
 * @param <X>
 *      the type of the first element in the pair.
 *
 * @param <Y>
 *      the type of the second element in the pair.
 */
public class Pair<X, Y> implements Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 3781710675642530568L;

    private final X first;
    private final Y second;

    /**
     * @param first
     *      the first element.
     * @param second
     *      the second element.
     */
    public Pair(final X first, final Y second) {
        Objects.requireNonNull(first);
        Objects.requireNonNull(second);
        this.first = first;
        this.second = second;
    }

    /**
     * @return the first element.
     */
    public X getFirst() {
        return this.first;
    }

    /**
     * @return the second element.
     */
    public Y getSecond() {
        return this.second;
    }
 
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((first == null) ? 0 : first.hashCode());
        result = prime * result + ((second == null) ? 0 : second.hashCode());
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
        final Pair<?, ?> other = (Pair<?, ?>) obj;
        if (first == null) {
            if (other.first != null) {
                return false;
            }
        } else if (!first.equals(other.first)) {
            return false;
        }
        if (second == null) {
            if (other.second != null) {
                return false;
            }
        } else if (!second.equals(other.second)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Pair [first=" + first + ", second=" + second + "]";
    }
}
