package oop.lit.model;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import oop.lit.model.game.Game;
import oop.lit.model.simplegame.SimpleGame;

/**
 * A wrapper class for a Game, for better encapsulation.
 */
public class GameModel {
    /**
     * The GameFactory for the default game.
     */
    public static final GameFactory DEFAULT_GAME_FACTORY = (view) -> {
        return new GameModel(new SimpleGame());
    }; //TODO mettere SimpleGameFactory.
    private final Game<?, ?> game;
    private final BoardModel board;

    /**
     * @param game
     *      the game to be wrapped
     */
    public GameModel(final Game<?, ?> game) {
        this.game = game;
        this.board = new BoardModel(game.getBoard());
    }
    /**
     * @return this game board.
     */
    public BoardModel getBoard() {
        return this.board;
    }

    /**
     * @return this game GroupViewer
     */
    public GroupViewerModel getGroupViewer() {
        return this.game.getGroupViewer();
    }

    /**
     * @return this game players.
     */
    public List<Player> getPlayers() {
        return Collections.unmodifiableList(this.game.getPlayerManager().getPlayers());
    }

    /**
     * @return the players playing this turn
     */
    public List<Player> getActivePlayers() {
        return Collections.unmodifiableList(this.game.getPlayerManager().getActivePlayers());
    }
    //In alcuni casi l'ordine della lista potrebbe avere un significato

    /**
     * @return an optional containing the playing player, or an empty optional if it was not set
     */
    public Optional<Player> getPlayingPlayer() {
        return Optional.ofNullable(this.game.getPlayerManager().getPlayingPlayer().orElse(null));
    }

    /**
     * @return the list of actions that can be performed on this game
     */
    public List<Action> getActions() {
        return this.game.getActions();
    }
}
