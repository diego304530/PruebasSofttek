package com.prueba.pruebaDes.controller;


import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ActuatorController {

    private final MeterRegistry registry;

    public ActuatorController(MeterRegistry registry) {
        this.registry = registry;
    }

    @GetMapping("/api/actuator/test")
    public String testMetric() {
        registry.counter("app.requests.test").increment();
        return "ok";
    }
}
