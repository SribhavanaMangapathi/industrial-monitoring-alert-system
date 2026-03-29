package com.example.industrialmonitoring.dto;

public class DashboardSummaryResponse {

    private final long totalEquipment;
    private final long activeEquipment;
    private final long totalAlerts;
    private final long openAlerts;

    public DashboardSummaryResponse(long totalEquipment, long activeEquipment, long totalAlerts, long openAlerts) {
        this.totalEquipment = totalEquipment;
        this.activeEquipment = activeEquipment;
        this.totalAlerts = totalAlerts;
        this.openAlerts = openAlerts;
    }

    public long getTotalEquipment() {
        return totalEquipment;
    }

    public long getActiveEquipment() {
        return activeEquipment;
    }

    public long getTotalAlerts() {
        return totalAlerts;
    }

    public long getOpenAlerts() {
        return openAlerts;
    }
}
