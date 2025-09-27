package com.incident.IncidentManagement.controller;

import com.incident.IncidentManagement.model.Incident;
import com.incident.IncidentManagement.service.IncidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
public class IncidentController {

    private final IncidentService service;

    @GetMapping
    public List<Incident> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Incident create(@RequestBody Incident incident) {
        return service.create(incident);
    }
}
