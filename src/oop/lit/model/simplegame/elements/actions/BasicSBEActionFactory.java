package oop.lit.model.simplegame.elements.actions;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import oop.lit.model.actions.AbstractAction;
import oop.lit.model.actions.Action;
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
    private final SimplePlayerManager pManager;

    /**
     * @param pManager
     *      this game player manager.
     */
    public BasicSBEActionFactory(final SimplePlayerManager pManager) {
        super(pManager);
        this.pManager = pManager;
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
        return this.getSendToGroupTopAction(Arrays.asList(element));
    }
    /**
     * Get a send to group action. Sends the provided elements to the top of the group.
     * @param elements
     *      an collection of elements.
     * @return
     *      the action.
     */
    public Action getSendToGroupTopAction(final Collection<BasicSBE> elements) {
        return new SendToGroupAction("Send to group top", elements, this.pManager) {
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
        return this.getSendToGroupBottomAction(Arrays.asList(element));
    }
    /**
     * Get a send to group action. Sends the provided elements to the bottom of the group.
     * @param elements
     *      an collection of elements.
     * @return
     *      the action.
     */
    public Action getSendToGroupBottomAction(final Collection<BasicSBE> elements) {
        return new SendToGroupAction("Send to group bottom", elements, this.pManager) {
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
        return this.getSendToGroupRandomAction(Arrays.asList(element));
    }
    /**
     * Get a send to group action. Sends the provided elements to a random position in the group.
     * @param elements
     *      a collection of elements.
     * @return
     *      the action.
     */
    public Action getSendToGroupRandomAction(final Collection<BasicSBE> elements) {
        return new SendToGroupAction("Send to group random position", elements, this.pManager) {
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
        return this.getSendToGroupSpecificAction(Arrays.asList(element));
    }
    /**
     * Get a send to group action. Sends the provided elements to the (user) specified position in the group.
     * @param elements
     *      an collection of elements.
     * @return
     *      the action.
     */
    public Action getSendToGroupSpecificAction(final Collection<BasicSBE> elements) {
        return new SendToGroupAction("Send to group specific position", elements, this.pManager) {
            private Optional<InputRequest<Integer>> positionIR = Optional.empty();
            @Override
            public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
                final List<InputRequest<?>> requests = super.getRequests(irFactory);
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
     * Get a send to group action. Sends the provided element to the playing
     * player hand or a user defined hand if the player is a gm.
     * 
     * @param element
     *            an element.
     * @return the action.
     */
    public Action getSendToHandAction(final BasicSBE element) {
        return this.getSendToHandAction(Arrays.asList(element));
    }
    /**
     * Get a send to group action. Sends the provided elements to the playing
     * player hand or a user defined hand if the player is a gm.
     * @param elements
     *      a collection of elements.
     * @return
     *      the action.
     */
    public Action getSendToHandAction(final Collection<BasicSBE> elements) {
        return new AbstractAction("Send to hand") {
            private Optional<InputRequest<SimplePlayerHand>> handRequest;
            @Override
            public boolean canBePerformed() {
                return elements.stream().allMatch(BasicSBE::isOnBoard) //gli elementi sono nella board
                        && pManager.getPlayingPlayer().isPresent() //c'è un playingPlayer
                        && (pManager.getPlayerHand(pManager.getPlayingPlayer().get()).isPresent() //il playing player ha una mano associata o
                                || (pManager.getPlayingPlayer().get().isGM() //il player è gm e c'è almeno una mano associata ad un player.
                                        && !pManager.getAllPlayersHand().isEmpty()));
            }
            @Override
            public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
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
                    elements.forEach(element -> element.sendToHand(value.get()));
                    this.handRequest = Optional.empty();
                } else {
                    final SimplePlayerHand playerHand = pManager.getPlayerHand(pManager.getPlayingPlayer().get()).get();
                    elements.forEach(element -> element.sendToHand(playerHand));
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
        return this.getSendToBoardAction(Arrays.asList(element));
    }
    /**
     * Get a send to board action. Sends the provided elements to the board it belongs to.
     * @param elements
     *      a collection of elements.
     * @return
     *      the action.
     */
    public Action getSendToBoardAction(final Collection<BasicSBE> elements) {
        return new AbstractAction("Send to board") {
            @Override
            public boolean canBePerformed() {
                return elements.stream().allMatch(element -> !element.isOnBoard());
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                elements.forEach(BasicSBE::sendToBoard);
            }
        };

    }

    //classe basica per le send to group actions varie. Basta implementare il metodo getPosition (ed eventualmente aggiungere altre input request.
    private abstract static class SendToGroupAction extends AbstractAction {
        private final SimplePlayerManager pManager;
        private final Collection<BasicSBE> elements;
        private Optional<InputRequest<GroupSBE>> groupChoice;

        protected SendToGroupAction(final String label, final Collection<BasicSBE> elements,
                final SimplePlayerManager pManager) {
            super(label);
            this.pManager = pManager;
            this.elements = elements;
        }

        @Override
        public boolean canBePerformed() {
            if (!this.pManager.getPlayingPlayer().isPresent()) {
                return false;
            }
            return this.elements.stream().allMatch(BasicSBE::isOnBoard) && !this.getPossibleGroups().isEmpty();
        }
        @Override
        public List<InputRequest<?>> getRequests(final InputRequestsFactory irFactory) {
            this.checkPerformable();
            this.groupChoice = Optional
                    .of(irFactory.getChoiceInputRequest("group",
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
                final int position = this.getPosition(group);
                this.elements.forEach(element -> element.sendToGroup(group, position));
            } catch (IllegalArgumentException e) {
                throw new IllegalInputException("position not valid; must be between 1 and "
                        + (group.getContainedElementsSize() + 1) + " (for the provided group)");
            }
            this.groupChoice = Optional.empty();
        }

        private Set<GroupSBE> getPossibleGroups() {
            final Optional<Set<GroupSBE>> groups = CollectionsUtils.intersection(
                    this.elements.stream().map(e -> e.getPossibleGroups()).collect(Collectors.toList()));
            if (!groups.isPresent()) {
                return Collections.emptySet();
            }
            groups.get().removeIf(group -> !group.canPlayerAdd(
                        this.pManager.getPlayingPlayer().get(),
                        this.pManager.isPlayerTurn(this.pManager.getPlayingPlayer().get())
                    ));
            return groups.get();
        }

        protected abstract int getPosition(GroupSBE chosenGroup) throws IllegalInputException;
    };
}
