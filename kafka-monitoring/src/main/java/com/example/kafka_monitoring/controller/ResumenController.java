package com.example.kafka_monitoring.controller;

import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.*;

import com.example.kafka_monitoring.repo.ResumenDiarioRepo;
import com.example.kafka_monitoring.repo.UbicacionRepo;

import com.example.kafka_monitoring.entity.ResumenDiarioEntity;
import com.example.kafka_monitoring.entity.UbicacionEntity;

@RestController
@RequestMapping("/resumen")
public class ResumenController {

    private final UbicacionRepo ubicacionRepo;
    private final ResumenDiarioRepo resumenRepo;

    public ResumenController(UbicacionRepo ubicacionRepo, ResumenDiarioRepo resumenRepo) {
        this.ubicacionRepo = ubicacionRepo;
        this.resumenRepo = resumenRepo;
    }

    @PostMapping
    public String generar(@RequestParam("fecha") String fechaIso) {

        LocalDate fecha = LocalDate.parse(fechaIso);
        Instant start = fecha.atStartOfDay(ZoneOffset.UTC).toInstant();
        Instant end = fecha.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant();

        List<UbicacionEntity> ubicaciones = ubicacionRepo.findByTimestampBetween(start, end);

        // Agrupar por vehículo
        Map<String, List<UbicacionEntity>> porVehiculo = ubicaciones.stream()
                .filter(u -> u.getIdVehiculo() != null)
                .collect(Collectors.groupingBy(UbicacionEntity::getIdVehiculo));

        int guardados = 0;

        for (var entry : porVehiculo.entrySet()) {
            String idVehiculo = entry.getKey();
            List<UbicacionEntity> list = entry.getValue();

            // “Lugares visitados” simple: redondear coords para agrupar
            Map<String, Instant> primeraLlegadaPorLugar = new LinkedHashMap<>();

            list.stream()
                .sorted(Comparator.comparing(UbicacionEntity::getTimestamp))
                .forEach(u -> {
                    String lugar = round(u.getLat()) + "," + round(u.getLon());
                    primeraLlegadaPorLugar.putIfAbsent(lugar, u.getTimestamp());
                });

            // Crear resumen en texto/JSON simple
            StringBuilder sb = new StringBuilder();
            sb.append("{\"vehiculo\":\"").append(idVehiculo).append("\",");
            sb.append("\"fecha\":\"").append(fecha).append("\",");
            sb.append("\"lugares\":[");
            boolean first = true;
            for (var l : primeraLlegadaPorLugar.entrySet()) {
                if (!first) sb.append(",");
                first = false;
                sb.append("{\"lugar\":\"").append(l.getKey()).append("\",");
                sb.append("\"llegada\":\"").append(l.getValue()).append("\"}");
            }
            sb.append("]}");

            ResumenDiarioEntity resumen = resumenRepo
                    .findByFechaAndIdVehiculo(fecha, idVehiculo)
                    .orElseGet(() -> new ResumenDiarioEntity(null, fecha, idVehiculo, sb.toString()));

            resumen.setResumen(sb.toString());
            resumenRepo.save(resumen);
            guardados++;
        }

        return "Resumen generado para " + fecha + " | vehiculos=" + guardados;
    }

    private String round(Double v) {
        if (v == null) return "0.0000";
        return String.format(Locale.US, "%.4f", v);
    }
}