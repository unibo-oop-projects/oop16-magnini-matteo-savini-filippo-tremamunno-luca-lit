package oop.lit.util;

import java.util.Random;

/**
 * A singleton Math.Random instance.
 */
public final class RandomSingleton {
    private static final Random SINGLETON = new Random(System.nanoTime());

    private RandomSingleton() {
    }

    /**
     * @return
     *      a Math.Random instance.
     */
    public static Random get() {
        return SINGLETON;
    }
}
