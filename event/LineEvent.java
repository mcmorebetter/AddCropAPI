package com.github.teamhungry22.addcrop.api.event;

import com.github.teamhungry22.addcrop.core.line.LineResult;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.Map;

public class LineEvent extends Event implements Cancellable {
    private static final HandlerList handlers = new HandlerList();
    private final Entity entity;
    private final Location location;
    private final Map<String, Object> line;
    private final LineResult lineResult;
    private boolean isCancelled;

    public LineEvent(Entity entity, Location location, LineResult lineResult, Map<String, Object> line) {
        this.entity = entity;
        this.location = location;
        this.lineResult = lineResult;
        this.line = line;
    }

    public Entity getEntity() {
        return entity;
    }

    public Location getLocation() {
        return location;
    }

    public LineResult getLineResult() {
        return lineResult;
    }

    public Map<String, Object> getLine() {
        return line;
    }

    @Override
    public boolean isCancelled() {
        return isCancelled;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.isCancelled = cancel;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}