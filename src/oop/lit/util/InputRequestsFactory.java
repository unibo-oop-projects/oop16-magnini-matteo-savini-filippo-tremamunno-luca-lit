package oop.lit.util;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Map;
import java.util.Optional;

/**
 * A factory of input requests, to be implemented by the view.
 */
public interface InputRequestsFactory {
    /**
     * @return
     *      an input request for a string.
     */
    InputRequest<String> getStringInputRequest();

    /**
     * @return
     *      an input request for a boolean.
     */
    InputRequest<Boolean> getBooleanInputRequest();

    /**
     * @return
     *      an input request for an int.
     */
    InputRequest<Integer> getIntInputRequest();

    /**
     * @return
     *      an input request for a double.
     */
    InputRequest<Double> getDoubleInputRequest();

    /**
     * Get an inputRequest used to ask user to choose between a set of possible choices, represented by a string.
     * If the user does not make a choice the stored value in the InputRequest will be an empty optional. 
     * @param choices
     *      a map using as keys a string representation of a possible choice, and as values the corresponding choice.
     * @return
     *      the input request.
     * @param <T>
     *      the type of input needed.
     */
    <T> InputRequest<Optional<T>> getChoiceInputRequest(Map<String, T> choices);

    /**
     * Get an inputRequest used to ask user to choose between a set of possible choices, represented by an image.
     * If the user does not make a choice the stored value in the InputRequest will be an empty optional.
     * @param choices
     *      a map using as keys an image representation of a possible choice, and as values the corresponding choice.
     * @return
     *      the input request.
     * @param <T>
     *      the type of input needed.
     */
    <T> InputRequest<Optional<T>> getImageChoiceInputRequest(Map<BufferedImage, T> choices);

    /**
     * Get an InputRequest used to ask user for a file.
     * @param fileType
     *      the type of file needed.
     * @return
     *      the input request.
     */
    InputRequest<File> getFileInputRequest(FileType fileType);
}
