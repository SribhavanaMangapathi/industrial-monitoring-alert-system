package com.example.industrialmonitoring.repository;

import com.example.industrialmonitoring.domain.Alert;
import com.example.industrialmonitoring.domain.AlertStatus;
import com.example.industrialmonitoring.domain.Equipment;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Long> {
    @EntityGraph(attributePaths = "equipment")
    List<Alert> findAllByOrderByTriggeredAtDesc();

    @EntityGraph(attributePaths = "equipment")
    List<Alert> findByStatusOrderByTriggeredAtDesc(AlertStatus status);

    @EntityGraph(attributePaths = "equipment")
    List<Alert> findByEquipmentOrderByTriggeredAtDesc(Equipment equipment);

    long countByStatus(AlertStatus status);
}
