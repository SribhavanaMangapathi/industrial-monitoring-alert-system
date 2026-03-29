package com.example.industrialmonitoring.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SensorReadingResponse {

    private final Long id;
    private final String equipmentId;
    private final String metricName;
    private final BigDecimal metricValue;
    private final String unit;
    private final LocalDateTime recordedAt;

    public SensorReadingResponse(Long id, String equipmentId, String metricName, BigDecimal metricValue, String unit, LocalDateTime recordedAt) {
        this.id = id;
        this.equipmentId = equipmentId;
        this.metricName = metricName;
        this.metricValue = metricValue;
        this.unit = unit;
        this.recordedAt = recordedAt;
    }

    public Long getId() {
        return id;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public String getMetricName() {
        return metricName;
    }

    public BigDecimal getMetricValue() {
        return metricValue;
    }

    public String getUnit() {
        return unit;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }
}
