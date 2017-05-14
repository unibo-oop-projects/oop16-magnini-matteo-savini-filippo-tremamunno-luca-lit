package oop.lit.controller.base;

import javafx.scene.input.MouseEvent;
import oop.lit.model.GameModel;
import oop.lit.model.SelectableElementGroupModel;
import oop.lit.util.IllegalInputException;
import oop.lit.view.BoardView;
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
        if (e.getSource() instanceof GameElementView) {
            final GameElementView source = (GameElementView) e.getSource();
            if (getGm().getPlayingPlayer().isPresent() && source.getGroup() instanceof SelectableElementGroupView) {
                final SelectableElementGroupModel sourceGroup = ((SelectableElementGroupView) source.getGroup())
                        .getGroupModel();
                if (sourceGroup.getSelected().contains(source.getGameElementModel())) {
                    sourceGroup.deselect(source.getGameElementModel());
                } else {
                    if (!getMultiSelection()) {
                        sourceGroup.clearSelection();
                    }
                    sourceGroup.select(source.getGameElementModel());
                }
            }
        }
        if (e.getSource() instanceof BoardView) {
            getGm().getBoard().clearSelection();
        }
    }

    @Override
    protected void doubleClickPerformed(final MouseEvent e) {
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
        if (e.getSource() instanceof BoardView) {
            getGm().getBoard().clearSelection();
        }
    }
}
