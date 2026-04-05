package com.kata.oceanexplorer.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.ArrayList;
import java.util.List;

public class Grid {

	@NotNull
	@Positive
	private Integer width;

	@NotNull
	@Positive
	private Integer height;

	@NotNull
	@Valid
	private List<Coordinate> obstacles = new ArrayList<>();

	public Grid() {
	}

	public Integer getWidth() {
		return width;
	}

	public void setWidth(Integer width) {
		this.width = width;
	}

	public Integer getHeight() {
		return height;
	}

	public void setHeight(Integer height) {
		this.height = height;
	}

	public List<Coordinate> getObstacles() {
		return obstacles;
	}

	public void setObstacles(List<Coordinate> obstacles) {
		this.obstacles = obstacles;
	}
}
