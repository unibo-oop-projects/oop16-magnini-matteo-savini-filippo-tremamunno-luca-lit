package oop.lit.model.simplegame;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import oop.lit.model.Action;
import oop.lit.model.PlayerModel;
import oop.lit.model.actions.AbstractAction;
import oop.lit.model.actions.Actions;
import oop.lit.model.groups.GroupViewer;
import oop.lit.model.simplegame.elements.actions.FlippableSBEActionFactory;
import oop.lit.model.simplegame.elements.actions.GroupSBEActionFactory;
import oop.lit.model.simplegame.elements.builders.BasicSBEBuilder;
import oop.lit.model.simplegame.elements.builders.FlippableSBEBuilder;
import oop.lit.model.simplegame.elements.builders.GroupSBEBuilder;
import oop.lit.model.util.images.ImageLoader;
import oop.lit.model.util.images.WrappedImage;
import oop.lit.util.CollectionsUtils;
import oop.lit.util.FileType;
import oop.lit.util.IllegalInputException;
import oop.lit.util.InputRequest;
import oop.lit.util.InputRequestsFactory;

/**
 * An action factory for a simple game.
 * The canBePerformed method result of the actions provided by this factory depends only on the provided playerManager state.
 */
public class SimpleGameActionFactory implements Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 2707527727675709457L;
    private final SimpleBoard board;
    private final SimplePlayerManager pManager;
    private final GroupViewer gViewer;
    private final FlippableSBEActionFactory flippableActionFactory;
    private final GroupSBEActionFactory groupElementActionFactory;
    private final GroupActionFactory groupActionFactory;
    private final ImageLoader imageLoader;

    /**
     * @param board
     *      the game board.
     * @param pManager
     *      the game player manager.
     * @param gViewer
     *      the game group viewer.
     * @param flippableActionFactory
     *      the game flippable element action factory.
     * @param groupElementActionFactory
     *      the game group element action factory.
     * @param groupActionFactory
     *      the game group action factory.
     * @param imageLoader
     *      the game image loader.
     */
    public SimpleGameActionFactory(final SimpleBoard board, final SimplePlayerManager pManager,
            final GroupViewer gViewer, final FlippableSBEActionFactory flippableActionFactory,
            final GroupSBEActionFactory groupElementActionFactory, final GroupActionFactory groupActionFactory,
            final ImageLoader imageLoader) {
        super();
        this.board = board;
        this.pManager = pManager;
        this.gViewer = gViewer;
        this.flippableActionFactory = flippableActionFactory;
        this.groupElementActionFactory = groupElementActionFactory;
        this.groupActionFactory = groupActionFactory;
        this.imageLoader = imageLoader;
    }

    /**
     * @return
     *      an action used to add a player to the player manager; automatically adds an hand to the player.
     */
    public Action getAddPlayerAction() {
        return new AbstractAction("Add player") {
            private Optional<InputRequest<String>> nameIR = Optional.empty();
            private Optional<InputRequest<Boolean>> gmIR = Optional.empty();

            @Override
            public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
                this.checkPerformable();
                nameIR = Optional.of(irFactory.getStringInputRequest("Player name", Optional.empty()));
                gmIR = Optional.of(irFactory.getBooleanInputRequest("Make gm", Optional.of(false)));
                return Arrays.asList(nameIR.get(), gmIR.get());
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                final String name = Actions.checkPresentAndGet(this.nameIR);
                final boolean gm = Actions.checkPresentAndGet(this.gmIR);
                final SimplePlayer player = new SimplePlayer(name, gm);
                if (!pManager.addPlayer(player)) {
                    throw new IllegalInputException("A player with that name already exists");
                }
                pManager.addPlayerHand(player, new SimplePlayerHand(player, groupActionFactory));
                nameIR = Optional.empty();
                gmIR = Optional.empty();
            }
        };
    }

    /**
     * @return
     *      an action used to remove a player from the player manager.
     */
    public Action getRemovePlayerAction() {
        return new AbstractAction("Remove player") {
            private Optional<InputRequest<SimplePlayer>> playerIR = Optional.empty();
            @Override
            public boolean canBePerformed() {
                return !pManager.getPlayers().isEmpty();
            }
            @Override
            public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
                this.checkPerformable();
                playerIR = Optional.of(irFactory.getChoiceInputRequest(
                        "Player",
                        CollectionsUtils.mapWithDifferentStrings(pManager.getPlayers(), PlayerModel::getName),
                        Optional.empty()));
                return Arrays.asList(playerIR.get());
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                if (!pManager.removePlayer(Actions.checkPresentAndGet(playerIR))) {
                    throw new IllegalInputException("Provided player is not valid");
                }
                playerIR = Optional.empty();
            }
        };
    }

    /**
     * @return
     *      an action used to load an image in the ImageLoader.
     */
    public Action getLoadImageAction() {
        return new AbstractAction("Load image") {
            private Optional<InputRequest<File>> fileIR = Optional.empty();
            private Optional<InputRequest<String>> nameIr = Optional.empty();
            @Override
            public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
                this.checkPerformable();
                this.fileIR = Optional.of(irFactory.getFileInputRequest("Image", false, FileType.IMAGE));
                this.nameIr = Optional.of(irFactory.getStringInputRequest("Image name", Optional.empty()));
                return Arrays.asList(this.fileIR.get(), this.nameIr.get());
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                try {
                    imageLoader.loadImage(Actions.checkPresentAndGet(this.fileIR), Actions.checkPresentAndGet(this.nameIr));
                } catch (IllegalArgumentException e) {
                    throw new IllegalInputException(e.getMessage());
                } catch (IOException e)  {
                    throw new IllegalInputException(e.getMessage());
                }
                fileIR = Optional.empty();
                nameIr = Optional.empty();
            }
        };
    }

    /**
     * @return
     *      a show hand action; if the playingPlayer is not a gm shows is hand (adds it to the group viewer).
     *      if the playingPlayer is a gm, asks which player hand is to be shown, then shows it.
     */
    public Action getShowHandAction() {
        return new AbstractAction("Show player hand") {
            private Optional<InputRequest<SimplePlayerHand>> handRequest = Optional.empty();
            @Override
            public boolean canBePerformed() {
                return pManager.getPlayingPlayer().isPresent()
                       && (pManager.getPlayerHand(pManager.getPlayingPlayer().get()).isPresent()
                          || (pManager.getPlayingPlayer().get().isGM()
                             && !pManager.getAllPlayersHand().values().isEmpty()));
            }
            @Override
            public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
                this.checkPerformable();
                if (pManager.getPlayingPlayer().get().isGM()) {
                    handRequest = Optional.of(irFactory.getChoiceInputRequest(
                            "Player hand",
                            CollectionsUtils.mapWithDifferentStrings(pManager.getAllPlayersHand().values(),
                                    hand -> hand.getGroupName().orElse("(no name)")),
                            Optional.empty()));
                    return Arrays.asList(handRequest.get());
                }
                handRequest = Optional.empty();
                return Collections.emptyList();
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                if (pManager.getPlayingPlayer().get().isGM()) {
                    gViewer.showSelectable(Actions.checkPresentAndGet(this.handRequest));
                    this.handRequest = Optional.empty();
                } else {
                    gViewer.showSelectable(pManager.getPlayerHand(pManager.getPlayingPlayer().get()).get());
                }
            }
        };
    }

    /**
     * @return
     *      an action used to set which player turn it is.
     */
    public Action getSetTurnAction() {
        return new AbstractAction("Set turn") {
            private Optional<InputRequest<SimplePlayer>> playerIR = Optional.empty();
            @Override
            public boolean canBePerformed() {
                return !pManager.getPlayers().isEmpty();
            }
            @Override
            public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
                this.checkPerformable();
                this.playerIR = Optional.of(irFactory.getChoiceInputRequest(
                        "Player",
                        CollectionsUtils.mapWithDifferentStrings(pManager.getPlayers(), PlayerModel::getName),
                        Optional.empty()));
                return Arrays.asList(this.playerIR.get());
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                pManager.setActivePlayer(Actions.checkPresentAndGet(playerIR));
                this.playerIR = Optional.empty();
            }
        };
    }

    /**
     * @return
     *      an action used to add a BasicSBE to the board.
     */
    public Action getAddBasicElementAction() {
        return new AbstractAction("Add element") {
            private Optional<InputRequest<String>> nameIR = Optional.empty();
            private Optional<InputRequest<WrappedImage>> imageIR = Optional.empty();

            @Override
            public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
                this.checkPerformable();
                this.nameIR = Optional.of(irFactory.getStringInputRequest("Name", Optional.empty()));
                this.imageIR = Optional.of(
                        irFactory.getImageChoiceInputRequest("Image", imageLoader.getImagesMap(), Optional.empty()));
                return Arrays.asList(this.nameIR.get(), this.imageIR.get());
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                final Optional<String> name = Actions.checkAndGet(this.nameIR);
                final Optional<WrappedImage> image = Actions.checkAndGet(this.imageIR);
                final BasicSBEBuilder builder = new BasicSBEBuilder(board, flippableActionFactory);
                if (name.isPresent()) {
                    builder.setName(name.get());
                }
                if (image.isPresent()) {
                    builder.setImage(image.get());
                }
                board.addElement(builder.build());
                this.nameIR = Optional.empty();
                this.imageIR = Optional.empty();
            }
        };
    }

    /**
     * @return
     *      an action used to add a GroupSBE to the board.
     */
    public Action getAddGroupElementAction() {
        return new AbstractAction("Add group element") {
            private Optional<InputRequest<String>> nameIR = Optional.empty();
            private Optional<InputRequest<WrappedImage>> imageIR = Optional.empty();

            @Override
            public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
                this.checkPerformable();
                this.nameIR = Optional.of(irFactory.getStringInputRequest("Name", Optional.empty()));
                this.imageIR = Optional.of(
                        irFactory.getImageChoiceInputRequest("Image", imageLoader.getImagesMap(), Optional.empty()));
                return Arrays.asList(this.nameIR.get(), this.imageIR.get());
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                final Optional<String> name = Actions.checkAndGet(this.nameIR);
                final Optional<WrappedImage> image = Actions.checkAndGet(this.imageIR);
                final GroupSBEBuilder builder = new GroupSBEBuilder(groupElementActionFactory, groupActionFactory);
                if (name.isPresent()) {
                    builder.setName(name.get());
                }
                if (image.isPresent()) {
                    builder.setImage(image.get());
                }
                board.addElement(builder.build());
                this.nameIR = Optional.empty();
                this.imageIR = Optional.empty();
            }
        };
    }

    /**
     * @return
     *      an action used to add a FlippableSBE to the board.
     */
    public Action getAddFlippableElementAction() {
        return new AbstractAction("Add flippable element") {
            private Optional<InputRequest<String>> nameIR = Optional.empty();
            private Optional<InputRequest<WrappedImage>> imageIR = Optional.empty();
            private Optional<InputRequest<WrappedImage>> backImageIR = Optional.empty();

            @Override
            public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
                this.checkPerformable();
                this.nameIR = Optional.of(irFactory.getStringInputRequest("Name", Optional.empty()));
                this.imageIR = Optional.of(
                        irFactory.getImageChoiceInputRequest("Front image", imageLoader.getImagesMap(), Optional.empty()));
                this.backImageIR = Optional.of(
                        irFactory.getImageChoiceInputRequest("Back image", imageLoader.getImagesMap(), Optional.empty())); 
                return Arrays.asList(this.nameIR.get(), this.imageIR.get(), this.backImageIR.get());
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                final Optional<String> name = Actions.checkAndGet(this.nameIR);
                final Optional<WrappedImage> frontImage = Actions.checkAndGet(this.imageIR);
                final Optional<WrappedImage> backImage = Actions.checkAndGet(this.backImageIR);
                final FlippableSBEBuilder builder = new FlippableSBEBuilder(board, flippableActionFactory);
                if (name.isPresent()) {
                    builder.setName(name.get());
                }
                if (frontImage.isPresent()) {
                    builder.setFrontImage(frontImage.get());
                }
                if (backImage.isPresent()) {
                    builder.setBackImage(backImage.get());
                }
                board.addElement(builder.build());
                this.nameIR = Optional.empty();
                this.imageIR = Optional.empty();
                this.backImageIR = Optional.empty();
            }
        };
    }

    /**
     * @return
     *      an action used to change the playingPlayer.
     */
    public Action getChangePlayerAction() {
        return new AbstractAction("Change player") {
            private Optional<InputRequest<SimplePlayer>> playerIR = Optional.empty();
            @Override
            public boolean canBePerformed() {
                return !pManager.getPlayers().isEmpty();
            }
            @Override
            public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
                this.playerIR = Optional.of(irFactory.getChoiceInputRequest("Player",
                        CollectionsUtils.mapWithDifferentStrings(pManager.getPlayers(), PlayerModel::getName),
                        Optional.empty()));
                return Arrays.asList(playerIR.get());
            }
            @Override
            public void perform() throws IllegalInputException {
                pManager.setPlayingPlayer(Actions.checkPresentAndGet(this.playerIR));
            }
        };
    }
}
