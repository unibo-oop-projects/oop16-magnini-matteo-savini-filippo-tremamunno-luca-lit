package oop.lit.view;

import java.util.List;
import java.util.Optional;

import oop.lit.model.Action;
import oop.lit.util.InputRequest;
import oop.lit.util.InputRequestsFactory;

/**
 * Main view class.
 */
public interface View {

    /**
     * @return
     *      this view input request factory
     */
    InputRequestsFactory getIRFactory();

    /**
     * Asks the user to pick an action from the provided list. 
     * @param actions
     *      the possible actions.
     * @return
     *      an optional containing the chosen action, or an empty optional if the user did not provide a choice, or the provided action list is empty.
     */
    Optional<Action> askAction(List<Action> actions);

    /**
     * Asks the user to provide input, for the specified requests.
     * @param requests
     *      a list of input request.
     * @return
     *      if the user confirmed the input, and did not cancel.
     * @throws IllegalArgumentException
     *      if the provided input request are not valid for this view (they should be created using this view InputRequestFactory)
     */
    boolean askInput(List<InputRequest<?>> requests);

    /**
     * Displays an error message.
     * @param message
     *      the message to be displayed.
     */
    void displayError(String message);

}