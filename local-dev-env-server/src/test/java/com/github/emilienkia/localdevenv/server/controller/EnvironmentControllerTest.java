package com.github.emilienkia.localdevenv.server.controller;

import com.github.emilienkia.localdevenv.engine.EnvironmentService;
import com.github.emilienkia.localdevenv.engine.model.EnvironmentInfo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Map;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EnvironmentController.class)
@DisplayName("EnvironmentController")
class EnvironmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EnvironmentService environmentService;

    private static final EnvironmentInfo SAMPLE = new EnvironmentInfo(
            "Linux / Java 21", "21", Map.of("HOME", "/root")
    );

    @Test
    @DisplayName("GET /api/v1/environments returns current environment as JSON")
    void getCurrent_returnsJson() throws Exception {
        when(environmentService.getCurrent()).thenReturn(SAMPLE);

        mockMvc.perform(get("/api/v1/environments"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$.name").value("Linux / Java 21"))
                .andExpect(jsonPath("$.version").value("21"));
    }

    @Test
    @DisplayName("GET /api/v1/environments/all returns list of environments")
    void listAll_returnsList() throws Exception {
        when(environmentService.listAll()).thenReturn(List.of(SAMPLE));

        mockMvc.perform(get("/api/v1/environments/all"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$[0].name").value("Linux / Java 21"))
                .andExpect(jsonPath("$").isArray());
    }
}

