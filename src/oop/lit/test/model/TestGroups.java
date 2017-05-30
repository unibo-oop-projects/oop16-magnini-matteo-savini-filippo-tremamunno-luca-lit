package oop.lit.test.model;
//CHECKSTYLE:OFF
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.Test;

import oop.lit.model.Action;
import oop.lit.model.GameElementModel;
import oop.lit.model.PlayerModel;
import oop.lit.model.elements.GameElement;
import oop.lit.model.groups.AbstractSelectableElementGroup;
import oop.lit.model.groups.ElementGroup;
import oop.lit.model.groups.ElementGroupImpl;
import oop.lit.model.groups.SelectableElementGroup;

/**
 * A class for testing ElementGroups.
 */
public class TestGroups {
    @Test
    public void testElementGroup() {
        final ElementGroup<GameElement> group = new ElementGroupImpl<>(Optional.empty());
        final NotifyCounter counter = new NotifyCounter();
        group.attach(counter);
        final GameElement e1 = new TestElements.GE(Optional.of("e1"));
        final GameElement e2 = new TestElements.GE(Optional.of("e2"));
        final GameElement e3 = new TestElements.GE(Optional.of("e3"));
        assertTrue(group.addElement(e1));
        assertEquals(1, counter.getCount());
        assertFalse(group.addElement(e1));
        assertEquals(1, counter.getCount());
        assertTrue(group.addElement(e3));
        assertTrue(group.addElement(e2));
        assertEquals(3, counter.getCount());
        assertEquals(Arrays.asList(e1, e3, e2), group.getElements());
        assertEquals(3, counter.getCount());

        assertFalse(group.removeElement(new TestElements.GE(Optional.of("e3"))));
        assertEquals(Arrays.asList(e1, e3, e2), group.getElements());
        assertEquals(3, counter.getCount());

        assertTrue(group.removeElement(e3));
        assertEquals(4, counter.getCount());
        assertEquals(Arrays.asList(e1, e2), group.getElements());

        assertTrue(group.removeElement(e2));
        assertEquals(5, counter.getCount());
        assertEquals(Arrays.asList(e1), group.getElements());

        assertTrue(group.addElement(e3));
        assertEquals(6, counter.getCount());
        assertEquals(Arrays.asList(e1, e3), group.getElements());

        group.clear();
        assertEquals(7, counter.getCount());
        assertEquals(Collections.emptyList(), group.getElements());
    }

    @Test
    public void testSelectableGroup() {
        final SelectableElementGroup<GameElement> group = new SG<>();
        final NotifyCounter counter = new NotifyCounter();
        group.attach(counter);
        final GameElement e1 = new TestElements.GE(Optional.of("e1"));
        final GameElement e2 = new TestElements.GE(Optional.of("e2"));
        final GameElement e3 = new TestElements.GE(Optional.of("e3"));
        assertTrue(group.addElement(e1));
        assertTrue(group.addElement(e2));
        assertTrue(group.addElement(e3));
        assertEquals(3, counter.getCount());
        assertEquals(Collections.emptyList(), group.getSelected());
        assertTrue(group.select(e1));
        assertEquals(4, counter.getCount());
        assertFalse(group.select(e1));
        assertEquals(4, counter.getCount());
        assertTrue(group.select((GameElementModel) e3));
        assertEquals(5, counter.getCount());
        assertTrue(group.select(e2));
        assertEquals(6, counter.getCount());
        assertFalse(group.select(new TestElements.GE(Optional.of("e2"))));
        assertEquals(6, counter.getCount());
        assertEquals(Arrays.asList(e1, e3, e2), group.getSelected());
        assertSame(e3, group.getSelected().get(1));

        assertTrue(group.deselect((GameElementModel) e1));
        assertEquals(7, counter.getCount());
        assertEquals(Arrays.asList(e3, e2), group.getSelected());
        group.clearSelection();
        assertEquals(8, counter.getCount());
        assertEquals(Collections.emptyList(), group.getSelected());
        assertTrue(group.select(e1));
        assertEquals(9, counter.getCount());
        assertEquals(Arrays.asList(e1), group.getSelected());
    }
    public static class SG<H extends GameElement> extends AbstractSelectableElementGroup<H> {
        /**
         * 
         */
        private static final long serialVersionUID = -983246134149623522L;
        public SG() {
            super(Optional.empty());
        }
        @Override
        public List<Action> getSelectedActions(final PlayerModel playingPlayer, final List<? extends PlayerModel> turnPlayers) {
            return null;
        }
    }
}
