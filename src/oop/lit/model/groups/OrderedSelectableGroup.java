package oop.lit.model.groups;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import oop.lit.model.Action;
import oop.lit.model.PlayerModel;
import oop.lit.model.actions.AbstractAction;
import oop.lit.model.elements.GameElement;
import oop.lit.util.IllegalInputException;

/**
 * A selectable group, providing two actions for changing the contained elements order.
 *
 * @param <H>
 *      the type of elements held.
 */
public class OrderedSelectableGroup<H extends GameElement> extends AbstractSelectableElementGroup<H> {
    /**
     * 
     */
    private static final long serialVersionUID = -8508601291729482496L;

    /**
     * @param initialElements
     *      the initial elements contained by this group.
     * @param name
     *      this group name.
     */
    public OrderedSelectableGroup(final List<? extends H> initialElements, final Optional<String> name) {
        super(initialElements, name);
    }

    /**
     * @param name
     *      this group name.
     */
    public OrderedSelectableGroup(final Optional<String> name) {
        super(name);
    }

    @Override
    public List<Action> getSelectedActions(final PlayerModel playingPlayer, final List<? extends PlayerModel> turnPlayers) {
        if (this.getSelected().isEmpty()) {
            return Collections.emptyList();
        }
        final List<Action> res = new ArrayList<>();
        final List<Integer> selectedIndex = this.getSelected().stream()
                .map(selectedElement -> this.getElementList().indexOf(selectedElement)).collect(Collectors.toList());
        selectedIndex.sort(Integer::compare);
        if (selectedIndex.get(0) != 0) {
            res.add(new AbstractAction("Move to head") {
                @Override
                public void perform() throws IllegalInputException {
                    for (int i = 0; i < selectedIndex.size(); i++) {
                        final int index = selectedIndex.get(i);
                        Collections.swap(getElementList(), index, index - 1);
                    }
                }
            });
        }
        if (selectedIndex.get(selectedIndex.size() - 1) != (this.getElementList().size() - 1)) {
            res.add(new AbstractAction("Move to tail") {
                @Override
                public void perform() throws IllegalInputException {
                    for (int i = selectedIndex.size() - 1; i >= 0; i--) {
                        final int index = selectedIndex.get(i);
                        Collections.swap(getElementList(), index, index + 1);
                    }
                }
            });
        }
        return res;
    }
}
