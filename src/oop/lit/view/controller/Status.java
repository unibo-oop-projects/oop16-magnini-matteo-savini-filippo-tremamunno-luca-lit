package oop.lit.view.controller;

/**
 * Defines a finite state automata to avoid any kind of bugs related to
 * selection and geometry transforms.
 */
public class Status {

    private boolean selectionStarted;

    /**
     * @return the selectionStarted.
     */
    public boolean isSelectionStarted() {
        return selectionStarted;
    }

    /**
     * @param selectionStarted the selectionStarted to set.
     */
    public void setSelectionStarted(final boolean selectionStarted) {
        this.selectionStarted = selectionStarted;
    }
}
