package oop.lit.model.util.images;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;

import oop.lit.util.ObservableImpl;

/**
 * A class used to load BufferedImages from a file, and store them for future use.
 */
public final class ImageLoader {
    private final Map<WrappedImage, Set<ModelImage>> loadedImages = new HashMap<>();

    /**
     * @return
     *      a set of all images that were loaded.
     */
    public Set<WrappedImage> getImages() {
        return new HashSet<>(this.loadedImages.keySet());
    }

    /**
     * @return
     *      a map containing as keys all the BufferedImages loaded, and as value the corresponding wrappedImage
     */
    public Map<BufferedImage, WrappedImage> getImagesMap() {
        return this.loadedImages.keySet().stream().collect(Collectors.toMap(WrappedImage::get, Function.identity()));
    }

    /**
     * Adds an image to this, if it was not already present.
     * @param image
     *      an image to be added to this.
     */
    public void addImage(final ModelImage image) {
        Objects.requireNonNull(image);
        if (image.getWrapped().isPresent()) {
            this.addWrapped(image.getWrapped().get());
            this.loadedImages.get(image.getWrapped().get()).add(image);
        }
    }

    /**
     * Decodes an image from a file; stores the BufferedImage for future use.
     * @param file
     *      the image file.
     *
     * @throws IllegalArgumentException
     *      if the provided file is not an image or null.
     * @throws IOException
     *      if an error occurs during reading.
     */
    public void loadImage(final File file) throws IOException {
        final BufferedImage image = ImageIO.read(file);
        if (image == null) {
            throw new IllegalArgumentException("provided file is not an image");
        }
        this.addWrapped(new WrappedImage(image));
    }

    /**
     * Removes an image and changes all the ModelImages in this loader, containing the oldImage to display the newImage.
     * @param oldImage
     *      the image to be removed.
     * @param newImage
     *      the image that will be shown instead of the old one.
     */
    public void removeImage(final WrappedImage oldImage, final Optional<WrappedImage> newImage) {
        Objects.requireNonNull(oldImage);
        final Set<ModelImage> oldImages = this.loadedImages.remove(oldImage);
        if (oldImages != null) {
            oldImages.forEach(image -> image.notifyImageChanged(newImage));
            if (newImage.isPresent()) {
                this.addWrapped(newImage.get());
                this.loadedImages.get(newImage.get()).addAll(oldImages);
            }
        }
    }

    private void addWrapped(final WrappedImage image) {
        if (!this.loadedImages.containsKey(image)) {
            this.loadedImages.put(image, new HashSet<>());
        }
    }

    /**
     * A container for a BufferedImage; if the contained image changes this will notify observers.
     */
    public static final class ModelImage extends ObservableImpl {
        private Optional<WrappedImage> containedImage;

        /**
         * @return the contained image, if present.
         */
        public Optional<BufferedImage> getContainedImage() {
            if (this.containedImage.isPresent()) {
                return Optional.of(this.containedImage.get().get());
            }
            return Optional.empty();
        }

        private Optional<WrappedImage> getWrapped() {
            return this.containedImage;
        }

        private void notifyImageChanged(final Optional<WrappedImage> newImage) {
            if (!this.containedImage.equals(newImage)) {
                this.containedImage = newImage;
                this.notifyObservers();
            }
        }

        // Non faccio override di equals e hashcode, così nella mappa di
        // WrappedImage e Image corrispondenti posso usare un Set e non lista 
    }

    /**
     * A wrapper for a bufferedImage, making it serializable.
     */
    private static final class WrappedImage { //TODO serializable
        private transient BufferedImage image;

        /**
         * @param image
         *      the image to be wrapped.
         */
        protected WrappedImage(final BufferedImage image) {
            Objects.requireNonNull(image);
            this.image = image;
        }

        /**
         * @return
         *      the wrapped image.
         */
        public BufferedImage get() {
            return this.image;
        }

        private void readObject(final ObjectInputStream in) throws ClassNotFoundException, IOException {
            in.defaultReadObject();
            this.image = ImageIO.read(in);
        }
        private void writeObject(final ObjectOutputStream out) throws IOException {
            out.defaultWriteObject();
            ImageIO.write(image, "png", out);
        }

        //TODO BufferedImage non fa override di equals; potrebbe essere un problema?
        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + ((image == null) ? 0 : image.hashCode());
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
            if (!(obj instanceof WrappedImage)) {
                return false;
            }
            return this.image == ((WrappedImage) obj).image;
        }
    }
}
