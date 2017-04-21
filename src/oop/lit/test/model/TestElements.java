package oop.lit.test.model;
//CHECKSTYLE:OFF
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.Test;

import javafx.scene.image.Image;
import oop.lit.model.Player;
import oop.lit.model.actions.Action;
import oop.lit.model.elements.AbstractBoardElement;
import oop.lit.model.elements.AbstractGameElement;
import oop.lit.model.elements.BoardElement;
import oop.lit.model.elements.GameElement;
import oop.lit.util.Vector2DImpl;

/**
 * A class for testing GameElements.
 */
public class TestElements {
    @Test
    public void testAbstractGameElement() {
        final GameElement ge = new GE(null);
        assertFalse(ge.getName().isPresent());
        final GameElement ge2 = new GE("ge");
        assertTrue(ge2.getName().isPresent());
        assertEquals("ge", ge2.getName().get());
    }

    @Test
    public void testAbstractBoardElement() {
        final NotifyCounter counter = new NotifyCounter();
        final BoardElement be = new BE(null);
        assertFalse(be.getName().isPresent());
        final BoardElement be2 = new BE("be");
        assertTrue(be2.getName().isPresent());
        assertEquals("be", be2.getName().get());
        be.attach(counter);
        assertEquals(new Vector2DImpl(0,0), be.getPosition());
        be.move(new Vector2DImpl(1,3));
        assertEquals(1, counter.getCount());
        assertEquals(new Vector2DImpl(1,3), be.getPosition());
        be.move(new Vector2DImpl(2,-5));
        assertEquals(2, counter.getCount());
        assertEquals(new Vector2DImpl(3,-2), be.getPosition());
        //TODO test su scale.
        assertEquals(0, be.getRotation(), 0.001);
        be.rotate(-360*5 + 23.2);
        assertEquals(3, counter.getCount());
        assertEquals(23.2, be.getRotation(), 0.001);
        be.rotate(-25);
        assertEquals(4, counter.getCount());
        assertEquals(358.2, be.getRotation(), 0.001);
    }

    public static class GE extends AbstractGameElement {
        public GE(final String name) {
            super(name);
        }
        @Override
        public List<Action> getActions(final Player playingPlayer, final List<Player> turnPlayers) {
            return null;
        }
        @Override
        public Optional<Action> getMainAction(final Player playingPlayer, final List<Player> turnPlayers) {
            return null;
        }
        @Override
        public Image getImage() {
            return null;
        }
    }

    public static class BE extends AbstractBoardElement {
        public BE(final String name) {
            super(name);
        }

        @Override
        public boolean canMove(final Player playingPlayer, final List<Player> turnPlayers) {
            return false;
        }

        @Override
        public boolean canScale(final Player playingPlayer, final List<Player> turnPlayers) {
            return false;
        }

        @Override
        public boolean canRotate(final Player playingPlayer, final List<Player> turnPlayers) {
            return false;
        }

        @Override
        public List<Action> getActions(final Player playingPlayer, final List<Player> turnPlayers) {
            return null;
        }

        @Override
        public Optional<Action> getMainAction(final Player playingPlayer, final List<Player> turnPlayers) {
            return null;
        }

        @Override
        public Image getImage() {
            return null;
        }
        
    }
}
