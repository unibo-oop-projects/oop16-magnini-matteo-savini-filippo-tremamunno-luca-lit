package oop.lit.util;

import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/**
 * An implementation of an observable object.
 */
public abstract class AbstractObservable implements Observable {
    //TODO test delle weak reference se effettivamente funziona
    //non posso usare List<WeakReference<Observer>> perché WeakReference non fa override di equals;
    private final Map<Observer, Object> observersMap = new WeakHashMap<>();

    @Override
    public final void attach(final Observer o) {
        observersMap.put(o, null);
    }

    @Override
    public final void detach(final Observer o) {
        observersMap.remove(o);
    }

    /**
     * notifies all attached observers.
     */
    protected final void notifyObservers() {
        final Set<Observer> observers = observersMap.keySet();
        observers.forEach(Observer::notifyChange);
    }
}
