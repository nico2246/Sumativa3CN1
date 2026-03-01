package com.example.kafka_consumer.service.impl;

import java.time.Instant;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

import com.example.kafka_consumer.config.KafkaConsumerConfig;
import com.example.kafka_consumer.config.KafkaProducerConfig;
import com.example.kafka_consumer.dto.HorarioDTO;
import com.example.kafka_consumer.dto.NotificacionDTO;
import com.example.kafka_consumer.service.KafkaConsumerService;

@Service
public class KafkaConsumerServiceImpl implements KafkaConsumerService {

    private final KafkaTemplate<String, HorarioDTO> kafkaTemplate;

    public KafkaConsumerServiceImpl(KafkaTemplate<String, HorarioDTO> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    @KafkaListener(
            id = "ubicacionesListener",
            topics = KafkaConsumerConfig.TOPIC_UBICACIONES,
            groupId = KafkaConsumerConfig.CONSUMER_GROUP_ID
    )
    public void consumirNotificacion(NotificacionDTO ubicacion, Acknowledgment ack) {

        try {
            System.out.println("[PROCESSING] Ubicación consumida: " + ubicacion);

            // Lógica simple (opción 1): generar evento de horarios por cada ubicación
            HorarioDTO horario = new HorarioDTO();
            horario.setId(System.nanoTime());
            horario.setIdVehiculo(ubicacion.getIdVehiculo());
            horario.setTimestamp(Instant.now().toString());
            horario.setEstado("ACTUALIZACION_HORARIO");
            horario.setDetalle("Generado desde ubicación lat=" + ubicacion.getLat() + ", lon=" + ubicacion.getLon());

            // Publicar en topic "horarios"
            kafkaTemplate.send(KafkaProducerConfig.TOPIC_HORARIOS, horario.getIdVehiculo(), horario);

            // Confirmar consumo
            ack.acknowledge();

            System.out.println("[PROCESSING] Publicado en horarios y ACK OK: " + horario);

        } catch (Exception e) {
            System.out.println("[PROCESSING] ERROR procesando mensaje");
            e.printStackTrace();
            // Si no haces ack, el mensaje quedará pendiente y puede reintentarse según config.
        }
    }
}