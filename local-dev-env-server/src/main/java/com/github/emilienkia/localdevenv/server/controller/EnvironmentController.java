package com.github.emilienkia.localdevenv.server.controller;

import com.github.emilienkia.localdevenv.engine.EnvironmentService;
import com.github.emilienkia.localdevenv.engine.model.EnvironmentInfo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller exposing {@link EnvironmentService} operations.
 *
 * <pre>
 * GET /api/v1/environments        → current environment
 * GET /api/v1/environments/all    → all known environments
 * </pre>
 */
@RestController
@RequestMapping("/api/v1/environments")
public class EnvironmentController {

    private final EnvironmentService environmentService;

    public EnvironmentController(EnvironmentService environmentService) {
        this.environmentService = environmentService;
    }

    @GetMapping
    public ResponseEntity<EnvironmentInfo> getCurrent() {
        return ResponseEntity.ok(environmentService.getCurrent());
    }

    @GetMapping("/all")
    public ResponseEntity<List<EnvironmentInfo>> listAll() {
        return ResponseEntity.ok(environmentService.listAll());
    }
}

