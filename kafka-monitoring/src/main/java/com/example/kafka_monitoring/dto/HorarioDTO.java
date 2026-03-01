package com.example.kafka_monitoring.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class HorarioDTO {
    private Long id;
    private String idVehiculo;
    private String timestamp;
    private String estado;
    private String detalle;
}