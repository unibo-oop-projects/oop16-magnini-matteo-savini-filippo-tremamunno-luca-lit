package oop.lit.model.util.permission;

import java.util.ArrayList;
import java.util.List;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;

/**
 * A class used to keep track of various PermissionHolders and get a PermissionEdit action to modify them.
 */
public class PermissionManager {
    private final List<PermissionHolder> addedPermission = new ArrayList<>();
    /**
     * Adds a permission holder.
     * @param holder
     *      the permission holder to be added.
     */
    public void addPermission(final PermissionHolder holder) {
        this.addedPermission.add(holder);
    }

    /**
     * @param player
     *      a player
     * @return
     *      an action used to modify permission for the provided player.
     */
    public Action getPermissionEditAction(final Player player) {
        return this.getPermissionEditActionBuilder(player).build();
    }

    /**
     * @param player
     *      a player
     * @return
     *      a PermissionEditActionBuilder for the provided player.
     */
    protected PermissionEditActionBuilder getPermissionEditActionBuilder(final Player player) {
        final PermissionEditActionBuilder builder = new PermissionEditActionBuilder(player);
        this.addedPermission.forEach(builder::addPermissionHolder);
        return builder;
    }
}
