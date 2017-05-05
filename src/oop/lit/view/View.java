package oop.lit.view;

import java.util.Optional;

import oop.lit.model.actions.Action;
import oop.lit.util.InputRequestsFactory;

/**
 * An interface providing some basic view methods.
 */
public interface View {
    /**
     * @return
     *      the view-specific input request factory
     */
    InputRequestsFactory getInputRequestsFactory();

    /**
     * @param text
     *        The text to be displayed.
     * @param onConfirm
     *        A runnable to be run when the user closes the dialog.
     */
    void showDialog(String text, Optional<Runnable> onConfirm);

    /** 
     * @param text
     *      some text to be displayed before the action inputRequests or before it is performed if the action doesn't need input.
     * @param action
     *      the action to be shown.
     */
    void showAction(Optional<String> text, Action action);
}
