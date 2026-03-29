package com.example.industrialmonitoring.service;

import com.example.industrialmonitoring.domain.Alert;
import com.example.industrialmonitoring.domain.AlertSeverity;
import com.example.industrialmonitoring.domain.AlertStatus;
import com.example.industrialmonitoring.domain.AlertType;
import com.example.industrialmonitoring.domain.Equipment;
import com.example.industrialmonitoring.dto.AlertResponse;
import com.example.industrialmonitoring.exception.ResourceNotFoundException;
import com.example.industrialmonitoring.repository.AlertRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AlertService {

    private final AlertRepository alertRepository;
    private final EquipmentService equipmentService;
    private final NotificationService notificationService;

    public AlertService(AlertRepository alertRepository,
                        EquipmentService equipmentService,
                        NotificationService notificationService) {
        this.alertRepository = alertRepository;
        this.equipmentService = equipmentService;
        this.notificationService = notificationService;
    }

    public Alert createThresholdAlert(Equipment equipment, String metricName, String metricValue, AlertSeverity severity) {
        Alert alert = new Alert();
        alert.setEquipment(equipment);
        alert.setAlertType(AlertType.THRESHOLD_BREACH);
        alert.setSeverity(severity);
        alert.setStatus(AlertStatus.OPEN);
        alert.setMessage(metricName + " crossed the safe limit with value " + metricValue + " for equipment " + equipment.getEquipmentId());
        alert.setTriggeredAt(LocalDateTime.now());
        Alert savedAlert = alertRepository.save(alert);
        notificationService.notifyAlertCreated(savedAlert);
        return savedAlert;
    }

    public List<AlertResponse> getAlerts(AlertStatus status) {
        List<Alert> alerts = status == null
                ? alertRepository.findAllByOrderByTriggeredAtDesc()
                : alertRepository.findByStatusOrderByTriggeredAtDesc(status);
        return alerts.stream().map(this::toResponse).toList();
    }

    public List<AlertResponse> getAlertsForEquipment(String equipmentId) {
        Equipment equipment = equipmentService.fetchEquipment(equipmentId);
        return alertRepository.findByEquipmentOrderByTriggeredAtDesc(equipment).stream()
                .map(this::toResponse)
                .toList();
    }

    public AlertResponse acknowledgeAlert(Long id) {
        Alert alert = fetchAlert(id);
        alert.setStatus(AlertStatus.ACKNOWLEDGED);
        return toResponse(alertRepository.save(alert));
    }

    public AlertResponse resolveAlert(Long id) {
        Alert alert = fetchAlert(id);
        alert.setStatus(AlertStatus.RESOLVED);
        alert.setResolvedAt(LocalDateTime.now());
        return toResponse(alertRepository.save(alert));
    }

    public long countAllAlerts() {
        return alertRepository.count();
    }

    public long countOpenAlerts() {
        return alertRepository.countByStatus(AlertStatus.OPEN);
    }

    private Alert fetchAlert(Long id) {
        return alertRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Alert not found: " + id));
    }

    private AlertResponse toResponse(Alert alert) {
        return new AlertResponse(
                alert.getId(),
                alert.getEquipment().getEquipmentId(),
                alert.getAlertType(),
                alert.getSeverity(),
                alert.getStatus(),
                alert.getMessage(),
                alert.getTriggeredAt(),
                alert.getResolvedAt()
        );
    }
}
