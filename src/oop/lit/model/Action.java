package oop.lit.model;

import java.util.List;

import oop.lit.util.InputRequest;

/**
 *  An action that can be performed by an element.
 */
public interface Action {
    /**
     * @return the list of inputs needed to perform this action.
     */
    List<InputRequest> getInputs();

    /**
     * @return if the action can be performed.
     */
    boolean canBePerformed();
    //TODO gestire con strategy?

    /**
     * Perform this action.
     * 
     * @param inputs
     *      the list of inputs.
     * @throws IllegalArgumentException
     *      if the inputs are invalid.
     * @throws IllegalStateException
     *      if the action can't be performed now.
     */
    void perform(List<String> inputs) throws IllegalArgumentException, IllegalStateException;
    //TODO fare abstract per equals
}
