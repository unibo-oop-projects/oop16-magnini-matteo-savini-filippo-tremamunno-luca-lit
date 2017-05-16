package oop.lit.view.controller;

import oop.lit.view.controller.drag_and_drop.DragAndDropImpl;
import oop.lit.view.controller.resize.ResizeImpl;
import oop.lit.view.controller.rotate.RotateImpl;
import oop.lit.view.controller.selection_and_actions.SelectionAndActionsImpl;

/**
 * ViewControllerManager is a bridge between View and Controller.
 */
public interface ViewControllerManager {

    /**
     * Getter for SelectionAndActionsImpl.
     * @return a SelectionAndActionsImpl.
     */
    SelectionAndActionsImpl getSelectionAndAction();

    /**
     * Getter for DragAndDropImpl.
     * @return a DragAndDropImpl.
     */
    DragAndDropImpl getDragAndDrop();

    /**
     * Getter for RotateImpl.
     * @return a RotateImpl.
     */
    RotateImpl getRotate();

    /**
     * Getter for ResizeImpl.
     * @return a ResizeImpl.
     */
    ResizeImpl getResize();
}
