package com.example.app.customer;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class CustomerApiTest {

    @Autowired
    MockMvc mvc;

    private org.springframework.test.web.servlet.ResultActions create(String name, String email) throws Exception {
        return mvc.perform(post("/api/v1/customers").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"" + name + "\",\"email\":\"" + email + "\"}"));
    }

    @Test
    @DisplayName("AC-FR-001-1 an authorized user creates a customer with a valid name and email")
    void createsACustomer() throws Exception {
        create("Ada", "ada@example.com").andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.email").value("ada@example.com"));
    }

    @Test
    @DisplayName("AC-FR-001-2 a duplicate email (case-insensitive) is rejected")
    void rejectsADuplicateEmail() throws Exception {
        create("Grace", "grace@example.com").andExpect(status().isCreated());
        create("Grace H", "GRACE@example.com").andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("EMAIL_ALREADY_EXISTS"));
    }

    @Test
    @DisplayName("FR-001 invalid input is rejected with 400")
    void rejectsInvalidInput() throws Exception {
        create("", "not-an-email").andExpect(status().isBadRequest());
    }
}
