package oop.lit.view;


import javafx.scene.image.ImageView;
import oop.lit.model.BoardElementModel;
import oop.lit.util.Observer;

/**
 * An object used to show a BoardElement to the user.
 */
public class BoardElementView extends ImageView implements Observer {

    @Override
    public void notifyChange() {
        // TODO aggiornare propri dati, chiedendoli al boardElement (campo)
    }

    /**
     * @return
     *      the wrapped element.
     */
    public BoardElementModel getBoardElement() {
        //TODO restituire l'elemento
        return null;
    }
}
