package com.kata.oceanexplorer.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.kata.oceanexplorer.model.Direction;
import com.kata.oceanexplorer.model.Position;
import com.kata.oceanexplorer.model.Probe;

public class SummaryResponse implements Serializable {

	private static final long serialVersionUID = 1L;

	private Coordinate finalPosition;
	private Direction direction;
	private List<Coordinate> visited = new ArrayList<>();

	// public SummaryResponse() {
	// }

	public static SummaryResponse from(Probe probe){
		SummaryResponse response = new SummaryResponse();
		Position pos = probe.getPosition();
		response.finalPosition = new Coordinate(pos.x(), pos.y());
		response.direction = probe.getDirection();
		response.visited = probe.getVisitedPositions().stream().map(
			p -> new Coordinate(p.x(), p.y())
		).collect(Collectors.toList());
		return response;
	}

	public Coordinate getFinalPosition() {
		return finalPosition;
	}

	public void setFinalPosition(Coordinate finalPosition) {
		this.finalPosition = finalPosition;
	}

	public Direction getDirection() {
		return direction;
	}

	public void setDirection(Direction direction) {
		this.direction = direction;
	}

	public List<Coordinate> getVisited() {
		return visited;
	}

	public void setVisited(List<Coordinate> visited) {
		this.visited = visited;
	}
}
