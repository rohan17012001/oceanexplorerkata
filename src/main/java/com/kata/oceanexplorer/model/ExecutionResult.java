package com.kata.oceanexplorer.model;

import java.util.Objects;

public class ExecutionResult {
    public enum Status {
        SUCCESS,
        STOPPED
    }
    private final Position position;
    private final Status status;
    private final Direction direction;
    private final int stepsProcessed;
    private final Position blockedAt;

    public ExecutionResult(Position position, Status status, Direction direction, int stepsProcessed, Position blockedAt) {
        this.position = Objects.requireNonNull(position, "Position cannot be null");
        this.status = Objects.requireNonNull(status, "Status cannot be null");
        this.direction = Objects.requireNonNull(direction, "Direction cannot be null");
        this.stepsProcessed = stepsProcessed;
        this.blockedAt = blockedAt;
    }

    public Position getPosition() {
        return position;
    }
    public Status getStatus() {
        return status;
    }
    public Direction getDirection() {
        return direction;
    }
    public int getStepsProcessed() {
        return stepsProcessed;
    }
    public Position getBlockedAt() {
        return blockedAt;
    }
}
