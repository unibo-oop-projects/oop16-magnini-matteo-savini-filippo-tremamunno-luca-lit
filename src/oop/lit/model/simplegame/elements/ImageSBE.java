package oop.lit.model.simplegame.elements;

import java.awt.image.BufferedImage;
import java.util.Objects;
import java.util.Optional;

import oop.lit.model.elements.PermissionsBoardElement;
import oop.lit.model.util.images.ImageLoader.ModelImage;
import oop.lit.util.Observer;
import oop.lit.util.Vector2D;

/**
 * A boardElement using as image one provided by the constructor.
 */
public abstract class ImageSBE extends PermissionsBoardElement implements Observer, SimpleBoardElement {
    private final Optional<ModelImage> image;

    /**
     * @param name
     *      the name of this element.
     * @param initialPosition
     *      the initial position of this board element. If the optional is empty a default value will be used.
     * @param initialSize
     *      the initial size of this board element. If the optional is empty a default value will be used.
     * @param initialRotation
     *      the initial rotation of this board element. If the optional is empty a default value will be used.
     * @param image
     *      the image to be used to show this element. If the optional is empty a default image will be shown (chosen by the view).
     */
    protected ImageSBE(final Optional<String> name, final Optional<Vector2D> initialPosition,
            final Optional<Vector2D> initialSize, final Optional<Double> initialRotation,
            final Optional<ModelImage> image) {
        super(name, initialPosition, initialSize, initialRotation);
        Objects.requireNonNull(image);
        this.image = image;
        if (this.image.isPresent()) {
            this.image.get().attach(this);
        }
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
}
