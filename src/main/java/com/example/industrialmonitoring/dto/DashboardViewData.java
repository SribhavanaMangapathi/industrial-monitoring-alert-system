package com.example.industrialmonitoring.dto;

import java.util.List;

public class DashboardViewData {

    private final DashboardSummaryResponse summary;
    private final List<EquipmentResponse> equipment;
    private final List<AlertResponse> alerts;

    public DashboardViewData(DashboardSummaryResponse summary, List<EquipmentResponse> equipment, List<AlertResponse> alerts) {
        this.summary = summary;
        this.equipment = equipment;
        this.alerts = alerts;
    }

    public DashboardSummaryResponse getSummary() {
        return summary;
    }

    public List<EquipmentResponse> getEquipment() {
        return equipment;
    }

    public List<AlertResponse> getAlerts() {
        return alerts;
    }
}
