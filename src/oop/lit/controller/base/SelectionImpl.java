package oop.lit.controller.base;

import javafx.scene.input.MouseEvent;
import oop.lit.model.GameModel;
import oop.lit.model.SelectableElementGroupModel;
import oop.lit.util.IllegalInputException;
import oop.lit.view.GameElementView;
import oop.lit.view.SelectableElementGroupView;

/**
 * An implementation for selection operations.
 */
public class SelectionImpl extends DefaultClicks {

    /**
     * Constructor.
     * 
     * @param gm
     *            the GameModel.
     */
    protected SelectionImpl(final GameModel gm) {
        super(gm);
    }

    @Override
    protected void singleClickPerformed(final MouseEvent e) {
        /*
         * Checks:
         * - if the source (where the mouse clicks) is not a GameElementView then clear the selection;
         * - else
         *      - if the PlayingPlayer exists and the source is selectable
         *              - if multi-selection is not on then clear the selection;
         *              - if the element is in the selection then it is deselected;
         *              - else the element is selected.
         */
        if (!(e.getSource() instanceof GameElementView)) {
            //getGm().getBoard().clearSelection();
        } else {
            final GameElementView source = (GameElementView) e.getSource();
            if (getGm().getPlayingPlayer().isPresent() && source.getGroup() instanceof SelectableElementGroupView) {
                final SelectableElementGroupModel sourceGroup = ((SelectableElementGroupView) source.getGroup()).getGroupModel();
                if (sourceGroup.getSelected().contains(source.getGameElementModel())) {
                    sourceGroup.deselect(source.getGameElementModel());
                } else {
                    if (!getMultiSelection()) {
                        sourceGroup.clearSelection();
                    }
                    sourceGroup.select(source.getGameElementModel());
                    System.out.println("POSIZIONE: X = " + source.getX() + " Y = " + source.getY());
                }
            }
        }
    }

    @Override
    protected void doubleClickPerformed(final MouseEvent e) {
        /*
         * Checks:
         * - if the source (where the mouse clicks) is a GameElementView
         *      - if the PlayingPlayer exists and the source is selectable
         *              and a main action is present and it can be performed then it is performed.
         */
        if (e.getSource() instanceof GameElementView) {
            final GameElementView source = (GameElementView) e.getSource();
            if (getGm().getPlayingPlayer().isPresent()
                    && source.getGroup() instanceof SelectableElementGroupView
                    && source.getGameElementModel()
                            .getMainAction(getGm().getPlayingPlayer().get(), getGm().getPlayers()).isPresent()
                    && source.getGameElementModel()
                            .getMainAction(getGm().getPlayingPlayer().get(), getGm().getPlayers()).get()
                            .canBePerformed()) {
                try {
                    source.getGameElementModel().getMainAction(getGm().getPlayingPlayer().get(), getGm().getPlayers())
                            .get().perform();
                } catch (IllegalInputException e1) {
                    e1.printStackTrace();
                }
            }
        }
    }

    @Override
    protected void rightClickPerformed(final MouseEvent e) {
        /*
         * Checks:
         * - if the source (where the mouse clicks) is a GameElementView
         *      - if the PlayingPlayer exists and the source is selectable
         *              - if the source is not selected then clear the selection and add it to selection;
         *              return the actions.
         */
        if (e.getSource() instanceof GameElementView) {
            final GameElementView source = (GameElementView) e.getSource();

            if (getGm().getPlayingPlayer().isPresent() && source.getGroup() instanceof SelectableElementGroupView) {
                if (!getGm().getBoard().getSelected().contains(source.getGameElementModel())) {
                    getGm().getBoard().clearSelection();
                    getGm().getBoard().select(source.getGameElementModel());
                }
                System.out.println("Avoid PMD: 'These nested if statements could be combined'");
                /*
                 * TODO Parte in cui restituisco le azioni possibili. Bisogna decidere in che modo avverto la
                 * view di far comparire una finestra con le opzioni del giocatore.
                 */
            }
        }
    }
}
