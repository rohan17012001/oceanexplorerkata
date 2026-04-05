package com.kata.oceanexplorer.dto;

import com.kata.oceanexplorer.model.Direction;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class CreateProbeRequest {

	@NotNull
	@Valid
	private Coordinate start;

	@NotNull
	private Direction direction;

	@NotNull
	@Valid
	private Grid grid;

	public CreateProbeRequest() {
	}

	public Coordinate getStart() {
		return start;
	}

	public void setStart(Coordinate start) {
		this.start = start;
	}

	public Direction getDirection() {
		return direction;
	}

	public void setDirection(Direction direction) {
		this.direction = direction;
	}

	public Grid getGrid() {
		return grid;
	}

	public void setGrid(Grid grid) {
		this.grid = grid;
	}
}
