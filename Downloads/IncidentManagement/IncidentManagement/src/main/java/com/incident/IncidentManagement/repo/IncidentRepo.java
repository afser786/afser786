package com.incident.IncidentManagement.repo;

import com.incident.IncidentManagement.model.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidentRepo extends JpaRepository<Incident,Integer> {
}
