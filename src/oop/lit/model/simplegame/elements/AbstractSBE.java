package oop.lit.model.simplegame.elements;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.model.elements.PermissionsBoardElement;
import oop.lit.model.simplegame.SimplePlayer;
import oop.lit.model.simplegame.elements.actions.SBEActionFactory;
import oop.lit.model.util.images.ImageLoader.ModelImage;
import oop.lit.model.util.permission.PermissionHolder;
import oop.lit.util.Observer;
import oop.lit.util.Vector2D;

/**
 * A boardElement using as image one provided by the constructor.
 */
public abstract class AbstractSBE extends PermissionsBoardElement implements Observer, SimpleBoardElement {
    private final SBEActionFactory actionFactory;
    private final Optional<ModelImage> image;
    private final PermissionHolder removePermission = new PermissionHolder("Remove");

    /**
     * @param name
     *      the name of this element.
     * @param initialPosition
     *      the initial position of this board element. If the optional is empty a default value will be used.
     * @param initialSize
     *      the initial size of this board element. If the optional is empty a default value will be used.
     * @param initialRotation
     *      the initial rotation of this board element. If the optional is empty a default value will be used.
     * @param actionFactory
     *      an actionFactory for a SimpleBoardElement
     * @param image
     *      the image to be used to show this element. If the optional is empty a default image will be shown (chosen by the view).
     */
    protected AbstractSBE(final Optional<String> name, final Optional<Vector2D> initialPosition,
            final Optional<Vector2D> initialSize, final Optional<Double> initialRotation,
            final SBEActionFactory actionFactory, final Optional<ModelImage> image) {
        super(name, initialPosition, initialSize, initialRotation);
        Objects.requireNonNull(image);
        Objects.requireNonNull(actionFactory);
        this.actionFactory = actionFactory;
        this.image = image;
        if (this.image.isPresent()) {
            this.image.get().attach(this);
        }
        this.getActionsManager().addPermission(this.removePermission);
    }

    @Override
    public Optional<BufferedImage> getImage() {
        if (this.image.isPresent()) {
            return this.image.get().getContainedImage();
        }
        return Optional.empty();
    }

    @Override
    public void notifyChange() {
        //vengo notificato quando cambia l'immagine nel ModelImage; passo il notify a chi mi osserva.
        this.notifyObservers();
        //se cambio devo ricontrollare se nel flippable va bene.
    }

    @Override
    public Set<GroupActionTypes> getPossibleGroupActionsTypes(final Player playingPlayer, final List<Player> turnPlayers) {
        if ((this.removePermission.canPlayerDo(playingPlayer, turnPlayers.contains(playingPlayer)))
                || (playingPlayer instanceof SimplePlayer && ((SimplePlayer) playingPlayer).isGM())) {
            final Set<GroupActionTypes> res = new HashSet<>();
            res.add(GroupActionTypes.REMOVE);
            return res;
        }
        return Collections.emptySet();
    }

    @Override
    public List<Action> getActions(final Player playingPlayer, final List<Player> turnPlayers) {
        if (playingPlayer instanceof SimplePlayer && ((SimplePlayer) playingPlayer).isGM()) {
            final List<Action> res = new ArrayList<>(actionFactory.getPermissionEditActions(this.getActionsManager()));
            res.addAll(this.getActionsManager().getAllActions().stream().filter(Action::canBePerformed)
                    .collect(Collectors.toList()));
            return res;
        }
        return super.getActions(playingPlayer, turnPlayers);
    }
}
