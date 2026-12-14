package com.planificador_web_api.planificador.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record ReprogramarOccurrenceRequest(

        @NotNull(message = "La nueva fecha es obligatoria")
        LocalDate nuevaFecha

) {
}