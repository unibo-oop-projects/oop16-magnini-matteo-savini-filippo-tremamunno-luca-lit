package oop.lit.model.util.permission;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import oop.lit.model.Player;
import oop.lit.model.actions.AbstractAction;
import oop.lit.model.actions.Action;
import oop.lit.model.util.permission.PermissionHolder.Permission;
import oop.lit.util.IllegalInputException;
import oop.lit.util.InputRequest;
import oop.lit.util.InputRequestsFactory;

/**
 * A builder for a permission edit action for a specific player.
 */
public class PermissionEditActionBuilder {
    private final Map<PermissionHolder, Integer> holdersMap = new HashMap<>();
    private final InputRequestsFactory irFactory;
    private final Player player;
    private int curr; //= 0
    private boolean used; //= false

    /**
     * @param irFactory
     *      the input request factory of the utilized view.
     * @param player
     *      the player this permission edit builder is about.
     */
    public PermissionEditActionBuilder(final InputRequestsFactory irFactory, final Player player) {
        this.irFactory = irFactory;
        this.player = player;
    }
    /**
     * Adds a permission holder if it was not already added.
     * @param holder
     *      a permission holder.
     * @return
     *      this.
     */
    public PermissionEditActionBuilder addPermissionHolder(final PermissionHolder holder) {
        if (!this.holdersMap.containsKey(holder)) {
            this.holdersMap.put(holder, this.curr++);
        }
        return this;
    }

    /**
     * @return
     *      the edit action.
     *
     * @throws IllegalStateException
     *      if no permission was set or if this builder was already used.
     */
    public Action build() {
        if (this.holdersMap.isEmpty()) {
            throw new IllegalStateException("No permission holder set");
        }
        if (this.used) {
            throw new IllegalStateException("Builder was already used");
        }
        this.used = true;
        return new AbstractAction("Edit " + player.getName() + "permission") {
            private final List<PermissionHolder> holders = getSortedHolders();
            private Optional<List<InputRequest<Permission>>> requests = Optional.empty();

            @Override
            public List<InputRequest<?>> getRequests() {
                final List<InputRequest<Permission>> res = new ArrayList<>();
                holders.forEach(holder -> {
                    res.add(irFactory.getChoiceInputRequest(
                            holder.getLabel(), 
                            Arrays.asList(Permission.values()).stream()
                                    .collect(Collectors.toMap(Permission::toString, Function.identity())),
                            Optional.of(holder.getPlayerPermission(player).toString())));
                });
                this.requests = Optional.of(res);
                return new ArrayList<>(this.requests.get());
            }
            @Override
            public void perform() throws IllegalInputException {
                this.checkPerformable();
                if (!this.requests.isPresent()) {
                    throw new IllegalInputException("This action needs input.");
                }
                if (!this.requests.get().stream().allMatch(request -> request.getStoredValue().isPresent())) {
                    throw new IllegalInputException("Insert all values");
                }
                for (int i = 0; i < holders.size(); i++) {
                    this.holders.get(i).setPlayerPermission(player, this.requests.get().get(i).getStoredValue().get());
                }
                this.requests = Optional.empty();
            }
        };
    }

    private List<PermissionHolder> getSortedHolders() {
        final List<PermissionHolder> res = new ArrayList<>(holdersMap.keySet());
        res.sort(Comparator.comparing(this.holdersMap::get));
        return res;
    }
}
