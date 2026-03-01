package com.github.teamhungry22.addcrop.api.event;

import com.github.teamhungry22.addcrop.core.line.Line;
import com.github.teamhungry22.addcrop.core.objects.entity.AddCropEntity;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ACropEntityBreakEvent extends Event implements Cancellable {
    private static final HandlerList handlers = new HandlerList();
    private final Entity killer;
    private final Entity entity;
    private final AddCropEntity addCropEntity;
    private final List<Line> lineList;
    private boolean isCancelled;

    public ACropEntityBreakEvent(Entity killer, AddCropEntity addCropEntity, List<Line> lineList) {
        this.killer = killer;
        this.entity = addCropEntity.getEntity();
        this.addCropEntity = addCropEntity;
        this.lineList = lineList;
    }

    public Entity getKiller() {
        return killer;
    }

    public Entity getEntity() {
        return entity;
    }

    public List<Line> getLineList() {
        return lineList;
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
