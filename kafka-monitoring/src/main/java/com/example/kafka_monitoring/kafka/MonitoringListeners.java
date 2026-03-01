package com.example.kafka_monitoring.kafka;

import java.time.Instant;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.example.kafka_monitoring.dto.HorarioDTO;
import com.example.kafka_monitoring.dto.UbicacionVehiculoDTO;
import com.example.kafka_monitoring.entity.HorarioEntity;
import com.example.kafka_monitoring.entity.UbicacionEntity;
import com.example.kafka_monitoring.repo.HorarioRepo;
import com.example.kafka_monitoring.repo.UbicacionRepo;

@Component
public class MonitoringListeners {

    private final UbicacionRepo ubicacionRepo;
    private final HorarioRepo horarioRepo;

    public MonitoringListeners(UbicacionRepo ubicacionRepo, HorarioRepo horarioRepo) {
        this.ubicacionRepo = ubicacionRepo;
        this.horarioRepo = horarioRepo;
    }

    @KafkaListener(topics = "ubicaciones_vehiculos", groupId = "monitorizacion-group")
    public void onUbicacion(UbicacionVehiculoDTO dto) {
        Instant ts = parseInstantSafe(dto.getTimestamp());
        UbicacionEntity e = new UbicacionEntity(null, dto.getIdVehiculo(), dto.getLat(), dto.getLon(), ts);
        ubicacionRepo.save(e);
        System.out.println("[MONITOR] Guardada ubicacion: " + dto);
    }

    @KafkaListener(topics = "horarios", groupId = "monitorizacion-group")
    public void onHorario(HorarioDTO dto) {
        Instant ts = parseInstantSafe(dto.getTimestamp());
        HorarioEntity e = new HorarioEntity(null, dto.getIdVehiculo(), ts, dto.getEstado(), dto.getDetalle());
        horarioRepo.save(e);
        System.out.println("[MONITOR] Guardado horario: " + dto);
    }

    private Instant parseInstantSafe(String s) {
        try {
            return (s == null || s.isBlank()) ? Instant.now() : Instant.parse(s);
        } catch (Exception ex) {
            return Instant.now();
        }
    }
}