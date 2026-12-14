package com.planificador_web_api.planificador.dto;

import com.planificador_web_api.planificador.model.Tracker;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;

public record TrackerRequest(

        @NotBlank(message = "El título es obligatorio")
        String titulo,

        String descripcion,

        @NotBlank(message = "La categoría es obligatoria")
        String categoria,

        @NotNull(message = "La fecha de inicio es obligatoria")
        LocalDate fechaInicio,

        LocalDate fechaFin,

        @NotBlank(message = "La frecuencia es obligatoria")
        String frecuencia,

        @NotNull(message = "El intervalo es obligatorio")
        @Min(value = 1, message = "El intervalo debe ser mayor que cero")
        Integer intervalo,

        List<Integer> diasSemana,

        String diaMes

) {

    public Tracker aEntidad() {

        Tracker tracker = new Tracker();

        tracker.setTitulo(titulo.trim());
        tracker.setDescripcion(descripcion);
        tracker.setCategoria(categoria);
        tracker.setFechaInicio(fechaInicio);
        tracker.setFechaFin(fechaFin);
        tracker.setFrecuencia(frecuencia);
        tracker.setIntervalo(intervalo);

        if (diasSemana != null) {
            tracker.setDiasSemana(
                    diasSemana.stream()
                            .map(String::valueOf)
                            .collect(java.util.stream.Collectors.joining(","))
            );
        }

        tracker.setDiaMes(diaMes);

        return tracker;
    }
}