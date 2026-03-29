package com.example.industrialmonitoring.controller;

import com.example.industrialmonitoring.dto.EquipmentRequest;
import com.example.industrialmonitoring.dto.EquipmentResponse;
import com.example.industrialmonitoring.dto.UpdateEquipmentStatusRequest;
import com.example.industrialmonitoring.service.EquipmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {

    private final EquipmentService equipmentService;

    public EquipmentController(EquipmentService equipmentService) {
        this.equipmentService = equipmentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipmentResponse createEquipment(@Valid @RequestBody EquipmentRequest request) {
        return equipmentService.createEquipment(request);
    }

    @GetMapping
    public List<EquipmentResponse> getAllEquipment() {
        return equipmentService.getAllEquipment();
    }

    @GetMapping("/{equipmentId}")
    public EquipmentResponse getEquipment(@PathVariable String equipmentId) {
        return equipmentService.getEquipmentByCode(equipmentId);
    }

    @PatchMapping("/{equipmentId}/status")
    public EquipmentResponse updateStatus(@PathVariable String equipmentId,
                                          @Valid @RequestBody UpdateEquipmentStatusRequest request) {
        return equipmentService.updateStatus(equipmentId, request.getStatus());
    }
}
