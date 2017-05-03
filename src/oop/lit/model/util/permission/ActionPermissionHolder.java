package oop.lit.model.util.permission;

import oop.lit.model.actions.Action;

/**
 * A PermissionHolder holding information about an action permission.
 */
public class ActionPermissionHolder extends PermissionHolder {
    private final Action action;
    /**
     * @param action
     *      the action this holder permission are about. 
     */
    public ActionPermissionHolder(final Action action) {
        super("(A) " + action.getLabel());
        this.action = action;
    }

    /**
     * @return
     *      the action this holder permission are about.
     */
    public Action getAction() {
        return this.action;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + ((action == null) ? 0 : action.hashCode());
        return result;
    }
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ActionPermissionHolder other = (ActionPermissionHolder) obj;
        if (action == null) {
            if (other.action != null) {
                return false;
            }
        } else if (!action.equals(other.action)) {
            return false;
        }
        return true;
    }
}
