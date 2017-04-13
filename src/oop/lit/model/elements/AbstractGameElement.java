package oop.lit.model.elements;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import oop.lit.model.GameElementModel;
import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.util.AbstractObservable;

/**
 * A partial implementation of a GameElement, overriding equals method.
 * Complete implementations need to implement getActions, getMainAction and getImage methods.
 */
public abstract class AbstractGameElement extends AbstractObservable implements GameElement {
    private final String name;

    /**
     * @param name
     *      the name of this element.
     */
    public AbstractGameElement(final String name) {
        Objects.requireNonNull(name);
        this.name = name;
    }

    @Override
    public final String getName() {
        return this.name;
    }

    @Override
    public Optional<Action> getMainAction(final Player playingPlayer, final List<Player> turnPlayers) {
        return Optional.empty();
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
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
        if (!(obj instanceof GameElementModel)) {
            return false;
        }
        final GameElementModel other = (GameElementModel) obj;
        if (name == null) {
            if (other.getName() != null) {
                return false;
            }
        } else if (!name.equals(other.getName())) {
            return false;
        }
        return true;
    }
}
