package oop.lit.model.elements;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import javafx.scene.image.Image;
import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.util.AbstractObservable;

/**
 * A GameElement that does nothing. It can only be used for the equals method.
 * A DummyElement is equal to any AbstractGameElement or DummyElement with his same id.
 */
public final class DummyElement extends AbstractObservable implements GameElement {
    private final int id;
    /**
     * @param id
     *      the id of this dummyElement.
     */
    public DummyElement(final int id) {
        this.id = id;
    }
    @Override
    public Optional<String> getName() {
        return Optional.empty();
    }

    @Override
    public Optional<Action> getMainAction(final Player playingPlayer, final List<Player> turnPlayers) {
        return Optional.empty();
    }

    @Override
    public Image getImage() {
        return null;
    }

    @Override
    public int getId() {
        return this.id;
    }

    @Override
    public List<Action> getActions(final Player playingPlayer, final List<Player> turnPlayers) {
        return Collections.emptyList();
    }

    @Override
    public void remove() {
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + this.id;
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
        if (!(obj instanceof DummyElement) && !(obj instanceof AbstractGameElement)) {
            return false;
        }
        return this.id == ((GameElement) obj).getId();
    }
}
