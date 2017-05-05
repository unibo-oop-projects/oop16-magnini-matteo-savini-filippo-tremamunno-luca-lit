package oop.lit.controller.base;

import javafx.scene.input.MouseEvent;
import oop.lit.model.GameModel;
import oop.lit.model.elements.GameElement;
import oop.lit.view.fundamentals.GameElementView;

/**
 * An implementation for selection operation.
 */
public class SelectionImpl extends DefaultClicks {

    /**
     * Constructor.
     * @param gm
     *      the GameModel.
     */
    protected SelectionImpl(final GameModel gm) {
        super(gm);
        // TODO Auto-generated constructor stub
    }

    @Override
    protected void singleClickPerformed(final MouseEvent e) {
        /* If the element isn't selectable */

        /* 
         * TODO Deve chiedere al GameElementView a quale gruppo appartiene
         *      Verificare se esiste il Player e se l'azione è performabile
         *      Seleziona l'elemento o come specificato sotto.
         */
        if (!(e.getSource() instanceof GameElement)) {
            getGm().getBoard().clearSelection();
        } else {
            final GameElementView source = (GameElementView) e.getSource();

            /* If the element is selectable but Crlt is not pressed */
            if (!getMultiSelection()) {
                getGm().getBoard().clearSelection();
            }

            /* In both case Ctrl is pressed or not:
             * - deselect the element if it's already selected;
             * - select the element if it's not selected.
             */
            if (getGm().getBoard().getSelected().contains(source.getGameElementModel())) {
                getGm().getBoard().deselect(source.getGameElementModel());
            } else {
                getGm().getBoard().select(source.getGameElementModel());
            }
        }
    }

    @Override
    protected void doubleClickPerformed(final MouseEvent e) {
        /* 
         * TODO Deve chiedere al GameElementView a quale gruppo appartiene
         *      Verificare se esiste il Player e se l'azione è performabile.
         *      Se possibile esegue l'azione principale.
         */
    }

    @Override
    protected void rightClickPerformed(final MouseEvent e) {
        /* 
         * TODO Deve chiedere al GameElementView a quale gruppo appartiene
         *      Verificare se esiste il Player e se l'azione è performabile.
         *      Restituisce le azioni possibili.
         */
    }

}
