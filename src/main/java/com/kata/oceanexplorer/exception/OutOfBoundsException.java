package com.kata.oceanexplorer.exception;

import com.kata.oceanexplorer.model.Position;

public class OutOfBoundsException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private final Position attemptedPosition;

	public OutOfBoundsException(Position attemptedPosition) {
		super("Move would leave grid bounds: attemptedPosition=" + attemptedPosition);
		this.attemptedPosition = attemptedPosition;
	}

	public Position getPosition() {
		return attemptedPosition;
	}
}

