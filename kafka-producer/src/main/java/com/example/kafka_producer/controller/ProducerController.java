package com.example.kafka_producer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.kafka_producer.dto.UbicacionVehiculoDTO;
import com.example.kafka_producer.service.KafkaProducerService;

@RestController
@RequestMapping("/ubicaciones")
public class ProducerController {

    @Autowired
    private KafkaProducerService producerService;

    @PostMapping
    public String crearUbicacion(@RequestBody UbicacionVehiculoDTO request) {

        producerService.enviarNotificacion(request);

        return "Ubicación enviada correctamente: " + request.toString();
    }
}