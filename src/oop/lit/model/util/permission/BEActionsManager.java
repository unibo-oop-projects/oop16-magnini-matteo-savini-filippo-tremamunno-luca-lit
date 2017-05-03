package oop.lit.model.util.permission;

import oop.lit.model.Player;
import oop.lit.model.util.permission.PermissionHolder.Permission;
import oop.lit.util.InputRequestsFactory;

/**
 * An ActionsManager for a BoardElement.
 * Holds also informations about which player can move, scale and rotate the element.
 */
public class BEActionsManager extends ActionsManager {
    private final PermissionHolder movePermission = new PermissionHolder("Can move");
    private final PermissionHolder scalePermission = new PermissionHolder("Can scale");
    private final PermissionHolder rotatePermission = new PermissionHolder("Can rotate");
    /**
     * @param player
     *      a player.
     * @param isPlayerTurn
     *      if it is the provided player turn.
     * @return
     *      if the player can move this element now.
     */
    public boolean canMove(final Player player, final boolean isPlayerTurn) {
        return this.movePermission.canPlayerDo(player, isPlayerTurn);
    }
    /**
     * @param player
     *      a player.
     * @param isPlayerTurn
     *      if it is the provided player turn.
     * @return
     *      if the player can rotate this element now.
     */
    public boolean canRotate(final Player player, final boolean isPlayerTurn) {
        return this.rotatePermission.canPlayerDo(player, isPlayerTurn);
    }
    /**
     * @param player
     *      a player.
     * @param isPlayerTurn
     *      if it is the provided player turn.
     * @return
     *      if the player can scale this element now.
     */
    public boolean canScale(final Player player, final boolean isPlayerTurn) {
        return this.scalePermission.canPlayerDo(player, isPlayerTurn);
    }

    /**
     * Sets player move permission. 
     * @param player
     *      a player.
     * @param permission
     *      the new player permission about moving.
     */
    public void setMovePermission(final Player player, final Permission permission) {
        this.movePermission.setPlayerPermission(player, permission);
    }
    /**
     * Sets player scale permission. 
     * @param player
     *      a player.
     * @param permission
     *      the new player permission about scaling.
     */
    public void setScalePermission(final Player player, final Permission permission) {
        this.scalePermission.setPlayerPermission(player, permission);
    }
    /**
     * Sets player rotate permission. 
     * @param player
     *      a player.
     * @param permission
     *      the new player permission about rotating.
     */
    public void setRotatePermission(final Player player, final Permission permission) {
        this.rotatePermission.setPlayerPermission(player, permission);
    }

    @Override
    public PermissionEditActionBuilder getPermissionEditActionBuilder(final InputRequestsFactory irFactory, final Player player) {
        return super.getPermissionEditActionBuilder(irFactory, player)
                .addPermissionHolder(movePermission)
                .addPermissionHolder(scalePermission)
                .addPermissionHolder(rotatePermission);
    }
}
