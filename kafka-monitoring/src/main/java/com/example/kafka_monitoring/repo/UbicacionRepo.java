package com.example.kafka_monitoring.repo;

import java.time.Instant;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.kafka_monitoring.entity.UbicacionEntity;

public interface UbicacionRepo extends JpaRepository<UbicacionEntity, Long> {
    List<UbicacionEntity> findByTimestampBetween(Instant start, Instant end);
}