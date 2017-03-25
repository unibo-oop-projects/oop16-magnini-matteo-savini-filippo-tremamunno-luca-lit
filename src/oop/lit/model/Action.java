package oop.lit.model;

/**
 *  An action that can be performed by an element.
 */
public interface Action {

    /**
     * @return if this action need inputs from user
     */
    boolean needInputs();

    /**
     * @return if the action can be performed.
     */
    boolean canBePerformed();
    //TODO gestire con strategy?

    /**
     *  Asks user for inputs.
     *
     *   @throws UnsupportedOperationException
     *      if this action does not require any inputs.
     */
    void askInputs();

    /**
     * Perform this action.
     * 
     * @throws IllegalStateException
     *      if the inputs were not set properly or the action can't be performed now.
     */
    void perform() throws IllegalStateException;
    //TODO fare abstract per equals
}
