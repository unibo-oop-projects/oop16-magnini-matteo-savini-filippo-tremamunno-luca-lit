package oop.lit.model.groups;

import java.util.HashSet;
import java.util.Set;

import oop.lit.model.ElementGroupModel;
import oop.lit.model.GroupViewerModel;
import oop.lit.model.SelectableElementGroupModel;
import oop.lit.util.AbstractObservable;
import oop.lit.util.Observer;

/**
 * Implementation of a groupViewer.
 */
public class GroupViewer extends AbstractObservable implements GroupViewerModel {
    private final Set<ElementGroupModel> groups = new HashSet<>();
    private final Set<SelectableElementGroupModel> selectableGroups = new HashSet<>();
    private final Set<GroupObserver> observers = new HashSet<>(); 

    /**
     * Shows a group as a non selectable group (if it is not already showing).
     * If the group was being shown as a SelectableElementGroup it will be now shown as a non selectable element group.
     * @param group
     *      the group to be shown
     *
     * @throws IllegalArgumentException
     *      if the provided group is not visualizable.
     */
    public void showGroup(final ElementGroup<?> group) {
        if (!group.isVisualizable()) {
            throw new IllegalArgumentException();
        }
        this.selectableGroups.remove(group);
        final ElementGroupModel gm = new ElementGroupModel(group);
        this.addGroupObserver(gm);
        if (this.groups.add(gm)) {
            this.notifyObservers();
        }
    }
    /**
     * Shows a group as a SelectableElementGroup (if it is not already showing).
     * If the group was being shown as a non selectable element group it will be now shown as a SelectableElementGroup.
     * @param group
     *      the group to be shown
     *
     * @throws IllegalArgumentException
     *      if the provided group is not visualizable.
     */
    public void showSelectable(final SelectableElementGroup<?> group) {
        if (!group.isVisualizable()) {
            throw new IllegalArgumentException();
        }
        this.groups.remove(group);
        final SelectableElementGroupModel gm = new SelectableElementGroupModel(group);
        if (this.selectableGroups.add(gm)) {
            this.notifyObservers();
        }
        this.addGroupObserver(gm);
    }

    @Override
    public Set<ElementGroupModel> getNonSelectableGroups() {
        return new HashSet<>(this.groups);
    }

    @Override
    public Set<SelectableElementGroupModel> getSelectableGroups() {
        return new HashSet<>(this.selectableGroups);
    }

    @Override
    public void stopShowing(final ElementGroupModel group) {
        if (this.groups.remove(group) || this.selectableGroups.remove(group)) {
            this.notifyObservers();
        }
    }

    /**
     * Stops a group from being shown.
     * @param group
     *      the group to not be shown anymore
     */
    public void stopShowing(final ElementGroup<?> group) {
        this.stopShowing(new ElementGroupModel(group));
    }

    //adds a group observer.
    private void addGroupObserver(final ElementGroupModel group) {
        this.observers.add(this.new GroupObserver(group));
    }
    //used by group observer to notify when a group is no longer visualizable
    private void notifyNotVisualizable(final ElementGroupModel group, final GroupObserver observer) {
        this.groups.remove(group);
        this.selectableGroups.remove(group);
        this.observers.remove(observer);
    }

    //used to monitor groups, in order to stop showing them if they can't be shown anymore.
    private class GroupObserver implements Observer {
        private final ElementGroupModel group; 
        GroupObserver(final ElementGroupModel group) {
            this.group = group;
            group.attach(this);
        }
        @Override
        public void notifyChange() {
            if (!group.isVisualizable()) {
                GroupViewer.this.notifyNotVisualizable(this.group, this);
            }
        }
        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + ((this.group == null) ? 0 : this.group.hashCode());
            return result;
        }
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            if (!(obj instanceof GroupObserver)) {
                return false;
            }
            final GroupObserver other = (GroupObserver) obj;
            if (this.group == null) {
                if (other.group != null) {
                    return false;
                }
            } else if (!this.group.equals(other.group)) {
                return false;
            }
            return true;
        }
    }
}
