package oop.lit.model.simplegame.elements.actions;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import oop.lit.model.actions.AbstractAction;
import oop.lit.model.actions.Action;
import oop.lit.model.simplegame.SimpleBoard;
import oop.lit.model.simplegame.SimplePlayerHand;
import oop.lit.model.simplegame.SimplePlayerManager;
import oop.lit.model.simplegame.elements.BasicSBE;
import oop.lit.model.simplegame.elements.GroupSBE;
import oop.lit.util.CollectionsUtils;
import oop.lit.util.IllegalInputException;
import oop.lit.util.InputRequest;
import oop.lit.util.InputRequestsFactory;
import oop.lit.util.RandomSingleton;

/**
 * An action factory for a Basic simple board element.
 */
public class BasicSBEActionFactory extends SBEActionFactory {
    private final InputRequestsFactory irFactory;
    private final SimplePlayerManager pManager;
    private final SimpleBoard board;

    /**
     * @param irFactory
     *      the input request factory of the utilized view.
     * @param pManager
     *      this game player manager.
     * @param board
     *      this game board.
     */
    public BasicSBEActionFactory(final InputRequestsFactory irFactory, final SimplePlayerManager pManager, final SimpleBoard board) {
        super(irFactory, pManager);
        this.irFactory = irFactory;
        this.pManager = pManager;
        this.board = board;
    }

//SEND TO GROUP ACTIONS
    /**
     * Get a send to group action. Sends the provided element to the top of the group.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getSendToGroupTopAction(final BasicSBE element) {
        return new SendToGroupAction("Send to group top", element, this.irFactory, this.pManager, this.board) {
            @Override
            protected int getPosition(final GroupSBE chosenGroup) throws IllegalInputException {
                return 0;
            }
        };
    }

    /**
     * Get a send to group action. Sends the provided element to the bottom of the group.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getSendToGroupBottomAction(final BasicSBE element) {
        return new SendToGroupAction("Send to group bottom", element, this.irFactory, this.pManager, this.board) {
            @Override
            protected int getPosition(final GroupSBE chosenGroup) throws IllegalInputException {
                return chosenGroup.getContainedElementsSize();
            }
        };
    }

    /**
     * Get a send to group action. Sends the provided element to a random position in the group.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getSendToGroupRandomAction(final BasicSBE element) {
        return new SendToGroupAction("Send to group random position", element, this.irFactory, this.pManager, this.board) {
            @Override
            protected int getPosition(final GroupSBE chosenGroup) throws IllegalInputException {
                return RandomSingleton.get().nextInt(chosenGroup.getContainedElementsSize());
            }
        };
    }

    /**
     * Get a send to group action. Sends the provided element to the (user) specified position in the group.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getSendToGroupSpecificAction(final BasicSBE element) {
        return new SendToGroupAction("Send to group specific position", element, this.irFactory, this.pManager, this.board) {
            private Optional<InputRequest<Integer>> positionIR = Optional.empty();
            @Override
            public List<InputRequest<?>> getRequests() {
                final List<InputRequest<?>> requests = super.getRequests();
                this.positionIR = Optional.of(irFactory.getIntInputRequest("position", Optional.empty()));
                requests.add(this.positionIR.get());
                return requests;
            }
            @Override
            protected int getPosition(final GroupSBE chosenGroup) throws IllegalInputException {
                if (!this.positionIR.isPresent()) {
                    throw new IllegalInputException("This action needs input");
                }
                if (!this.positionIR.get().getStoredValue().isPresent()) {
                    throw new IllegalInputException("Insert a value for \"" + this.positionIR.get().getLabel() + "\"");
                }
                final int value = this.positionIR.get().getStoredValue().get();
                if (value < 1 || value > chosenGroup.getContainedElementsSize() + 1) {
                    throw new IllegalInputException("Invalid value for \"" + this.positionIR.get().getLabel() + "\";\n"
                            + "Value must be between 1 and " + (chosenGroup.getContainedElementsSize() + 1));
                }
                this.positionIR = Optional.empty();
                return value - 1;
            }
        };
    }

//GET SEND TO HAND ACTION

    /**
     * Get a send to group action. Sends the provided element to the top of the group.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getSendToHandAction(final BasicSBE element) {
        return new AbstractAction("Send to hand") {
            private Optional<InputRequest<SimplePlayerHand>> handRequest;
            @Override
            public boolean canBePerformed() {
                return element.isOnBoard() //l'elemento è nella board
                        && pManager.getPlayingPlayer().isPresent() //c'è un playingPlayer
                        && (pManager.getPlayerHand(pManager.getPlayingPlayer().get()).isPresent() //il playing player ha una mano associata o
                                || (pManager.getPlayingPlayer().get().isGM() //il player è gm e c'è almeno una mano associata ad un player.
                                        && !pManager.getAllPlayersHand().isEmpty()));
            }
            @Override
            public List<InputRequest<?>> getRequests() {
                this.checkPerformable();
                if (pManager.getPlayingPlayer().get().isGM()) {
                    this.handRequest = Optional.of(irFactory.getChoiceInputRequest(
                            "Player",
                            pManager.getAllPlayersHand().entrySet().stream().collect(
                                    Collectors.toMap(entry -> entry.getKey().getName(), entry -> entry.getValue())),
                            Optional.empty()
                            ));
                    return Arrays.asList(this.handRequest.get());
                }
                this.handRequest = Optional.empty();
                return Collections.emptyList();
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
              //avendo fatto checkPerformable se canBePerformed funziona sono sicuro che ci sono elementi dentro gli optional.
                if (pManager.getPlayingPlayer().get().isGM() && !this.handRequest.isPresent()) {
                    throw new IllegalInputException("This action needs input");
                }
                if (this.handRequest.isPresent()) {
                    final Optional<SimplePlayerHand> value = this.handRequest.get().getStoredValue();
                    if (!value.isPresent()) {
                        throw new IllegalInputException("Insert a value for \"" + this.handRequest.get().getLabel() + "\"");
                    }
                    element.sendToHand(value.get());
                    this.handRequest = Optional.empty();
                } else {
                    element.sendToHand(pManager.getPlayerHand(pManager.getPlayingPlayer().get()).get());
                }
            }
        };
    }

//GET SEND TO BOARD ACTION

    /**
     * Get a send to board action. Sends the provided element to the board it belongs to.
     * @param element
     *      an element.
     * @return
     *      the action.
     */
    public Action getSendToBoardAction(final BasicSBE element) {
        return new AbstractAction("Send to board") {
            @Override
            public boolean canBePerformed() {
                return !element.isOnBoard();
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                element.sendToBoard();
            }
        };

    }
    //classe basica per le send to group actions varie.
    private abstract static class SendToGroupAction extends AbstractAction {
        private final InputRequestsFactory irFactory;
        private final SimplePlayerManager pManager;
        private final SimpleBoard board;
        private final BasicSBE element;
        private Optional<InputRequest<GroupSBE>> groupChoice;

        protected SendToGroupAction(final String label, final BasicSBE element, final InputRequestsFactory irFactory, final SimplePlayerManager pManager, final SimpleBoard board) {
            super(label);
            this.irFactory = irFactory;
            this.board = board;
            this.pManager = pManager;
            this.element = element;
        }

        @Override
        public boolean canBePerformed() {
            if (!this.pManager.getPlayingPlayer().isPresent()) {
                return false;
            }
            return this.element.isOnBoard() && !this.getPossibleGroups().isEmpty();
        }
        @Override
        public List<InputRequest<?>> getRequests() {
            this.checkPerformable();
            this.groupChoice = Optional
                    .of(this.irFactory.getChoiceInputRequest("group",
                            CollectionsUtils.mapWithDifferentStrings(
                                    this.getPossibleGroups(),
                                    group -> group.getName().orElse("(no name")),
                            Optional.empty()));
            return Arrays.asList(this.groupChoice.get());
        }

        @Override
        public void perform() throws IllegalInputException {
            this.checkPerformable();
            if (!this.groupChoice.isPresent()) {
                throw new IllegalInputException("Thi action needs input");
            }
            if (!this.groupChoice.get().getStoredValue().isPresent()) {
                throw new IllegalInputException("insert value for \"" + this.groupChoice.get().getLabel() + "\"");
            }
            final GroupSBE group = this.groupChoice.get().getStoredValue().get();
            try {
                this.element.sendToGroup(group, getPosition(group));
            } catch (IllegalArgumentException e) {
                throw new IllegalInputException("position not valid; must be between 1 and "
                        + (group.getContainedElementsSize() + 1) + " (for the provided group)");
            }
            this.groupChoice = Optional.empty();
        }

        private List<GroupSBE> getPossibleGroups() {
            final List<GroupSBE> groups = this.board.getGroups();
            groups.removeIf(group -> !group.canPlayerAdd(
                        this.pManager.getPlayingPlayer().get(),
                        this.pManager.isPlayerTurn(this.pManager.getPlayingPlayer().get())
                    ));
            return groups;
        }

        protected abstract int getPosition(GroupSBE chosenGroup) throws IllegalInputException;
    };
}
