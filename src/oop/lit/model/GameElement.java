package oop.lit.model;

import java.util.List;
import java.util.Optional;

/**
 *  A generic element of the game, which can perform some actions.
 */
public interface GameElement {
    /**
     * @return the name of this element.
     */
    String getName();

    /**
     * @return the actions that can be performed by this element.
     */
    List<Action> getActions();

    /**
     * Returns (if present) the main action that can be performed by this element (this way it can be executed by other means). 
     * 
     * @return the main action.
     */
    Optional<Action> getMainAction();

    //TODO metodo per chiedere l'immagine
}
