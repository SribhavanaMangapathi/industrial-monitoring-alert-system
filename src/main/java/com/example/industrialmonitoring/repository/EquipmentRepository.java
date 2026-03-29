package com.example.industrialmonitoring.repository;

import com.example.industrialmonitoring.domain.Equipment;
import com.example.industrialmonitoring.domain.EquipmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
    Optional<Equipment> findByEquipmentId(String equipmentId);
    boolean existsByEquipmentId(String equipmentId);
    long countByStatus(EquipmentStatus status);
}
