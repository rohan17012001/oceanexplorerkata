package com.kata.oceanexplorer.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;

import org.junit.jupiter.api.Test;

public class ProbeTest {
    @Test
    void moveForwardCorrectly() {
        Grid grid = new Grid(10, 10, Set.of());
        Probe probe = new Probe(new Position(0, 0), Direction.NORTH, grid);
        ExecutionResult result = probe.execute("FF");
        assertEquals(0, result.getPosition().x());
        assertEquals(2, result.getPosition().y());
        assertEquals(ExecutionResult.Status.SUCCESS, result.getStatus());
        assertEquals(2, result.getStepsProcessed());
    }
}
