package com.kata.oceanexplorer.service;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.kata.oceanexplorer.dto.CreateProbeRequest;
import com.kata.oceanexplorer.dto.CreateProbeResponse;
import com.kata.oceanexplorer.dto.MoveResponse;
import com.kata.oceanexplorer.dto.SummaryResponse;
import com.kata.oceanexplorer.exception.ProbeNotFoundException;
import com.kata.oceanexplorer.model.Direction;
import com.kata.oceanexplorer.model.ExecutionResult;
import com.kata.oceanexplorer.model.Grid;
import com.kata.oceanexplorer.model.Position;
import com.kata.oceanexplorer.model.Probe;
import com.kata.oceanexplorer.repository.ProbeRespository;

@Service
public class ProbeService {
    private final ProbeRespository probeRepository;

    public ProbeService(ProbeRespository probeRepository) {
        this.probeRepository = probeRepository;
    }

    public CreateProbeResponse createProbe(CreateProbeRequest request) {
        Position start = new Position(request.getStart().getX(), request.getStart().getY());
        Set<Position> obstacles = request.getGrid().getObstacles().stream().map(
                o -> new Position(o.getX(), o.getY())).collect(Collectors.toSet());
        Grid grid = new Grid(
                request.getGrid().getWidth(),
                request.getGrid().getHeight(),
                obstacles);
        Direction direction = request.getDirection();

        Probe probe = new Probe(start, direction, grid);

        String probeId = UUID.randomUUID().toString();
        probeRepository.save(probeId, probe);
        return new CreateProbeResponse(probeId, "INITIALIZED");
    }

    public MoveResponse moveProbe(String probeId, String commands) {
        Probe probe = probeRepository.find(probeId);
        if (probe == null) {
            throw new ProbeNotFoundException(probeId);
        }
        ExecutionResult result = probe.execute(commands);
        return MoveResponse.from(result);
    }

    public SummaryResponse getSummary(String probeId) {
        Probe probe = probeRepository.find(probeId);
        if (probe == null) {
            throw new ProbeNotFoundException(probeId);
        }
        return SummaryResponse.from(probe);
    }
}
