package oop.lit.model.elements;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.model.util.permission.ActionsManager;

/**
 * A GameElement managing who can perform actions thorugh an ActionsManager.
 * Subclasses should add actions to the ActionsManager.
 */
public abstract class PermissionsGameElement extends AbstractGameElement {
    private final ActionsManager am = new ActionsManager();
    /**
     * @param name
     *      the name of the element;
     */
    protected PermissionsGameElement(final Optional<String> name) {
        super(name);
    }

    /**
     * @return
     *      this element ActionsManager
     */
    protected ActionsManager getActionsManager() {
        return this.am;
    }
    @Override
    public List<Action> getActions(final Player playingPlayer, final List<Player> turnPlayers) {
        return this.am.getActions(playingPlayer, turnPlayers.contains(playingPlayer)).stream()
                .filter(Action::canBePerformed).collect(Collectors.toList());
    }
}
