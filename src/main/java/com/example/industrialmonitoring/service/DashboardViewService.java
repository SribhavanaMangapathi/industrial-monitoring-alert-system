package com.example.industrialmonitoring.service;

import com.example.industrialmonitoring.dto.DashboardViewData;
import org.springframework.stereotype.Service;

@Service
public class DashboardViewService {

    private final DashboardService dashboardService;
    private final EquipmentService equipmentService;
    private final AlertService alertService;

    public DashboardViewService(DashboardService dashboardService,
                                EquipmentService equipmentService,
                                AlertService alertService) {
        this.dashboardService = dashboardService;
        this.equipmentService = equipmentService;
        this.alertService = alertService;
    }

    public DashboardViewData getDashboardData() {
        return new DashboardViewData(
                dashboardService.getSummary(),
                equipmentService.getAllEquipment(),
                alertService.getAlerts(null)
        );
    }
}
