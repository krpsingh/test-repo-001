package com.example.app.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ApiInfoControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    @DisplayName("T1 the API reports that it is up")
    void infoIsUp() throws Exception {
        mvc.perform(get("/api/v1/info")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("UP"));
    }
}
