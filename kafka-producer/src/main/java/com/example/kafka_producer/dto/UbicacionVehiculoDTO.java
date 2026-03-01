package com.example.kafka_producer.dto;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class UbicacionVehiculoDTO {

    private Long id;

    // Identificador del vehículo (usaremos esto como KEY en Kafka)
    private String idVehiculo;

    // Coordenadas
    private Double lat;
    private Double lon;

    // Momento en que se generó la ubicación
    private String timestamp;

}