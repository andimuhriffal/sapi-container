package com.sapi_service.sapi_service.repository;

import com.sapi_service.sapi_service.entity.SensorData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorDataRepository extends JpaRepository<SensorData, Long> {
    SensorData findTopByOrderByTimestampDesc();
}
