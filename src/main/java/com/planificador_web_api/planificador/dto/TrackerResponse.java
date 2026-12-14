package com.planificador_web_api.planificador.dto;

import com.planificador_web_api.planificador.model.Tracker;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

public record TrackerResponse(
        Long id,
        String titulo,
        String descripcion,
        String categoria,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String frecuencia,
        Integer intervalo,
        List<Integer> diasSemana,
        String diaMes,
        String estado,
        LocalDateTime fechaCreacion
) {

    public static TrackerResponse desde(Tracker tracker) {

        List<Integer> dias = tracker.getDiasSemana() == null ||
                tracker.getDiasSemana().isBlank()
                ? List.of()
                : Arrays.stream(tracker.getDiasSemana().split(","))
                .map(Integer::parseInt)
                .toList();

        return new TrackerResponse(
                tracker.getId(),
                tracker.getTitulo(),
                tracker.getDescripcion(),
                tracker.getCategoria(),
                tracker.getFechaInicio(),
                tracker.getFechaFin(),
                tracker.getFrecuencia(),
                tracker.getIntervalo(),
                dias,
                tracker.getDiaMes(),
                tracker.getEstado(),
                tracker.getFechaCreacion()
        );
    }
}