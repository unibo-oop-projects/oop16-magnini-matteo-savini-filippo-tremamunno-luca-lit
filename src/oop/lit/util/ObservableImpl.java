package oop.lit.util;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/**
 * An implementation of an observable object.
 * Attached observers are not serialized.
 */
public class ObservableImpl implements Observable {
    //TODO test delle weak reference se effettivamente funziona
    //non posso usare List<WeakReference<Observer>> perché WeakReference non fa override di equals;
    private final transient Map<Observer, Object> observersMap = new WeakHashMap<>();

    /**
     * 
     */
    protected ObservableImpl() {
        //Non voglio instanziarlo di per se, e non ha senso farlo abstract.
    }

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
        final Set<Observer> observers = new HashSet<>(observersMap.keySet());
        observers.forEach(Observer::notifyChange);
    }
}
