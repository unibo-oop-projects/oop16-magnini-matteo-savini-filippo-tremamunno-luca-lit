package oop.lit.model;

import java.util.List;

import oop.lit.util.IllegalInputException;
import oop.lit.util.InputRequest;

/**
 *  An action that can be performed by an element.
 */
public interface Action {
    /**
     * @return if the action can be performed.
     */
    boolean canBePerformed();
    //TODO gestire con strategy?

    /**
     * @return a brief description of the action
     */
    String getLabel();

    /**
     *  @return the list of inputs needed
     */
    List<InputRequest<?>> getRequests();

    /**
     * Perform this action.
     * 
     * @throws IllegalInputException
     *      if the inputs are not valid
     * @throws IllegalStateException
     *      if the action can't be performed now.
     */
    void perform() throws IllegalInputException;
    //TODO fare abstract per equals
}
