package com.github.teamhungry22.addcrop.api.event;

import com.github.teamhungry22.addcrop.core.command.ReloadType;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

public class ACropReloadEvent extends Event implements Cancellable {
    private static final HandlerList handlers = new HandlerList();
    private final ReloadType reloadType;
    private boolean isCancelled;

    public ACropReloadEvent(ReloadType reloadType) {
        this.reloadType = reloadType;
    }

    public ReloadType getReloadType() {
        return reloadType;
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
