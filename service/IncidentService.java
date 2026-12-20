package com.ai.mcpIncidentServer.service;


import com.ai.mcpIncidentServer.entity.Incident;
import com.ai.mcpIncidentServer.repository.IncidentRepository;
import org.springframework.stereotype.Service;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentService(
            IncidentRepository incidentRepository) {

        this.incidentRepository = incidentRepository;
    }

    public String searchIncident(String incidentId) {

        Incident incident =
                getIncident(incidentId);

        if (incident == null) {
            return "Incident "
                    + incidentId
                    + " not found";
        }

        return "Incident ID: "
                + incident.getIncidentId()
                + ", Application: "
                + incident.getApplication()
                + ", Environment: "
                + incident.getEnvironment()
                + ", Severity: "
                + incident.getSeverity()
                + ", Status: "
                + incident.getStatus()
                + ", Summary: "
                + incident.getSummary();
    }

    public String getIncidentDetails(
            String incidentId) {

        Incident incident =
                getIncident(incidentId);

        if (incident == null) {
            return "Incident "
                    + incidentId
                    + " not found";
        }

        return "Incident ID: "
                + incident.getIncidentId()
                + ", Application: "
                + incident.getApplication()
                + ", Environment: "
                + incident.getEnvironment()
                + ", Severity: "
                + incident.getSeverity()
                + ", Status: "
                + incident.getStatus()
                + ", Summary: "
                + incident.getSummary()
                + ", Root Cause: "
                + incident.getRootCause();
    }

    private Incident getIncident(
            String incidentId) {

        return incidentRepository
                .findByIncidentId(incidentId)
                .orElse(null);
    }
}


