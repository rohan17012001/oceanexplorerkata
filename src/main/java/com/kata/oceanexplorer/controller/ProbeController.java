package com.kata.oceanexplorer.controller;

// import java.util.Map;

// import org.springframework.http.ResponseEntity;
// import org.springframework.stereotype.Controller;
// import org.springframework.web.bind.annotation.ControllerAdvice;
// import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kata.oceanexplorer.dto.CommandRequest;
import com.kata.oceanexplorer.dto.CreateProbeRequest;
import com.kata.oceanexplorer.dto.CreateProbeResponse;
import com.kata.oceanexplorer.dto.MoveResponse;
import com.kata.oceanexplorer.dto.SummaryResponse;
import com.kata.oceanexplorer.service.ProbeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/probes")
public class ProbeController {
    private final ProbeService probeService;

    public ProbeController(ProbeService probeService) {
        this.probeService = probeService;
    }

    @PostMapping
    public CreateProbeResponse createProbe(@Valid @RequestBody CreateProbeRequest request) {
        return probeService.createProbe(request);
    }

    @PostMapping("/{id}/commands")
    public MoveResponse moveProbe(@PathVariable String id, @Valid @RequestBody CommandRequest request) {
        return probeService.moveProbe(id, request.getCommands());
    }

    @PostMapping("/{id}/summary")
    public SummaryResponse getSummary(@PathVariable String id) {
        return probeService.getSummary(id);
    }
}
