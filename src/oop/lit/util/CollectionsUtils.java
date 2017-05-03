package oop.lit.util;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * A utility class about collections.
 */
public final class CollectionsUtils {
    private CollectionsUtils() {
        //hide constructor
    }

    /**
     * Get a map containing all provided elements as values. The key for an element is obtained using the provided function.
     * If two elements provide the same key a number will be added in order to differentiate them.
     * (A -> "a", B -> "a") --> (("a", A), ("a (1)", B))
     * @param elements
     *      the elements.
     * @param stringMapper
     *      a function used to get a string from the provided elements.
     * @return
     *      the map.
     *
     * @param <T>
     *      the elements type.
     */
    public static <T> Map<String, T> mapWithDifferentStrings(final Iterable<T> elements, final Function<T, String> stringMapper) {
        final Map<String, T> res = new HashMap<>();
        for (final T element : elements) {
            String name = stringMapper.apply(element);
            if (res.containsKey(name)) {
                int i = 1;
                while (res.containsKey(name + " (" + i + ")")) {
                    i++;
                }
                name = name + " (" + i + ")";
            }
            res.put(name, element);
        }
        return res;
    }
}
