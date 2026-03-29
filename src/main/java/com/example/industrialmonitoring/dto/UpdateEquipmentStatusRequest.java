package com.example.industrialmonitoring.dto;

import com.example.industrialmonitoring.domain.EquipmentStatus;
import jakarta.validation.constraints.NotNull;

public class UpdateEquipmentStatusRequest {

    @NotNull
    private EquipmentStatus status;

    public EquipmentStatus getStatus() {
        return status;
    }

    public void setStatus(EquipmentStatus status) {
        this.status = status;
    }
}
