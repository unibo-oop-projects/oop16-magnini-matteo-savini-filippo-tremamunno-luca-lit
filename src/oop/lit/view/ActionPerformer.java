package oop.lit.view;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.VBox;
import oop.lit.model.Action;
import oop.lit.util.IllegalInputException;
import oop.lit.util.InputRequest;
import oop.lit.util.InputRequestsFactory;

/**
 * A class used to perform an action.
 */
public class ActionPerformer {
    private static final String UNEXPECTED_ERROR = "An unexpected error has occured while trying to perform provided action";
    private static final String ACTION_NOT_PERFORMABLE = "This action can't be performed right now";
    private static final boolean SHOW_DEBUG_INFO = false;
    private final InputRequestsFactory irFactory = new InputRequestsFactoryFX();

    /**
     * Performs an action, asking input if needed.
     *
     * @param action
     *      the action to be performed.
     * @throws IllegalStateException
     *      if the action can't be performed.
     */
    public void performAction(final Action action) {
        try {
            final List<InputRequest<?>> actionRequests = action.getRequests(irFactory);
            if (actionRequests.isEmpty()) {
                //Azione che non ha bisogno di input
                try {
                    action.perform();
                } catch (IllegalInputException e) {
                    this.displayError(UNEXPECTED_ERROR);
                }
            } else {
                if (!actionRequests.stream().allMatch(ir -> ir instanceof InputRequestFX<?>)) {
                    //controllo che tutte le actionRequest siano di javaFX
                    this.displayError(UNEXPECTED_ERROR);
                } else {
                    //mostro le richieste di input all'utente in una nuova finestra
                    final Alert alert = new Alert(AlertType.NONE, action.getLabel(), ButtonType.OK, ButtonType.CANCEL);

                    final VBox box = new VBox();
                    alert.getDialogPane().setContent(box);
                    box.getChildren().addAll(actionRequests.stream().map(r -> ((InputRequestFX<?>) r).getFXPane())
                            .collect(Collectors.toList()));

                    Optional<ButtonType> alertRes;
                    boolean actionPerformed = false;

                    do {
                        alertRes = alert.showAndWait();
                        if (alertRes.isPresent() && alertRes.get() == ButtonType.OK) {
                            try {
                                for (final InputRequest<?> request : actionRequests) {
                                    request.storeValue();
                                }
                                action.perform();
                                actionPerformed = true;
                                if (SHOW_DEBUG_INFO) {
                                    System.out.println("Action requests to string");
                                    System.out.println(actionRequests.stream().map(r -> {
                                        if (r.getStoredValue().isPresent()) {
                                            return r.getStoredValue().get().toString();
                                        }
                                        return "No value set";
                                    }).collect(Collectors.toList()));
                                }
                            } catch (IllegalInputException e) {
                                this.displayError(e.getMessage());
                            }
                        }
                    } while (!actionPerformed && alertRes.isPresent() && alertRes.get() == ButtonType.OK);
                    //mostro la finestra finché l'input non è valido o l'utente annulla la richiesta dell'azione.
                }
            }
        } catch (IllegalStateException e) {
            this.displayError(ACTION_NOT_PERFORMABLE);
        }
    }

    private void displayError(final String message) {
        final Alert alert = new Alert(AlertType.ERROR, message, ButtonType.OK);
        alert.showAndWait();
    }
}
