package oop.lit.util;

/**
 *  A class used to ask input from the user.
 */
public interface InputRequest {
    /**
     * @return a description of what the input will be used for.
     */
    String getLabel();
    //TODO fare varie sottoclassi: InputRequestChoices, InputRequestImpl(generico)
}
