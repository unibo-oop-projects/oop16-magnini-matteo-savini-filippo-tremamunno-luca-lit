package oop.lit.view;


import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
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

    /**
     * @return
     *      the object (in this case a Circle) used to allow rotation.
     */
    public Circle getCircle() {
      //TODO restituire l'elemento
        return null;
    }

    /**
     * @return
     *      the distance (is a constant) between the circle and the center of the image.
     */
    public double getDistance() {
      //TODO restituire l'elemento
        return 0;
    }
}
