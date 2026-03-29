package com.example.industrialmonitoring.service;

import com.example.industrialmonitoring.domain.Equipment;
import com.example.industrialmonitoring.domain.EquipmentStatus;
import com.example.industrialmonitoring.dto.EquipmentRequest;
import com.example.industrialmonitoring.dto.EquipmentResponse;
import com.example.industrialmonitoring.exception.DuplicateResourceException;
import com.example.industrialmonitoring.exception.ResourceNotFoundException;
import com.example.industrialmonitoring.repository.EquipmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentService {

    private final EquipmentRepository equipmentRepository;

    public EquipmentService(EquipmentRepository equipmentRepository) {
        this.equipmentRepository = equipmentRepository;
    }

    public EquipmentResponse createEquipment(EquipmentRequest request) {
        if (equipmentRepository.existsByEquipmentId(request.getEquipmentId())) {
            throw new DuplicateResourceException("Equipment with id " + request.getEquipmentId() + " already exists");
        }

        Equipment equipment = new Equipment();
        equipment.setEquipmentId(request.getEquipmentId());
        equipment.setEquipmentName(request.getEquipmentName());
        equipment.setEquipmentType(request.getEquipmentType());
        equipment.setLocation(request.getLocation());
        equipment.setStatus(request.getStatus());

        return toResponse(equipmentRepository.save(equipment));
    }

    public List<EquipmentResponse> getAllEquipment() {
        return equipmentRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public EquipmentResponse getEquipmentByCode(String equipmentId) {
        return toResponse(fetchEquipment(equipmentId));
    }

    public Equipment fetchEquipment(String equipmentId) {
        return equipmentRepository.findByEquipmentId(equipmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Equipment not found: " + equipmentId));
    }

    public EquipmentResponse updateStatus(String equipmentId, EquipmentStatus status) {
        Equipment equipment = fetchEquipment(equipmentId);
        equipment.setStatus(status);
        return toResponse(equipmentRepository.save(equipment));
    }

    public EquipmentResponse toResponse(Equipment equipment) {
        return new EquipmentResponse(
                equipment.getEquipmentId(),
                equipment.getEquipmentName(),
                equipment.getEquipmentType(),
                equipment.getLocation(),
                equipment.getStatus()
        );
    }
}
