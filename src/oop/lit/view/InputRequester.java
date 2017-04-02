package oop.lit.view;

import oop.lit.util.InputRequest;
import oop.lit.util.InputRunnable;

/**
 *  Used to build a dialog to be shown to the user, asking for input.
 *  Build the dialog by using the methods "addRequest" and "setOnConfirmAction", then use the method show to show the dialog to the user.
 *  When the user confirms all the values he inserted will be stored on the relative request, then all tasks added by method "addOnConfirmAction" (if there is any), will be run.
 */
public interface InputRequester {
    /**
     * Adds a request of input.
     * @param request
     *      the request to be added
     *
     * @throws IllegalStateException
     *      if this is being shown.
     */
    void addRequest(InputRequest<?> request);

    /**
     * Sets the task to be performed on confirm (after all requested values are stored).
     * If the tasks throws an IllegalInputException the user will be asked to insert new values.
     * 
     * @param task
     *      the task.
     * @throws IllegalStateException
     *      if this is being shown.
     */
    void setOnConfirmAction(InputRunnable task);

    /**
     * Shows the dialog to the user.
     * 
     * @throws IllegalStateException
     *      if this is being shown or if no requests were added or the task to be performed on confirm was not set.
     */
    void show();
}
