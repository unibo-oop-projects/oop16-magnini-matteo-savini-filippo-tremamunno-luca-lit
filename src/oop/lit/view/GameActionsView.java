package oop.lit.view;

import java.util.stream.Collectors;

import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import oop.lit.model.GameModel;
import oop.lit.util.Observer;

/**
 * A class used to show what actions can be performed by the current game.
 */
public class GameActionsView implements Observer {
    private final GameModel game;
    private final ActionPerformer performer;
    private final VBox showBox;

    /**
     * @param game
     *      the game the view refers to.
     * @param performer
     *      the view ActionPerformer.
     * @param showBox
     *      where the possible actions are to be shown.
     */
    public GameActionsView(final GameModel game, final ActionPerformer performer, final VBox showBox) {
        this.game = game;
        this.performer = performer;
        this.showBox = showBox;
        this.game.attach(this);
        this.updateActions();
    }
    @Override
    public void notifyChange() {
        this.updateActions();
    }
    /**
     * A method to be called when this is to be removed.
     */
    public void removed() {
        this.game.detach(this);
    }
    private void updateActions() {
        this.showBox.getChildren().clear();
        this.showBox.getChildren().addAll(game.getActions().stream().map(action -> {
            final Button b = new Button(action.getLabel());
            b.setOnMouseClicked(e -> this.performer.performAction(action));
            return b;
        }).collect(Collectors.toList()));
    }
}
