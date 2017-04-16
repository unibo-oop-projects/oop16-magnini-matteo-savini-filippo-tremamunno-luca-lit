package oop.lit.model;

import java.util.List;
import java.util.Optional;

import javafx.scene.image.Image;
import oop.lit.model.actions.Action;
import oop.lit.util.Observable;

/**
 * A generic element of the game, which can perform some actions.
 * Observers will be notified when this element image changes.
 * This interface is used to hide unnecessary methods to view and controller.
 */
public interface GameElementModel extends Observable {
    /**
     * @return this GameElement unique identifier
     */
    int getId();

    /**
     * @return the name of this element.
     */
    Optional<String> getName();

    /**
     * Returns (if present) the main action that can be performed by this element by the given player in this moment (this way it can be executed by other means).
     * This action can also be present in the actions returned by method getActions().
     * 
     * @param playingPlayer
     *      the player asking the actions
     * @param turnPlayers
     *      the players playing the current turn
     * 
     * @return
     *      an optional containing the main action or an empty optional if this element has no main action.
     */
    Optional<Action> getMainAction(Player playingPlayer, List<Player> turnPlayers);

    /**
     * @return
     *      this element image
     */
    Image getImage();
    //TODO alternative migliori per isolare dalla view?
    /*
     * Interfaccia Representation senza metodi; getRepresentation;
     * nelle view ci saranno interfacce che estendono Representation e che hanno metodi tipo RepresentationFX -> getImage.
     * le view poi vedranno se è la Representation restituita è istanza della loro Representation e se sì fanno cast e prendono quello che gli serve.
     */
}
