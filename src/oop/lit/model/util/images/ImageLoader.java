package oop.lit.model.util.images;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;

/**
 * A class used to load BufferedImages from a file, and store them for future use.
 */
public final class ImageLoader implements Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = -6771803771120324062L;
    private final Set<WrappedImage> loadedImages = new HashSet<>(); //non final per serializzazione

    /**
     * @return
     *      a set of all images that were loaded.
     */
    public Set<WrappedImage> getImages() {
        return new HashSet<>(this.loadedImages);
    }

    /**
     * @return
     *      a map containing as keys all the BufferedImages loaded, and as value the corresponding wrappedImage
     */
    public Map<BufferedImage, WrappedImage> getImagesMap() {
        return this.loadedImages.stream().collect(Collectors.toMap(WrappedImage::get, Function.identity()));
    }

    /**
     * Adds an image to this, if it was not already present.
     * @param image
     *      an image to be added to this.
     */
    public void addImage(final WrappedImage image) {
        Objects.requireNonNull(image);
        loadedImages.add(image);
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
        loadedImages.add(new WrappedImage(image));
    }
}
