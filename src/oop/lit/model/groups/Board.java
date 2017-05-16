package oop.lit.model.groups;

import java.util.List;

import oop.lit.model.Player;
import oop.lit.model.elements.BoardElement;
import oop.lit.util.Vector2D;

/**
 * The container of all board elements.
 * 
 * @param <H> the type of BoardElements held.
 */
public interface Board<H extends BoardElement> extends SelectableElementGroup<H> {
    /**
     * @param playingPlayer
     *      the player asking to move selected elements
     * @param turnPlayers
     *      the players playing the current turn
     * @return
     *      if the player can move selected elements
     */
    boolean canMoveSelected(Player playingPlayer, List<? extends Player> turnPlayers);
    /**
     * Moves selected elements.
     *
     * @param delta
     *      how much the elements will be moved
     *
     * @throws IllegalStateException
     *      if no elements are selected
     */
    void moveSelected(Vector2D delta);

    /**
     * @param playingPlayer
     *      the player asking to scale selected elements
     * @param turnPlayers
     *      the players playing the current turn
     * @return
     *      if the player can scale selected elements
     */
    boolean canScaleSelected(Player playingPlayer, List<? extends Player> turnPlayers);
    /**
     * Scales selected elements around their center.
     *
     * @param scalar
     *      must be greater than 0; a value representing how the elements size will change.
     *
     * @throws IllegalArgumentException
     *      if the scalar isn't greater than 0.
     * @throws IllegalStateException
     *      if no elements are selected
     */
    void scaleSelected(double scalar);
    //TODO fornire più opzioni per scale e rotate per scegliere il centro?

    /**
     * @param playingPlayer
     *      the player asking to move selected elements
     * @param turnPlayers
     *      the players playing the current turn
     * @return
     *      if the player can move selected elements
     */
    boolean canRotateSelected(Player playingPlayer, List<? extends Player> turnPlayers);
    /**
     * Rotates selected elements around their center.
     *
     * @param angle
     *      the angle of rotation in degrees. Positive value for clockwise rotation.
     *
     * @throws IllegalStateException
     *      if no elements are selected
     */
    void rotateSelected(double angle);
}
