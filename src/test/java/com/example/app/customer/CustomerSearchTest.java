package com.example.app.customer;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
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
class CustomerSearchTest {

    @Autowired
    MockMvc mvc;

    @Test
    @DisplayName("AC-FR-002-1 searching by part of a name lists matching customers, 20 per page")
    void searchesByName() throws Exception {
        for (String name : new String[] {"Zelda Search", "Zoe Search", "Other Person"}) {
            mvc.perform(post("/api/v1/customers").contentType(MediaType.APPLICATION_JSON)
                    .content("{\"name\":\"" + name + "\",\"email\":\"" + name.replace(" ", ".").toLowerCase()
                            + "@search.test\"}")).andExpect(status().isCreated());
        }
        mvc.perform(get("/api/v1/customers").param("q", "search"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size").value(20))
                .andExpect(jsonPath("$.content.length()").value(3)); // matches names or emails ("@search.test")
        mvc.perform(get("/api/v1/customers").param("q", "zel"))
                .andExpect(jsonPath("$.content[0].name").value("Zelda Search"));
        mvc.perform(get("/api/v1/customers").param("size", "1000"))
                .andExpect(jsonPath("$.size").value(100));
    }
}
