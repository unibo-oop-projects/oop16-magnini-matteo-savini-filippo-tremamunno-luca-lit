package oop.lit.view.fundamentals;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.imageio.ImageIO;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.image.Image;

//Nota su svantaggi di questa soluzione: se vengono apportati cambiamenti ad una BufferedImage, la Image corrispondente non viene aggiornata.
/**
 * A class used to get a JavaFX image from a BufferedImage.
 * Converted images are stored.
 */
public final class FXImageLoader {
    //TODO non singleton.
    private static final FXImageLoader SINGLETON = new FXImageLoader();
    private Image defaultImage;
    private final Map<BufferedImage, Image> images = new HashMap<>();

    /**
     * @return
     *      the instance of this loader.
     */
    public static FXImageLoader get() {
        return SINGLETON;
    }

    private FXImageLoader() {
        try {
            defaultImage = SwingFXUtils.toFXImage(ImageIO.read(new File("Default.png")), null);
        } catch (Exception ex) {
            System.exit(2);
        }
    }

    /**
     * Get a javaFX Image corresponding to the provided BufferedImage.
     * @param bufferedImage
     *      an Optional containing the image. If the Optional is empty this returns a default Image.
     * @return
     *      the javaFX image.
     */
    public Image getFXImage(final Optional<BufferedImage> bufferedImage) {
        if (!bufferedImage.isPresent()) {
            return defaultImage; //TODO devo ritornare una immagine di default
        }
        Image res = images.get(bufferedImage.get());
        if (res == null) {
            res = SwingFXUtils.toFXImage(bufferedImage.get(), null);
            images.put(bufferedImage.get(), res);
        }
        return res;
    }
}
