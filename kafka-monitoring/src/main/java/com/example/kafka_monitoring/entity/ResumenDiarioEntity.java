package com.example.kafka_monitoring.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "RESUMEN_DIARIO")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class ResumenDiarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDb;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false, length = 50)
    private String idVehiculo;

    @Lob
    @Column(nullable = false)
    private String resumen; // JSON/texto con lugares/horas
}