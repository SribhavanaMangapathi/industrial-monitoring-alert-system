package com.example.industrialmonitoring.controller;

import com.example.industrialmonitoring.domain.AlertStatus;
import com.example.industrialmonitoring.dto.AlertResponse;
import com.example.industrialmonitoring.service.AlertService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @GetMapping
    public List<AlertResponse> getAlerts(@RequestParam(required = false) AlertStatus status) {
        return alertService.getAlerts(status);
    }

    @GetMapping("/equipment/{equipmentId}")
    public List<AlertResponse> getAlertsForEquipment(@PathVariable String equipmentId) {
        return alertService.getAlertsForEquipment(equipmentId);
    }

    @PatchMapping("/{id}/acknowledge")
    public AlertResponse acknowledge(@PathVariable Long id) {
        return alertService.acknowledgeAlert(id);
    }

    @PatchMapping("/{id}/resolve")
    public AlertResponse resolve(@PathVariable Long id) {
        return alertService.resolveAlert(id);
    }
}
