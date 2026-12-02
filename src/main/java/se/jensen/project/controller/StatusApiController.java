package se.jensen.project.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class StatusApiController {

    @GetMapping("/api/status")
    public Map<String, String> status() {
        return Map.of(
                "application", "My Java Project",
                "status", "OK"
        );
    }
}