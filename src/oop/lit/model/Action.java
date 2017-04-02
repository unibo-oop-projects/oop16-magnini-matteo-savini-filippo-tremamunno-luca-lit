package oop.lit.model;

import java.util.Set;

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
     * Get the input needed by this action to be performed.
     * Once an action is instantiated the returned list should never change the contained elements.
     * @return the list of input needed
     */
    Set<InputRequest<?>> getRequests();

    /**
     * Perform this action.
     * 
     * @throws IllegalInputException
     *      if the input is invalid
     * @throws IllegalStateException
     *      if the action can't be performed now.
     */
    void perform() throws IllegalInputException;

    /**
     * @return if this can be performed together with other equivalent Actions
     */
    boolean canBeGroupPerformed();

    /**
     * @param action
     *      an action
     * @return
     *      if this can be performed together with the provided action
     */
    boolean isCompatible(Action action);
}
