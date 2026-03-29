package com.example.industrialmonitoring.controller;

import com.example.industrialmonitoring.dto.SensorReadingRequest;
import com.example.industrialmonitoring.dto.SensorReadingResponse;
import com.example.industrialmonitoring.service.SensorReadingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/readings")
public class SensorReadingController {

    private final SensorReadingService sensorReadingService;

    public SensorReadingController(SensorReadingService sensorReadingService) {
        this.sensorReadingService = sensorReadingService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SensorReadingResponse createReading(@Valid @RequestBody SensorReadingRequest request) {
        return sensorReadingService.createReading(request);
    }

    @GetMapping("/equipment/{equipmentId}")
    public List<SensorReadingResponse> getByEquipment(@PathVariable String equipmentId) {
        return sensorReadingService.getReadingsForEquipment(equipmentId);
    }
}
