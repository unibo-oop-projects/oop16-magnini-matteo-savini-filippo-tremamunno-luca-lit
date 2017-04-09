package oop.lit.model.actions;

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
     * @return a brief description of the action.
     */
    String getLabel();

    /**
     * Get the input needed by this action to be performed.
     * @return the list of input needed.
     */
    List<InputRequest<?>> getRequests();

    /**
     * Perform this action.
     * 
     * @throws IllegalInputException
     *      if the input is invalid.
     * @throws IllegalStateException
     *      if the action can't be performed now.
     */
    void perform() throws IllegalInputException;
}
