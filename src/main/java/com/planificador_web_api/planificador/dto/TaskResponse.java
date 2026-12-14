package com.planificador_web_api.planificador.dto;

import com.planificador_web_api.planificador.model.Task;

import java.time.LocalDate;

public record TaskResponse(
        Long id,
        String titulo,
        String descripcion,
        String categoria,
        LocalDate fecha,
        String estado
) {

    public static TaskResponse desde(Task task) {

        return new TaskResponse(
                task.getId(),
                task.getTitulo(),
                task.getDescripcion(),
                task.getCategoria(),
                task.getFecha(),
                task.getEstado()
        );
    }
}