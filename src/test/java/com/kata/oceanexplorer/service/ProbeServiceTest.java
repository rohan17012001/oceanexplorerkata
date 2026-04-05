package com.kata.oceanexplorer.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.kata.oceanexplorer.dto.CommandRequest;
import com.kata.oceanexplorer.dto.MoveResponse;
import com.kata.oceanexplorer.exception.ProbeNotFoundException;
import com.kata.oceanexplorer.model.Direction;
import com.kata.oceanexplorer.model.Grid;
import com.kata.oceanexplorer.model.Position;
import com.kata.oceanexplorer.model.Probe;
import com.kata.oceanexplorer.repository.ProbeRespository;
// import com.kata.oceanexplorer.service.ProbeService;

@ExtendWith(MockitoExtension.class)
public class ProbeServiceTest {
    @Mock
    private ProbeRespository probeRespository;
    @InjectMocks
    private ProbeService probeService;

    @Test
    void executeCommandsSuccessful(){
        Probe probe = new Probe(new Position(0, 0), Direction.NORTH, new Grid(5, 5, Set.of()));
        when(probeRespository.find("id1")).thenReturn(probe);
        CommandRequest request = new CommandRequest();
        request.setCommands("FF");
        MoveResponse response = probeService.moveProbe("id1", request.getCommands());
        assertEquals("SUCCESS", response.getStatus());
        verify(probeRespository).find("id1");
    }
    @Test
    void executeCommandsNotFound(){
            when(probeRespository.find("invalid")).thenReturn(null);
            CommandRequest request = new CommandRequest();
            request.setCommands("FF");
            assertThrows(ProbeNotFoundException.class, () -> probeService.moveProbe("invalid", request.getCommands()));
    }
}
