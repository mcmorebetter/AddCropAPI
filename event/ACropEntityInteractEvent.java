package com.github.teamhungry22.addcrop.api.event;

import com.github.teamhungry22.addcrop.core.objects.entity.AddCropEntity;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

public class ACropEntityInteractEvent extends Event implements Cancellable {
    private static final HandlerList handlers = new HandlerList();
    private final Player player;
    private final Entity entity;
    private final AddCropEntity addCropEntity;
    private boolean isCancelled;

    public ACropEntityInteractEvent(Player player, AddCropEntity addCropEntity) {
        this.player = player;
        this.entity = addCropEntity.getEntity();
        this.addCropEntity = addCropEntity;
    }

    public Player getPlayer() {
        return player;
    }

    public Entity getEntity() {
        return entity;
    }

    public Location getLocation() {
        return entity.getLocation();
    }

    public AddCropEntity getAddCropEntity() {
        return addCropEntity;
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
