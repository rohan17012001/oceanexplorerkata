package com.kata.oceanexplorer.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
// import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kata.oceanexplorer.controller.ProbeController;
import com.kata.oceanexplorer.dto.CommandRequest;
import com.kata.oceanexplorer.dto.MoveResponse;
import com.kata.oceanexplorer.service.ProbeService;

@WebMvcTest(controllers = ProbeController.class)
public class ProbeControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProbeService probeService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void executeCommandsSuccessful() throws Exception {
        CommandRequest request = new CommandRequest();
        request.setCommands("FF");
        MoveResponse response = new MoveResponse();
        when(probeService.moveProbe("id1", request.getCommands())).thenReturn(response);
        mockMvc.perform(post("/probes/id1/commands").contentType("application/json")
                .content(objectMapper.writeValueAsString(request))).andExpect(status().isOk());
    }
}
