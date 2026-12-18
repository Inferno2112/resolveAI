package com.resolveai.common.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("dev")
class TestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnBackendHealth() throws Exception {
        mockMvc.perform(get("/api/v1/test/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.status").value("UP"));
    }

    @Test
    void shouldHandleResourceNotFound() throws Exception {
        mockMvc.perform(get("/api/v1/test/error"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void shouldRejectInvalidEmail() throws Exception {
        mockMvc.perform(get("/api/v1/test/validate").param("email", "invalid"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.email").value("Invalid email format"));
    }

    @Test
    void shouldAcceptValidEmail() throws Exception {
        mockMvc.perform(get("/api/v1/test/validate").param("email", "test@example.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}
