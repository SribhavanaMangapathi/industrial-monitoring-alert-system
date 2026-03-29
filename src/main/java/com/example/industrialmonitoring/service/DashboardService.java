package com.example.industrialmonitoring.service;

import com.example.industrialmonitoring.domain.EquipmentStatus;
import com.example.industrialmonitoring.dto.DashboardSummaryResponse;
import com.example.industrialmonitoring.repository.EquipmentRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final EquipmentRepository equipmentRepository;
    private final AlertService alertService;

    public DashboardService(EquipmentRepository equipmentRepository, AlertService alertService) {
        this.equipmentRepository = equipmentRepository;
        this.alertService = alertService;
    }

    public DashboardSummaryResponse getSummary() {
        return new DashboardSummaryResponse(
                equipmentRepository.count(),
                equipmentRepository.countByStatus(EquipmentStatus.ACTIVE),
                alertService.countAllAlerts(),
                alertService.countOpenAlerts()
        );
    }
}
