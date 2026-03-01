package com.example.kafka_producer.scheduler;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.kafka_producer.dto.UbicacionVehiculoDTO;
import com.example.kafka_producer.service.KafkaProducerService;

@Component
public class UbicacionesScheduler {

    private final KafkaProducerService producerService;

    // Para alternar BUS-01, BUS-02, BUS-03...
    private final List<String> vehiculos = List.of("BUS-01", "BUS-02", "BUS-03");
    private final AtomicInteger idx = new AtomicInteger(0);

    // Coordenadas base (Santiago aprox) y variación pequeña para simular movimiento
    private double baseLat = -33.45;
    private double baseLon = -70.66;

    public UbicacionesScheduler(KafkaProducerService producerService) {
        this.producerService = producerService;
    }

    // Cada 20 segundos (20000 ms)
    @Scheduled(fixedRate = 20000)
    public void publicarUbicacion() {

        String idVehiculo = vehiculos.get(idx.getAndUpdate(i -> (i + 1) % vehiculos.size()));

        // Simulación: pequeña variación aleatoria
        double deltaLat = ThreadLocalRandom.current().nextDouble(-0.0010, 0.0010);
        double deltaLon = ThreadLocalRandom.current().nextDouble(-0.0010, 0.0010);

        UbicacionVehiculoDTO dto = new UbicacionVehiculoDTO();
        dto.setIdVehiculo(idVehiculo);
        dto.setLat(baseLat + deltaLat);
        dto.setLon(baseLon + deltaLon);

        // id y timestamp los completa tu KafkaProducerServiceImpl
        producerService.enviarNotificacion(dto);
    }
}