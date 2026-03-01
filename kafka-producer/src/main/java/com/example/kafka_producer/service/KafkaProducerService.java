package com.example.kafka_producer.service;

import com.example.kafka_producer.dto.UbicacionVehiculoDTO;

public interface KafkaProducerService {

	void enviarNotificacion(UbicacionVehiculoDTO notificacion);
}
