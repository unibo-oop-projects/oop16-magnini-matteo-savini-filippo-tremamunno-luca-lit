package oop.lit.model.simplegame.elements.actions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import oop.lit.model.actions.AbstractAction;
import oop.lit.model.actions.Action;
import oop.lit.model.groups.GroupViewer;
import oop.lit.model.simplegame.SimplePlayerManager;
import oop.lit.model.simplegame.elements.GroupSBE;
import oop.lit.util.IllegalInputException;
import oop.lit.util.InputRequest;
import oop.lit.util.InputRequestsFactory;
import oop.lit.util.RandomSingleton;

/**
 * An action factory for a Group simple board element.
 */
public class GroupSBEActionFactory extends SBEActionFactory {
    private final GroupViewer groupViewer;

    /**
     * @param pManager
     *      this game player manager.
     * @param groupViewer
     *      this game group viewer.
     */
    public GroupSBEActionFactory(final SimplePlayerManager pManager, final GroupViewer groupViewer) {
        super(pManager);
        this.groupViewer = groupViewer;
    }

    /**
     * Get an action used to show the contained group in the group viewer as a non-selectable group.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getShowGroupAction(final GroupSBE element) {
        return new AbstractAction("See group content") {
            @Override
            public boolean canBePerformed() {
                return element.getSelectableElementGroupModel().isVisualizable();
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                groupViewer.showGroup(element.getSelectableElementGroupModel());
            }
        };
    }
    /**
     * Get an action used to show the contained group in the group viewer as a selectable group;
     * users will be able to select the contained elements and perform actions on the selected elements.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getUseGroupAction(final GroupSBE element) {
        return new AbstractAction("Use group content") {
            @Override
            public boolean canBePerformed() {
                return element.getSelectableElementGroupModel().isVisualizable();
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                groupViewer.showSelectable(element.getSelectableElementGroupModel());
            }
        };
    }
    /**
     * Get a shuffle action for the provided element.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getShuffleAction(final GroupSBE element) {
        return this.getShuffleAction(Arrays.asList(element));
    }
    /**
     * Get a shuffle action for the provided elements (shuffles them all at once.
     * @param elements
     *      a collection of elements.
     * @return
     *      the action.
     */
    public Action getShuffleAction(final Collection<GroupSBE> elements) {
        return new AbstractAction("Shuffle") {
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                elements.forEach(GroupSBE::shuffle);
            }
        };
    }

    /**
     * Get a draw action for the provided element. Sends the first element of the group to the board it belongs to.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getDrawFromTopAction(final GroupSBE element) {
        return new DrawAction("Draw from top", element) {
            @Override
            protected int getPosition() throws IllegalInputException {
                return 0;
            }
        };
    }

    /**
     * Get a draw action for the provided element. Sends the last element of the group to the board it belongs to.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getDrawFromBottomAction(final GroupSBE element) {
        return new DrawAction("Draw from bottom", element) {
            @Override
            protected int getPosition() throws IllegalInputException {
                return element.getContainedElementsSize() - 1;
            }
        };
    }

    /**
     * Get a draw action for the provided element. Sends a random element of the group to the board it belongs to.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getDrawRandomAction(final GroupSBE element) {
        return new DrawAction("Draw random", element) {
            @Override
            protected int getPosition() throws IllegalInputException {
                return RandomSingleton.get().nextInt(element.getContainedElementsSize());
            }
        };
    }

    /**
     * Get a draw action for the provided element. Sends the element of the group in the specified position to the board it belongs to.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getDrawSpecificAction(final GroupSBE element) {
        return new DrawAction("Draw specific", element) {
            private Optional<InputRequest<Integer>> positionRequest = Optional.empty();
            @Override
            public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
                this.checkPerformable();
                final List<InputRequest<?>> res = new ArrayList<>(super.getRequests(irFactory));
                this.positionRequest = Optional.of(irFactory.getIntInputRequest("position", Optional.empty()));
                res.add(this.positionRequest.get());
                return res;
            }
            @Override
            protected int getPosition() throws IllegalInputException {
                if (!this.positionRequest.isPresent()) {
                    throw new IllegalInputException("This action needs input");
                }
                final Optional<Integer> value = positionRequest.get().getStoredValue();
                if (!value.isPresent()) {
                    throw new IllegalInputException("Insert a value for \"" + positionRequest.get().getLabel() + "\"");
                }
                if (value.get() < 1 || value.get() > element.getContainedElementsSize() + 1) {
                    throw new IllegalInputException("Invalid value for \"" + positionRequest.get().getLabel() + "\";\n"
                            + "Value must be between 1 and " + (element.getContainedElementsSize() + 1));
                }
                this.positionRequest = Optional.empty();
                return value.get() - 1;
            }
        };
    }

    private abstract static class DrawAction extends AbstractAction {
        private final GroupSBE element;
        protected DrawAction(final String label, final GroupSBE element) {
            super(label);
            this.element = element;
        }
        @Override
        public boolean canBePerformed() {
            return element.getContainedElementsSize() > 0;
        }
        @Override
        public void perform() throws IllegalInputException {
            this.checkPerformable();
            this.element.draw(this.getPosition());
        }
        protected abstract int getPosition() throws IllegalInputException;
    }
}
