package oop.lit.model.util.images;

import java.awt.image.BufferedImage;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;

import oop.lit.util.ObservableImpl;

/**
 * A container for a BufferedImage; if the contained image changes this will notify observers.
 */
public final class ModelImage extends ObservableImpl implements Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 5507416010841208209L;
    private WrappedImage containedImage;

    /**
     * @param initialImage
     *      the initial image contained by 
     */
    protected ModelImage(final WrappedImage initialImage) {
        Objects.requireNonNull(initialImage);
        this.containedImage = initialImage;
    }
    /**
     * @return the contained image, if present.
     */
    public Optional<BufferedImage> getContainedImage() {
        if (this.containedImage != null) {
            return Optional.of(this.containedImage.get());
        }
        return Optional.empty();
    }

    /**
     * @return
     *      the contained image as wrappedImage.
     */
    protected Optional<WrappedImage> getWrapped() {
        return Optional.ofNullable(this.containedImage);
    }

    /**
     * Changes the contained image to the provided image, and notifies observers.
     * @param newImage
     *      the new image.
     */
    protected void notifyImageChanged(final Optional<WrappedImage> newImage) {
        this.containedImage = newImage.orElse(null);
        this.notifyObservers();
    }

    // Non faccio override di equals e hashcode, così nella mappa di
    // WrappedImage e Image corrispondenti posso usare un Set e non lista 
}