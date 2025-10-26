package com.sapi_service.sapi_service.service;

import com.sapi_service.sapi_service.entity.SensorData;
import com.sapi_service.sapi_service.repository.SensorDataRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SensorDataService {
    private final SensorDataRepository repository;

    public SensorDataService(SensorDataRepository repository) {
        this.repository = repository;
    }

    public SensorData saveData(SensorData data) {
        return repository.save(data);
    }

    public SensorData getLatestData() {
        return repository.findTopByOrderByTimestampDesc();
    }

    public List<SensorData> saveAllData(List<SensorData> dataList) {
        return repository.saveAll(dataList);
    }

    public List<SensorData> getAllData() {
        return repository.findAll();
    }
}
