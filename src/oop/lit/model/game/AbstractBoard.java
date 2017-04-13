package oop.lit.model.game;

import java.util.List;
import java.util.function.Predicate;

import oop.lit.model.Player;
import oop.lit.model.elements.BoardElement;
import oop.lit.util.Vector2D;

/**
 * A partial implementation of a Board. 
 * Full implementation need only to implement the getSelectedActions method.
 * @param <T>
 *      the type of BoardElements held.
 */
public abstract class AbstractBoard<T extends BoardElement> 
        extends AbstractSelectableElementGroup<T, T> implements Board<T> {

    @Override
    public boolean canMoveSelected(final Player playingPlayer, final List<Player> turnPlayers) {
        return this.checkPredicate(el -> el.canMove(playingPlayer, turnPlayers));
    }

    @Override
    public void moveSelected(final Vector2D delta) {
        this.getSelected().forEach(el -> el.move(delta));
    }

    @Override
    public boolean canScaleSelected(final Player playingPlayer, final List<Player> turnPlayers) {
        return this.checkPredicate(el -> el.canMove(playingPlayer, turnPlayers));
    }

    @Override
    public void scaleSelected(final double scalar) {
        this.getSelected().forEach(el -> el.scale(scalar));
    }

    @Override
    public boolean canRotateSelected(final Player playingPlayer, final List<Player> turnPlayers) {
        return this.checkPredicate(el -> el.canMove(playingPlayer, turnPlayers));
    }

    @Override
    public void rotateSelected(final double angle) {
        this.getSelected().forEach(el -> el.rotate(angle));
    }

    @Override
    protected T wrap(final T element) {
        return element;
    }

    /**
     * @param predicate
     *      the predicate to be checked
     * @return
     *      true if all selected elements match the predicate.
     *      If there are no selected elements or not all selected elements match the predicate returns false
     */
    private boolean checkPredicate(final Predicate<T> predicate) {
        final List<T> selected = this.getSelected();
        if (selected.isEmpty()) {
            return false;
        }
        return selected.stream().allMatch(predicate);
    }
}
