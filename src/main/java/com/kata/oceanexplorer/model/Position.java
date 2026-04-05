package com.kata.oceanexplorer.model;

public record Position(int x, int y) {

	public Position {
		// if (x < 0 || y < 0) {
		// throw new IllegalArgumentException("Position coordinates must be
		// non-negative");
		// }
	}

	public Position translate(int dx, int dy) {
		return new Position(x + dx, y + dy);
	}
}
