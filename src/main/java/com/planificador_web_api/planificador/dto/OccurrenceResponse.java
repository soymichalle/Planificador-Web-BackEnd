package com.planificador_web_api.planificador.dto;

import com.planificador_web_api.planificador.model.Occurrence;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record OccurrenceResponse(
        Long id,
        Long trackerId,
        LocalDate fechaProgramada,
        LocalDate fechaReprogramada,
        LocalDate fechaEfectiva,
        String estado,
        LocalDateTime fechaCumplimiento,
        LocalDateTime fechaCreacion,
        String motivoSuspension
) {

    public static OccurrenceResponse desde(Occurrence occurrence) {

        return new OccurrenceResponse(
                occurrence.getId(),
                occurrence.getTracker().getId(),
                occurrence.getFechaProgramada(),
                occurrence.getFechaReprogramada(),
                occurrence.getFechaEfectiva(),
                occurrence.getEstado(),
                occurrence.getFechaCumplimiento(),
                occurrence.getFechaCreacion(),
                occurrence.getMotivoSuspension()
        );
    }
}