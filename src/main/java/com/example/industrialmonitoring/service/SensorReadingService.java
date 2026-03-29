package com.example.industrialmonitoring.service;

import com.example.industrialmonitoring.domain.AlertSeverity;
import com.example.industrialmonitoring.domain.Equipment;
import com.example.industrialmonitoring.domain.SensorReading;
import com.example.industrialmonitoring.dto.SensorReadingRequest;
import com.example.industrialmonitoring.dto.SensorReadingResponse;
import com.example.industrialmonitoring.repository.SensorReadingRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class SensorReadingService {

    private static final Map<String, BigDecimal> THRESHOLDS = Map.of(
            "temperature", new BigDecimal("100"),
            "pressure", new BigDecimal("80"),
            "vibration", new BigDecimal("60"),
            "humidity", new BigDecimal("75")
    );

    private final SensorReadingRepository sensorReadingRepository;
    private final EquipmentService equipmentService;
    private final AlertService alertService;

    public SensorReadingService(SensorReadingRepository sensorReadingRepository,
                                EquipmentService equipmentService,
                                AlertService alertService) {
        this.sensorReadingRepository = sensorReadingRepository;
        this.equipmentService = equipmentService;
        this.alertService = alertService;
    }

    public SensorReadingResponse createReading(SensorReadingRequest request) {
        Equipment equipment = equipmentService.fetchEquipment(request.getEquipmentId());

        SensorReading reading = new SensorReading();
        reading.setEquipment(equipment);
        reading.setMetricName(request.getMetricName());
        reading.setMetricValue(request.getMetricValue());
        reading.setUnit(request.getUnit());
        reading.setRecordedAt(request.getRecordedAt() == null ? LocalDateTime.now() : request.getRecordedAt());

        SensorReading saved = sensorReadingRepository.save(reading);
        createAlertIfNeeded(equipment, request.getMetricName(), request.getMetricValue());
        return toResponse(saved);
    }

    public List<SensorReadingResponse> getReadingsForEquipment(String equipmentId) {
        Equipment equipment = equipmentService.fetchEquipment(equipmentId);
        return sensorReadingRepository.findByEquipmentOrderByRecordedAtDesc(equipment).stream()
                .map(this::toResponse)
                .toList();
    }

    private void createAlertIfNeeded(Equipment equipment, String metricName, BigDecimal metricValue) {
        BigDecimal threshold = THRESHOLDS.get(metricName.toLowerCase(Locale.ROOT));
        if (threshold == null || metricValue.compareTo(threshold) <= 0) {
            return;
        }

        AlertSeverity severity = determineSeverity(metricValue, threshold);
        alertService.createThresholdAlert(equipment, metricName, metricValue.toPlainString(), severity);
    }

    private AlertSeverity determineSeverity(BigDecimal value, BigDecimal threshold) {
        BigDecimal highTrigger = threshold.multiply(new BigDecimal("1.10"));
        BigDecimal criticalTrigger = threshold.multiply(new BigDecimal("1.25"));

        if (value.compareTo(criticalTrigger) >= 0) {
            return AlertSeverity.CRITICAL;
        }
        if (value.compareTo(highTrigger) >= 0) {
            return AlertSeverity.HIGH;
        }
        return AlertSeverity.MEDIUM;
    }

    private SensorReadingResponse toResponse(SensorReading reading) {
        return new SensorReadingResponse(
                reading.getId(),
                reading.getEquipment().getEquipmentId(),
                reading.getMetricName(),
                reading.getMetricValue(),
                reading.getUnit(),
                reading.getRecordedAt()
        );
    }
}
