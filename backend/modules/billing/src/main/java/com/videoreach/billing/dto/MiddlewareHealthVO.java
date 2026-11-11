package com.videoreach.billing.dto;

import java.util.Map;

public class MiddlewareHealthVO {

    private String name;
    private String componentType;
    private String status; // UP, HEALTHY, DEGRADED, DOWN
    private Long latencyMs;
    private String endpoint;
    private String details;
    private Map<String, Object> metrics;

    public MiddlewareHealthVO() {
    }

    public MiddlewareHealthVO(String name, String componentType, String status, Long latencyMs, String endpoint, String details, Map<String, Object> metrics) {
        this.name = name;
        this.componentType = componentType;
        this.status = status;
        this.latencyMs = latencyMs;
        this.endpoint = endpoint;
        this.details = details;
        this.metrics = metrics;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getComponentType() {
        return componentType;
    }

    public void setComponentType(String componentType) {
        this.componentType = componentType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getLatencyMs() {
        return latencyMs;
    }

    public void setLatencyMs(Long latencyMs) {
        this.latencyMs = latencyMs;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public Map<String, Object> getMetrics() {
        return metrics;
    }

    public void setMetrics(Map<String, Object> metrics) {
        this.metrics = metrics;
    }
}
