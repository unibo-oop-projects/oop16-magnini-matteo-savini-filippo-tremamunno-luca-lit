package oop.lit.model.elements;

import java.util.List;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.util.Vector2D;

/**
 *
 */
public abstract class AbstractBoardElement extends AbstractGameElement implements BoardElement {
    private Vector2D position;
    private Vector2D size;
    private double rotation;
    /**
     * @param name
     *      the name of this element.
     */
    public AbstractBoardElement(final String name) {
        super(name);
    }

    @Override
    public List<Action> getActions(final Player playingPlayer, final List<Player> turnPlayers) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Vector2D getPosition() {
        return this.position;
    }

    @Override
    public Vector2D getSize() {
        return this.size;
    }

    @Override
    public double getRotation() {
        return this.rotation;
    }

    @Override
    public void move(final Vector2D delta) {
        this.position = this.position.add(delta);
    }

    @Override
    public boolean canMove(final Player playingPlayer, final List<Player> turnPlayers) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void scale(final double scalar) {
        this.size = this.size.scale(scalar);
    }

    @Override
    public boolean canScale(final Player playingPlayer, final List<Player> turnPlayers) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void rotate(final double angle) {
        this.rotation += angle;
        this.rotation %= 360;
        if (this.rotation < 0) {
            this.rotation += 360;
        }
    }

    @Override
    public boolean canRotate(final Player playingPlayer, final List<Player> turnPlayers) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public List<Action> getActionsInGroup(final Player playingPlayer, final List<Player> turnPlayers) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<Action> getActionsInHand(final Player playingPlayer, final Player holdingPlayer, final List<Player> turnPlayers) {
        // TODO Auto-generated method stub
        return null;
    }


}
