package com.example.kafka_monitoring.entity;

import java.time.Instant;
import jakarta.persistence.*;

import lombok.*;

@Entity
@Table(name = "HORARIOS")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class HorarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDb;

    @Column(nullable = false, length = 50)
    private String idVehiculo;

    @Column(nullable = false)
    private Instant timestamp;

    @Column(nullable = false, length = 50)
    private String estado;

    @Column(length = 500)
    private String detalle;
}