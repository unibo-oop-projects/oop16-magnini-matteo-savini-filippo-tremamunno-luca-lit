package oop.lit.test.model;
//CHECKSTYLE:OFF
import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.Test;

import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.model.elements.DummyElement;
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
        final ElementGroup<GameElement> group = new ElementGroupImpl<>();
        final NotifyCounter counter = new NotifyCounter();
        group.attach(counter);
        final GameElement e1 = new TestElements.GE("e1");
        final GameElement e2 = new TestElements.GE("e2");
        final GameElement e3 = new TestElements.GE("e3");
        assertTrue(group.addElement(e1));
        assertEquals(1, counter.getCount());
        assertFalse(group.addElement(e1));
        assertEquals(1, counter.getCount());
        assertTrue(group.addElement(e3));
        assertTrue(group.addElement(e2));
        assertEquals(3, counter.getCount());
        assertEquals(Arrays.asList(e1, e3, e2), group.getElements());
        assertEquals(3, counter.getCount());
        try {
            group.addElement(new DummyElement(e2.getId()));
            fail("can't add dummy elements");
        } catch (Exception e) {
            if (e.getClass() != IllegalArgumentException.class) {
                fail("wrong exception thrown");
            }
        }

        assertFalse(group.getAndRemove(new TestElements.GE("e3")).isPresent());
        assertEquals(Arrays.asList(e1, e3, e2), group.getElements());
        assertEquals(3, counter.getCount());

        final Optional<GameElement> getRes = group.getAndRemove(new DummyElement(e3.getId()));
        assertTrue(getRes.isPresent());
        assertSame(e3, getRes.get());
        assertEquals(4, counter.getCount());
        assertEquals(Arrays.asList(e1, e2), group.getElements());

        assertTrue(group.removeElement(e2));
        assertEquals(5, counter.getCount());
        assertEquals(Arrays.asList(e1), group.getElements());

        assertTrue(group.addElement(e2));
        assertEquals(6, counter.getCount());
        assertEquals(Arrays.asList(e1, e2), group.getElements());
    }

    @Test
    public void testSelectableGroup() {
        final SelectableElementGroup<GameElement> group = new SG<>();
        final NotifyCounter counter = new NotifyCounter();
        group.attach(counter);
        final GameElement e1 = new TestElements.GE("e1");
        final GameElement e2 = new TestElements.GE("e2");
        final GameElement e3 = new TestElements.GE("e3");
        assertTrue(group.addElement(e1));
        assertTrue(group.addElement(e2));
        assertTrue(group.addElement(e3));
        assertEquals(3, counter.getCount());
        assertEquals(Collections.emptyList(), group.getSelected());
        assertTrue(group.select(e1));
        assertEquals(4, counter.getCount());
        assertFalse(group.select(e1));
        assertEquals(4, counter.getCount());
        assertTrue(group.select(new DummyElement(e3.getId())));
        assertEquals(5, counter.getCount());
        assertTrue(group.select(e2));
        assertEquals(6, counter.getCount());
        assertFalse(group.select(new TestElements.GE("e2")));
        assertEquals(6, counter.getCount());
        assertEquals(Arrays.asList(e1, e3, e2), group.getSelected());
        assertSame(e3, group.getSelected().get(1));

        assertTrue(group.deselect(new DummyElement(e1.getId())));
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
        @Override
        public List<Action> getSelectedActions(final Player playingPlayer, final List<Player> turnPlayers) {
            return null;
        }
    }
}
