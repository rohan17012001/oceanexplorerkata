package com.kata.oceanexplorer.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.kata.oceanexplorer.model.ExecutionResult;
import com.kata.oceanexplorer.model.Position;

import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MoveResponse implements Serializable {

	private static final long serialVersionUID = 1L;

	private Coordinate finalPosition;
	private String direction;
	private String status;
	private int stepsProcessed;
	private Coordinate blockedAt;

	public static MoveResponse from(ExecutionResult result){
		MoveResponse response = new MoveResponse();
		Position pos = result.getPosition();
		response.setFinalPosition(new Coordinate(pos.x(), pos.y()));
		response.setDirection(result.getDirection().name());
		response.setStatus(result.getStatus().name());
		response.stepsProcessed = result.getStepsProcessed();
		if (result.getBlockedAt() != null) {
			Position blocked = result.getBlockedAt();
			response.setBlockedAt(new Coordinate(blocked.x(), blocked.y()));
		}
		return response;
		
	}

	public MoveResponse() {
	}

	public Coordinate getFinalPosition() {
		return finalPosition;
	}

	public void setFinalPosition(Coordinate finalPosition) {
		this.finalPosition = finalPosition;
	}

	public String getDirection() {
		return direction;
	}

	public void setDirection(String direction) {
		this.direction = direction;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getStepsProcessed() {
		return stepsProcessed;
	}

	public void setStepsProcessed(int stepsProcessed) {
		this.stepsProcessed = stepsProcessed;
	}

	public Coordinate getBlockedAt() {
		return blockedAt;
	}

	public void setBlockedAt(Coordinate blockedAt) {
		this.blockedAt = blockedAt;
	}
}
