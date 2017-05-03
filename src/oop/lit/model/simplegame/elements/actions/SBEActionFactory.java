package oop.lit.model.simplegame.elements.actions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import oop.lit.model.simplegame.SimplePlayerManager;
import oop.lit.model.util.permission.ActionsManager;
import oop.lit.model.util.permission.PermissionEditActionBuilder;
import oop.lit.util.InputRequestsFactory;

/**
 * An action factory providing basic actions.
 */
public class SBEActionFactory {
    private final InputRequestsFactory irFactory;
    private final SimplePlayerManager pManager;
    /**
     * @param irFactory
     *      the input request factory of the utilized view.
     * @param pManager
     *      this game player manager.
     */
    public SBEActionFactory(final InputRequestsFactory irFactory, final SimplePlayerManager pManager) {
        this.irFactory = irFactory;
        this.pManager = pManager;
    }
    /**
     * Get a list containing all PermissionEditActionBuilder for all non-gm players,
     * only if the playing player is a gm (relative to the provided ActionsManager).
     * If the playing player is not a gm (or is not present), 
     * or there are no non-gm players returns an empty list.
     * @param manager
     *      an ActionsManager.
     * @return
     *      the list.
     */
    public List<PermissionEditActionBuilder> getPermissionEditAB(final ActionsManager manager) {
        if (!pManager.getPlayingPlayer().isPresent() || !pManager.getPlayingPlayer().get().isGM()) {
            return Collections.emptyList();
        }
        final List<PermissionEditActionBuilder> res = new ArrayList<>();
        pManager.getPlayers().stream().filter(player -> !player.isGM()).forEach(player -> {
            res.add(manager.getPermissionEditActionBuilder(irFactory, player));
        });
        return res;
    }
}
