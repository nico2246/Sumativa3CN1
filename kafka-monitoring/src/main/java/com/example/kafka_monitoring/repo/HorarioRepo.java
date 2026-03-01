package com.example.kafka_monitoring.repo;

import java.time.Instant;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.kafka_monitoring.entity.HorarioEntity;

public interface HorarioRepo extends JpaRepository<HorarioEntity, Long> {
    List<HorarioEntity> findByTimestampBetween(Instant start, Instant end);
}