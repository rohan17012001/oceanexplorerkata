package com.kata.oceanexplorer.exception;

import com.kata.oceanexplorer.model.Position;

public class ObstacleEncounteredException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private final Position blockedAt;

	public ObstacleEncounteredException(Position blockedAt) {
		super("Move blocked by obstacle at: blockedAt=" + blockedAt);
		this.blockedAt = blockedAt;
	}

	public Position getBlockedAt() {
		return blockedAt;
	}
}

