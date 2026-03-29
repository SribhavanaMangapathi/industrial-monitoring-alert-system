package com.example.industrialmonitoring.repository;

import com.example.industrialmonitoring.domain.Equipment;
import com.example.industrialmonitoring.domain.SensorReading;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SensorReadingRepository extends JpaRepository<SensorReading, Long> {
    @EntityGraph(attributePaths = "equipment")
    List<SensorReading> findByEquipmentOrderByRecordedAtDesc(Equipment equipment);
}
