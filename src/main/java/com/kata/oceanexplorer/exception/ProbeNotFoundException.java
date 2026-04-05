package com.kata.oceanexplorer.exception;

public class ProbeNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ProbeNotFoundException(String probeId) {
        super("Probe not found: " + probeId);
    }

}
