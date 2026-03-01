package com.example.kafka_producer.service.impl;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.kafka_producer.config.KafkaProducerConfig;
import com.example.kafka_producer.dto.UbicacionVehiculoDTO;
import com.example.kafka_producer.service.KafkaProducerService;

@Service
public class KafkaProducerServiceImpl implements KafkaProducerService {

    @Autowired
    private KafkaTemplate<String, UbicacionVehiculoDTO> kafkaTemplate;

    @Override
    public void enviarNotificacion(UbicacionVehiculoDTO notificacion) {

        // Generamos ID y timestamp automáticamente
        notificacion.setId(System.nanoTime());
        notificacion.setTimestamp(Instant.now().toString());

        // Usamos idVehiculo como KEY (muy importante para particionado correcto)
        String key = notificacion.getIdVehiculo();

        kafkaTemplate.send(KafkaProducerConfig.TOPIC, key, notificacion);
    }
}