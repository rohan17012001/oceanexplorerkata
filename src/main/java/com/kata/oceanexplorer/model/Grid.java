package com.kata.oceanexplorer.model;

import java.util.Collection;
import java.util.Objects;
import java.util.Set;

public final class Grid {

	private final int width;
	private final int height;
	private final Set<Position> obstacles;

	public Grid(int width, int height, Collection<Position> obstacles) {
		if (width <= 0 || height <= 0) {
			throw new IllegalArgumentException("Grid width and height must be positive");
		}
		this.width = width;
		this.height = height;
		this.obstacles = obstacles == null ? Set.of() : Set.copyOf(obstacles);
	}

	public int width() {
		return width;
	}

	public int height() {
		return height;
	}

	public Set<Position> obstacles() {
		return obstacles;
	}

	public boolean isWithinBounds(Position position) {
		Objects.requireNonNull(position, "position must not be null");
		return position.x() >= 0 && position.x() < width && position.y() >= 0 && position.y() < height;
	}

	public boolean hasObstacleAt(Position position) {
		Objects.requireNonNull(position, "position must not be null");
		return obstacles.contains(position);
	}
}

