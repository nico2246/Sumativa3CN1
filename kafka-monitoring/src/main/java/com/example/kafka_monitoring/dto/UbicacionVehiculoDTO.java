package com.example.kafka_monitoring.dto;

import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UbicacionVehiculoDTO {
    private Long id;
    private String idVehiculo;
    private Double lat;
    private Double lon;
    private String timestamp;
    
}
