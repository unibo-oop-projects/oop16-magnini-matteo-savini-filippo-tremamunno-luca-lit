package oop.lit.view.fundamentals;

import java.util.HashMap;
import java.util.Map;

import javafx.scene.control.TabPane;
import oop.lit.model.ElementGroupModel;
import oop.lit.model.GroupViewerModel;
import oop.lit.model.SelectableElementGroupModel;
import oop.lit.util.Observer;

/**
 *
 */
public class GroupViewerView implements Observer {
    private final TabPane tabPane;
    private final GroupViewerModel groupViewer;
    private final Map<SelectableElementGroupModel, SelectableElementGroupView> selectableMap = new HashMap<>();
    private final Map<ElementGroupModel, ElementGroupView> nonSelectableMap = new HashMap<>();

    /**
     * 
     */
    public GroupViewerView(final TabPane tabPane, final GroupViewerModel groupViewer) {
        this.tabPane = tabPane;
        this.groupViewer = groupViewer;
        this.groupViewer.attach(this);
    }

    @Override
    public void notifyChange() {
        
    }
}
