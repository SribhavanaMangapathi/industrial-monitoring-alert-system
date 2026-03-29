package com.example.industrialmonitoring.dto;

import com.example.industrialmonitoring.domain.AlertSeverity;
import com.example.industrialmonitoring.domain.AlertStatus;
import com.example.industrialmonitoring.domain.AlertType;

import java.time.LocalDateTime;

public class AlertResponse {

    private final Long id;
    private final String equipmentId;
    private final AlertType alertType;
    private final AlertSeverity severity;
    private final AlertStatus status;
    private final String message;
    private final LocalDateTime triggeredAt;
    private final LocalDateTime resolvedAt;

    public AlertResponse(Long id, String equipmentId, AlertType alertType, AlertSeverity severity, AlertStatus status,
                         String message, LocalDateTime triggeredAt, LocalDateTime resolvedAt) {
        this.id = id;
        this.equipmentId = equipmentId;
        this.alertType = alertType;
        this.severity = severity;
        this.status = status;
        this.message = message;
        this.triggeredAt = triggeredAt;
        this.resolvedAt = resolvedAt;
    }

    public Long getId() {
        return id;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public AlertType getAlertType() {
        return alertType;
    }

    public AlertSeverity getSeverity() {
        return severity;
    }

    public AlertStatus getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTriggeredAt() {
        return triggeredAt;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }
}
