package oop.lit.test.view;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import javax.imageio.ImageIO;

import oop.lit.model.Action;
import oop.lit.model.Player;
import oop.lit.model.elements.AbstractBoardElement;
import oop.lit.util.Vector2DImpl;

//CHECKSTYLE:OFF
public class TestElement extends AbstractBoardElement {
    private BufferedImage image;

    public TestElement(final Optional<String> name, final String imagePath) {
        super(name, Optional.empty(), Optional.of(new Vector2DImpl(200,400)), Optional.empty());
        try {
            this.image = ImageIO.read(new File(imagePath));
        } catch (IOException e) {
            this.image = null;
            System.exit(313);
        }
    }

    @Override
    public boolean canMove(Player playingPlayer, List<Player> turnPlayers) {
        return true;
    }

    @Override
    public boolean canScale(Player playingPlayer, List<Player> turnPlayers) {
        return true;
    }

    @Override
    public boolean canRotate(Player playingPlayer, List<Player> turnPlayers) {
        return true;
    }

    @Override
    public List<Action> getActions(Player playingPlayer, List<Player> turnPlayers) {
        return null;
    }

    @Override
    public Optional<Action> getMainAction(Player playingPlayer, List<Player> turnPlayers) {
        return Optional.empty();
    }

    @Override
    public Optional<BufferedImage> getImage() {
        return Optional.ofNullable(image);
    }

}
