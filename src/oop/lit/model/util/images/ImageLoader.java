package oop.lit.model.util.images;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;

import oop.lit.util.CollectionsUtils;

/**
 * A class used to load BufferedImages from a file, and store them for future use.
 */
public final class ImageLoader {
    private transient Map<WrappedImage, Set<WeakReference<ModelImage>>> loadedImages = new HashMap<>(); //non final per serializzazione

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
            this.loadedImages.get(image.getWrapped().get()).add(new WeakReference<>(image));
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
     * If the new image is not present a default image chosen by the view will be used.
     *
     * @param oldImage
     *      the image to be removed.
     * @param newImage
     *      the image that will be shown instead of the old one.
     * @throws IllegalArgumentException
     *      if newImage is present and it equals oldImage.
     */
    public void removeImage(final WrappedImage oldImage, final Optional<WrappedImage> newImage) {
        Objects.requireNonNull(oldImage);
        if (newImage.isPresent() && oldImage.equals(newImage.get())) {
            throw new IllegalArgumentException("New image and old image must be different");
        }

        final Set<WeakReference<ModelImage>> oldImages = this.loadedImages.remove(oldImage);
        if (oldImages != null) {
            CollectionsUtils.doAndClean(oldImages, image -> image.notifyImageChanged(newImage));
            if (newImage.isPresent()) {
                this.addWrapped(newImage.get());
                this.loadedImages.get(newImage.get()).addAll(oldImages);
            }
        }
    }

    /**
     * @param image
     *      an image.
     * @return
     *      a ModelImage containing initially the provided wrappedImage.
     */
    public ModelImage getModelImage(final WrappedImage image) {
        this.addWrapped(image);
        final Set<WeakReference<ModelImage>> modelImages = this.loadedImages.get(image);
        final Optional<ModelImage> firstModelImage = CollectionsUtils.cleanAndGet(modelImages);
        if (firstModelImage.isPresent()) {
            return firstModelImage.get();
        }
        final ModelImage res = new ModelImage(image);
        modelImages.add(new WeakReference<>(res));
        return res;
    }

    private void addWrapped(final WrappedImage image) {
        this.loadedImages.putIfAbsent(image, new HashSet<>());
    }

    private void readObject(final ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        this.loadedImages = new HashMap<>();
        @SuppressWarnings("unchecked") //TODO ricontrollare
        final Map<WrappedImage, Set<ModelImage>> readMap = (Map<WrappedImage, Set<ModelImage>>) in.readObject();
        readMap.forEach((wrappedImage, set) -> {
            this.loadedImages.put(wrappedImage,
                    set.stream().map(mi -> new WeakReference<>(mi)).collect(Collectors.toSet()));
        });
    }
    private void writeObject(final ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        final Map<WrappedImage, Set<ModelImage>> resMap = new HashMap<>();
        this.loadedImages.forEach((wrappedImage, weakSet) -> {
            final Set<ModelImage> resSet = new HashSet<>();
            CollectionsUtils.doAndClean(weakSet, resSet::add);
            resMap.put(wrappedImage, resSet);
        });
        out.writeObject(resMap);
    }
}
