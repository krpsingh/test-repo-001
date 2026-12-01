package com.example.app.web;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** [MOCK LLM] Minimal API entry point created by the deterministic mock coding provider. */
@RestController
@RequestMapping("/api/v1/info")
public class ApiInfoController {

    @GetMapping
    public Map<String, String> info() {
        return Map.of("name", "app", "status", "UP");
    }
}
