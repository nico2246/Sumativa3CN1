package com.example.kafka_monitoring.entity;

import java.time.Instant;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "UBICACIONES")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class UbicacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDb;

    @Column(nullable = false, length = 50)
    private String idVehiculo;

    @Column(nullable = false)
    private Double lat;

    @Column(nullable = false)
    private Double lon;

    @Column(nullable = false)
    private Instant timestamp;
}