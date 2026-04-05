package com.kata.oceanexplorer.repository;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.kata.oceanexplorer.model.Probe;

@Repository
public class InMemoryProbeRepository implements ProbeRespository {

    private final Map<String, Probe> storage = new HashMap<>();

    @Override
    public void save(String probeId, Probe probe) {
        storage.put(probeId, probe);
    }

    @Override
    public Probe find(String probeId) {
        return storage.get(probeId);
    }

}
