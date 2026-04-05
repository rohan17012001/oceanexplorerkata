package com.kata.oceanexplorer.repository;

import com.kata.oceanexplorer.model.Probe;

public interface ProbeRespository {
    void save(String probeId, Probe probe);

    Probe find(String probeId);
}
