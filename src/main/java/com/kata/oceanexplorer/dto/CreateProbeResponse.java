package com.kata.oceanexplorer.dto;

import java.io.Serializable;

public class CreateProbeResponse implements Serializable {

	private static final long serialVersionUID = 1L;

	private String probeId;
	private String status;

	public CreateProbeResponse() {
	}

	public CreateProbeResponse(String probeId, String status) {
		this.probeId = probeId;
		this.status = status;
	}

	public String getProbeId() {
		return probeId;
	}

	public void setProbeId(String probeId) {
		this.probeId = probeId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
