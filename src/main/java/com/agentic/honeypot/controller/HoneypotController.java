package com.agentic.honeypot.controller;

import com.agentic.honeypot.model.RequestDTO;
import com.agentic.honeypot.model.ResponseDTO;
import com.agentic.honeypot.service.AnalysisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/honeypot")
public class HoneypotController {

    private final AnalysisService analysisService;

    public HoneypotController(AnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<?> analyze(@RequestBody RequestDTO req) {
        if (req.getMessage() == null || req.getMessage().isBlank()) {
            return ResponseEntity.badRequest().body(
                Map.of("status","error","message","Message required")
            );
        }
        return ResponseEntity.ok(
            new ResponseDTO("success", analysisService.analyze(req.getMessage()))
        );
    }

    @GetMapping("/health")
    public Map<String,String> health() {
        return Map.of("status","UP");
    }
}