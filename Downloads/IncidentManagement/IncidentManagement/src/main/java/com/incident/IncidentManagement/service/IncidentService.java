package com.incident.IncidentManagement.service;

import com.incident.IncidentManagement.model.Incident;
import com.incident.IncidentManagement.repo.IncidentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IncidentService {
    private final IncidentRepo repo;

    public List<Incident> getAll() {
        return repo.findAll();
    }

    public Incident create(Incident incident) {
        return repo.save(incident);
    }
}
