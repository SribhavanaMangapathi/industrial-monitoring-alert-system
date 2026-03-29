package com.example.industrialmonitoring.dto;

import com.example.industrialmonitoring.domain.EquipmentStatus;

public class EquipmentResponse {

    private final String equipmentId;
    private final String equipmentName;
    private final String equipmentType;
    private final String location;
    private final EquipmentStatus status;

    public EquipmentResponse(String equipmentId, String equipmentName, String equipmentType, String location, EquipmentStatus status) {
        this.equipmentId = equipmentId;
        this.equipmentName = equipmentName;
        this.equipmentType = equipmentType;
        this.location = location;
        this.status = status;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public String getEquipmentType() {
        return equipmentType;
    }

    public String getLocation() {
        return location;
    }

    public EquipmentStatus getStatus() {
        return status;
    }
}
