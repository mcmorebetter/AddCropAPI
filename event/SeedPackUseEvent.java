package com.github.teamhungry22.addcrop.api.event;

import com.github.teamhungry22.addcrop.core.objects.action.SeedPackType;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class SeedPackUseEvent extends Event implements Cancellable {
    private static final HandlerList handlers = new HandlerList();
    private final Player player;
    private final Location location;
    private final ItemStack itemStack;
    private final String cropId;
    private final String stage;
    private final int range;
    private final SeedPackType type;
    private boolean isCancelled;

    public SeedPackUseEvent(Player player, Location location, ItemStack itemStack, String cropId, String stage, int range, SeedPackType type) {
        this.player = player;
        this.location = location;
        this.itemStack = itemStack;
        this.cropId = cropId;
        this.stage = stage;
        this.range = range;
        this.type = type;
    }

    public Player getPlayer() {
        return player;
    }

    public Location getLocation() {
        return location;
    }

    public ItemStack getItemStack() {
        return itemStack;
    }

    public String getCropId() {
        return cropId;
    }

    public String getStage() {
        return stage;
    }

    public int getRange() {
        return range;
    }

    public SeedPackType getType() {
        return type;
    }

    @Override
    public boolean isCancelled() {
        return isCancelled;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.isCancelled = cancel;
    }

    @NotNull
    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}
