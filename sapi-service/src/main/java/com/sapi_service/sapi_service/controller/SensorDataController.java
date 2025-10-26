package com.sapi_service.sapi_service.controller;

import com.sapi_service.sapi_service.entity.SensorData;
import com.sapi_service.sapi_service.service.SensorDataService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sapi")
public class SensorDataController {

    private final SensorDataService service;

    public SensorDataController(SensorDataService service) {
        this.service = service;
    }

    // Single data
    @PostMapping
    public ResponseEntity<SensorData> receiveData(@RequestBody SensorData data) {
        SensorData saved = service.saveData(data);
        return ResponseEntity.ok(saved);
    }

    // Batch data
    @PostMapping("/batch")
    public ResponseEntity<List<SensorData>> receiveBatchData(@RequestBody List<SensorData> dataList) {
        List<SensorData> savedList = service.saveAllData(dataList);
        return ResponseEntity.ok(savedList);
    }

    @GetMapping("/latest")
    public ResponseEntity<SensorData> getLatestData() {
        return ResponseEntity.ok(service.getLatestData());
    }

    @GetMapping
    public List<SensorData> getAllData() {
        return service.getAllData();
    }
}

