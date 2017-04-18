package oop.lit.test.model;
//CHECKSTYLE:OFF

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;

import oop.lit.model.Player;
import oop.lit.model.actions.AbstractAction;
import oop.lit.model.actions.Action;
import oop.lit.model.actions.ActionsManager;
import oop.lit.model.actions.BEActionsManager;
import oop.lit.util.IllegalInputException;
import oop.lit.util.InputRequest;

/**
 * A class for testing ActionsManager.
 */
public class TestActions {
    @Test
    public void testActionEquals() {
        final Action a1 = new TestAction("a");
        final Action a2 = new TestAction("b");
        final Action a3 = new TestAction("a");
        assertEquals(a1, a1);
        assertEquals(a1, a3);
        assertEquals(a3, a1);
        assertNotEquals(a1, a2);
        assertNotEquals(a2, a1);
    }

    @Test
    public void testActionsManager() {
        final ActionsManager am = new ActionsManager();
        final Player p1 = new Player("p1");
        final Player p2 = new Player("p2");
        final TestAction aa = new TestAction("a");
        final TestAction ab = new TestAction("b");
        final TestAction ac = new TestAction("c");
        final TestAction ad = new TestAction("d");
        final TestAction ae = new TestAction("e");

        assertTrue(am.addAction(aa));
        assertFalse(am.addAction(new TestAction("a")));
        assertTrue(am.addAction(ab));
        assertTrue(am.addAction(ac));
        assertEquals(3, am.getAllActions().size());
        assertTrue(am.addAction(new TestAction("d")));
        assertTrue(am.addAction(ae));
        assertEquals(5, am.getAllActions().size());

        assertEquals(0, am.getActions(p1, false).size());
        assertEquals(0, am.getActions(p1, true).size());
        am.setPermission(ad, p1, true);
        am.setPermission(ae, p1, false);
        am.setPermission(ac, p1, true);
        assertEquals(Arrays.asList(ac, ad, ae), am.getActions(p1, true));
        assertEquals(Arrays.asList(ae), am.getActions(p1, false));
        assertEquals(0, am.getActions(p2, true).size());
        am.removePermission(ae, p1);
        assertEquals(Arrays.asList(ac, ad), am.getActions(p1, true));
        assertEquals(0, am.getActions(p1, false).size());

        am.setPermission(aa, p2, true);
        am.setPermission(ab, p2, true);
        am.setPermission(ac, p2, true);
        assertEquals(0, am.getActions(p2, false).size());
        am.setPermission(ac, new Player("p2"), false);
        assertEquals(Arrays.asList(ac), am.getActions(p2, false));
    }

    @Test
    public void testBEActionsManager() {
        final BEActionsManager am = new BEActionsManager();
        final Player p1 = new Player("p1");
        final Player p2 = new Player("p2");

        am.setMovePermission(p1, true);
        am.setMovePermission(p2, false);

        assertTrue(am.canMove(p1, true));
        assertFalse(am.canMove(p1, false));
        assertTrue(am.canMove(p2, true));
        assertTrue(am.canMove(new Player("p2"), false));
        assertFalse(am.canMove(new Player("p3"), false));
    }

    public static class TestAction extends AbstractAction {
        public TestAction(final String label) {
            super(label);
        }

        @Override
        public boolean canBePerformed() {
            return true;
        }

        @Override
        public List<InputRequest<?>> getRequests() {
            return null;
        }

        @Override
        public void perform() throws IllegalInputException {
        }
        
    }
}
