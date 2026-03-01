package com.example.kafka_monitoring.repo;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.kafka_monitoring.entity.ResumenDiarioEntity;

public interface ResumenDiarioRepo extends JpaRepository<ResumenDiarioEntity, Long> {
    Optional<ResumenDiarioEntity> findByFechaAndIdVehiculo(LocalDate fecha, String idVehiculo);
}