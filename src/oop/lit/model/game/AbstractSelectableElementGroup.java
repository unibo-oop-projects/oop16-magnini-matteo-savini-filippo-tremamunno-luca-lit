package oop.lit.model.game;

import java.util.ArrayList;
import java.util.List;

import oop.lit.model.GameElementModel;
import oop.lit.model.elements.GameElement;

/**
 * A partial implementation of a SelectableElementGroup.
 * Full implementation need only to implement the wrap method from AbstractElementGroup and the getSelectedActions method.
 *
 * @param <I>
 *         the type of gameElements that can be added
 * @param <H>
 *         the type of gameElements held
 */
public abstract class AbstractSelectableElementGroup<I extends GameElement, H extends GameElement>
        extends AbstractElementGroup<I, H> implements SelectableElementGroup<I, H> {
    private final List<H> selectedElements = new ArrayList<>();
    /**
     * Creates an empty ElementGroup.
     */
    public AbstractSelectableElementGroup() {
        super();
    }

    /**
     * Creates an ElementGroup containing the specified elements.
     *
     * @param initialElements
     *      the elements this group will contain initially.
     */
    public AbstractSelectableElementGroup(final List<? extends I> initialElements) {
        super(initialElements);
    }

    @Override
    public boolean removeElement(final GameElementModel element) {
        //se ho chiesto di rimuovere un elemento selezionato lo cavo anche dalla selezione.
        if (super.removeElement(element)) {
            this.selectedElements.remove(element);
            return true;
        }
        return false;
    }

    @Override
    public boolean select(final GameElementModel element) {
        final List<H> elements = this.getElements();
        if (!elements.contains(element) || this.selectedElements.contains(element)) {
            return false;
        }
        selectedElements.add(elements.get(elements.indexOf(element)));
        this.notifyObservers();
        return true;
    }

    @Override
    public boolean deselect(final GameElementModel element) {
        final boolean res = this.selectedElements.remove(element);
        if (res) {
            this.notifyObservers();
        }
        return res;
    }

    @Override
    public void clearSelection() {
        if (!this.selectedElements.isEmpty()) {
            this.selectedElements.clear();
            this.notifyObservers();
        }
    }

    @Override
    public List<H> getSelected() {
        return new ArrayList<>(this.selectedElements);
    }
}
