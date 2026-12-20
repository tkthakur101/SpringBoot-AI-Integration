package com.ai.mcpIncidentServer.tool;

import com.ai.mcpIncidentServer.service.IncidentService;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class IncidentMcpTool {

    private final IncidentService incidentService;

    public IncidentMcpTool(
            IncidentService incidentService) {

        this.incidentService = incidentService;
    }

    @McpTool(
            name = "searchIncident",
            description = """
                    Search for an incident using an incident ID.

                    Use this tool when general incident information
                    is required, such as incident application,
                    environment, severity, status, or summary.

                    Do not use this tool when detailed root cause
                    information is specifically required.
                    """
    )
    public String searchIncident(
            @McpToolParam(
                    description = "Incident ID such as INC1001",
                    required = true
            )
            String incidentId) {

        System.out.println(
                ">>> INCIDENT MCP TOOL CALLED: searchIncident("
                        + incidentId + ")"
        );

        return incidentService.searchIncident(incidentId);
    }

    @McpTool(
            name = "getIncidentDetails",
            description = """
                    Get complete details for an incident.

                    Use this tool when detailed incident information
                    or root cause information is required.

                    This tool returns the incident summary,
                    severity, status, and root cause.
                    """
    )
    public String getIncidentDetails(
            @McpToolParam(
                    description = "Incident ID such as INC1001",
                    required = true
            )
            String incidentId) {

        System.out.println(
                ">>> INCIDENT MCP TOOL CALLED: getIncidentDetails("
                        + incidentId + ")"
        );

        return incidentService.getIncidentDetails(incidentId);
    }
}

