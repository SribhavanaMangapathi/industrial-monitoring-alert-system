package com.example.industrialmonitoring.dto;

import com.example.industrialmonitoring.domain.EquipmentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EquipmentRequest {

    @NotBlank
    @Size(max = 50)
    private String equipmentId;

    @NotBlank
    @Size(max = 100)
    private String equipmentName;

    @NotBlank
    @Size(max = 100)
    private String equipmentType;

    @NotBlank
    @Size(max = 100)
    private String location;

    @NotNull
    private EquipmentStatus status;

    public String getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(String equipmentId) {
        this.equipmentId = equipmentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public String getEquipmentType() {
        return equipmentType;
    }

    public void setEquipmentType(String equipmentType) {
        this.equipmentType = equipmentType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public EquipmentStatus getStatus() {
        return status;
    }

    public void setStatus(EquipmentStatus status) {
        this.status = status;
    }
}
