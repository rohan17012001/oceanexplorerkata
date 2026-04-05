package com.kata.oceanexplorer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CommandRequest {

	@NotBlank(message = "commands must not be null or empty")
	// @Pattern(regexp = "^[FBLR]+$", message = "commands may only contain F, B, L, and R")
	private String commands;

	public CommandRequest() {
	}

	public String getCommands() {
		return commands;
	}

	public void setCommands(String commands) {
		this.commands = commands;
	}
}
