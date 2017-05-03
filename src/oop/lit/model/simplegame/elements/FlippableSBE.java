package oop.lit.model.simplegame.elements;

import java.awt.image.BufferedImage;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.model.groups.Board;
import oop.lit.model.simplegame.elements.actions.FlippableSBEActionFactory;
import oop.lit.model.util.images.ImageLoader.ModelImage;
import oop.lit.util.Vector2D;

/**
 * A simple board element with two faces.
 */
public class FlippableSBE extends BasicSBE {
    private boolean faceUp; // = false
    private final Optional<ModelImage> backImage;
    private final Action flipAction;
    /**
     * @param name
     *      the name of this element.
     * @param initialPosition
     *      the initial position of this board element. If the optional is empty a default value will be used.
     * @param initialSize
     *      the initial size of this board element. If the optional is empty a default value will be used.
     * @param initialRotation
     *      the initial rotation of this board element. If the optional is empty a default value will be used.
     * @param frontImage
     *      the image to be used to show this element face. If the optional is empty a default image will be shown (chosen by the view).
     * @param backImage
     *      the image to be used to show this element back. If the optional is empty a default image will be shown (chosen by the view).
     * @param board
     *      the board this element belongs to.
     * @param actionFactory
     *      an action factory for this element.
     */
    public FlippableSBE(final Optional<String> name, final Optional<Vector2D> initialPosition,
            final Optional<Vector2D> initialSize, final Optional<Double> initialRotation,
            final Optional<ModelImage> frontImage, final Optional<ModelImage> backImage,
            final Board<? super BasicSBE> board, final FlippableSBEActionFactory actionFactory) {
        super(name, initialPosition, initialSize, initialRotation, frontImage, board, actionFactory);
        this.backImage = backImage;
        if (this.backImage.isPresent()) {
            this.backImage.get().attach(this); //il notifyChange è già in SimpleImageElement
        }

        this.flipAction = actionFactory.getFlipAction(this);
        this.getActionsManager().addAction(flipAction);
    }
    /**
     * Flips this element.
     */
    public void flip() {
        this.faceUp = !this.faceUp;
        this.notifyObservers();
    }

    @Override
    public Optional<BufferedImage> getImage() {
        if (this.faceUp) {
            return super.getImage();
        }
        if (this.backImage.isPresent()) {
            return this.backImage.get().getContainedImage();
        }
        return Optional.empty();
    }

    @Override
    public Set<GroupActionTypes> getPossibleGroupActionsTypes(final Player playingPlayer, final List<Player> turnPlayers) {
        final Set<GroupActionTypes> res = super.getPossibleGroupActionsTypes(playingPlayer, turnPlayers);
        if (this.getActions(playingPlayer, turnPlayers).contains(flipAction)) {
            res.add(GroupActionTypes.FLIP);
        }
        return res;
    }
}
