package oop.lit.model;

import java.util.Collections;
import java.util.List;

import oop.lit.model.elements.BoardElement;
import oop.lit.model.game.Board;
import oop.lit.model.game.Player;
import oop.lit.util.Vector2D;
/**
 * A wrapper class for a board, hiding unneccessary methods to the controller and view.
 * Notifies observers when contained or selected elements change.
 */
public class BoardModel extends SelectableElementGroupModel {
    private final Board<? extends BoardElement> board;
    /**
     * @param board
     *      the board to be wrapped.
     */
    public BoardModel(final Board<? extends BoardElement> board) {
        super(board);
        this.board = board;
    }

    /**
     * @param playingPlayer
     *      the player asking to move selected elements
     * @param turnPlayers
     *      the players playing the current turn
     * @return
     *      if the player can move selected elements
     * @see oop.lit.model.game.Board#canMoveSelected(oop.lit.model.game.Player, java.util.List)
     */
    public boolean canMoveSelected(final Player playingPlayer, final List<Player> turnPlayers) {
        return board.canMoveSelected(playingPlayer, turnPlayers);
    }
    /**
     * Moves selected elements.
     *
     * @param delta
     *      how much the elements will be moved
     *
     * @throws IllegalStateException
     *      if no elements are selected
     * @see oop.lit.model.game.Board#moveSelected(oop.lit.util.Vector2D)
     */
    public void moveSelected(final Vector2D delta) {
        board.moveSelected(delta);
    }

    /**
     * @param playingPlayer
     *      the player asking to scale selected elements
     * @param turnPlayers
     *      the players playing the current turn
     * @return
     *      if the player can scale selected elements
     * @see oop.lit.model.game.Board#canScaleSelected(oop.lit.model.game.Player, java.util.List)
     */
    public boolean canScaleSelected(final Player playingPlayer, final List<Player> turnPlayers) {
        return board.canScaleSelected(playingPlayer, turnPlayers);
    }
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
     * @see oop.lit.model.game.Board#scaleSelected(double)
     */
    public void scaleSelected(final double scalar) {
        board.scaleSelected(scalar);
    }

    /**
     * @param playingPlayer
     *      the player asking to move selected elements
     * @param turnPlayers
     *      the players playing the current turn
     * @return
     *      if the player can move selected elements
     * @see oop.lit.model.game.Board#canRotateSelected(oop.lit.model.game.Player, java.util.List)
     */
    public boolean canRotateSelected(final Player playingPlayer, final List<Player> turnPlayers) {
        return board.canRotateSelected(playingPlayer, turnPlayers);
    }
    /**
     * Rotates selected elements around their center.
     *
     * @param angle
     *      the angle of rotation in degrees. Positive value for counterclockwise rotation.
     *
     * @throws IllegalStateException
     *      if no elements are selected
     * @see oop.lit.model.game.Board#rotateSelected(double)
     */
    public void rotateSelected(final double angle) {
        board.rotateSelected(angle);
    }

    /**
     * @return a unmodifiable list containing all selected elements as board elements.
     * @see oop.lit.model.game.SelectableElementGroup#getSelected()
     */
    public List<BoardElementModel> getSelectedBoardElements() {
        return Collections.unmodifiableList(board.getSelected());
    }
    /**
     * @return an unmodifiable list containing all elements as board elements.
     * @see oop.lit.model.game.ElementGroup#getElements()
     */
    public List<BoardElementModel> getBoardElements() {
        return Collections.unmodifiableList(board.getElements());
    }
}
