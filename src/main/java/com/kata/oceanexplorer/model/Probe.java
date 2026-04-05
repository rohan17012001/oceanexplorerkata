package com.kata.oceanexplorer.model;

import com.kata.oceanexplorer.exception.InvalidCommandException;
import com.kata.oceanexplorer.exception.ObstacleEncounteredException;
import com.kata.oceanexplorer.exception.OutOfBoundsException;

// import ch.qos.logback.core.pattern.PostCompileProcessor;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public final class Probe {

	private Position position;
	private Direction direction;
	private final Grid grid;
	private final LinkedHashSet<Position> visited = new LinkedHashSet<>();

	public Probe(Position startPosition, Direction startDirection, Grid grid) {
		this.position = Objects.requireNonNull(startPosition, "startPosition must not be null");
		this.direction = Objects.requireNonNull(startDirection, "startDirection must not be null");
		this.grid = Objects.requireNonNull(grid, "grid must not be null");

		if (!grid.isWithinBounds(startPosition)) {
			throw new OutOfBoundsException(startPosition);
		}
		if (grid.hasObstacleAt(startPosition)) {
			throw new ObstacleEncounteredException(startPosition);
		}
		visited.add(startPosition);
	}

	public Position getPosition() {
		return position;
	}

	public Direction getDirection() {
		return direction;
	}

	public Grid getGrid() {
		return grid;
	}

	public List<Position> getVisitedPositions() {
		return List.copyOf(new ArrayList<>(visited));
	}

	public Set<Position> getVisitedPositionsSet() {
		return Set.copyOf(visited);
	}

	public void turnLeft() {
		direction = direction.left();
	}

	public void turnRight() {
		direction = direction.right();
	}

	public void moveForward() {
		moveBy(direction.dx(), direction.dy());
	}

	public void moveBackward() {
		moveBy(-direction.dx(), -direction.dy());
	}

	public ExecutionResult execute(String commands) {
		if (commands == null || commands.isBlank()) {
			throw new InvalidCommandException("commands must not be null or blank");
		}

		int stepsProcessed = 0;
		for (int i = 0; i < commands.length(); i++) {
			char c = commands.charAt(i);
			try {
				switch (c) {
					case 'F' -> moveForward();
					case 'B' -> moveBackward();
					case 'L' -> turnLeft();
					case 'R' -> turnRight();
					default -> throw new InvalidCommandException("Invalid command character: '" + c + "'");
				}
				stepsProcessed++;
			} catch (OutOfBoundsException | ObstacleEncounteredException e) {
				Position blocked = extractPosition(e); 
				// Stop processing further commands if we hit an obstacle or go out of bounds
				return new ExecutionResult(
					position, 
					ExecutionResult.Status.STOPPED, 
					direction, 
					stepsProcessed, 
					blocked
				);
			}

		}
		return new ExecutionResult(
			position,
			ExecutionResult.Status.SUCCESS,
			direction, 
			stepsProcessed, 
			null
		);
	}

	private void moveBy(int dx, int dy) {
		Position target = position.translate(dx, dy);

		if (!grid.isWithinBounds(target)) {
			throw new OutOfBoundsException(target);
		}
		if (grid.hasObstacleAt(target)) {
			throw new ObstacleEncounteredException(target);
		}

		position = target;
		visited.add(target);
	}

	private Position extractPosition(RuntimeException e) {
		if (e instanceof OutOfBoundsException o) {
			return o.getPosition();
		} else if (e instanceof ObstacleEncounteredException o) {
			return o.getBlockedAt();
		}
		return null;
	}
}
