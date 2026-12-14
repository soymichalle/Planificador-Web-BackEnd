package com.planificador_web_api.planificador.dto;

import com.planificador_web_api.planificador.model.Task;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record TaskRequest(

        @NotBlank(message = "El título es obligatorio")
        String titulo,

        String descripcion,

        @NotBlank(message = "La categoría es obligatoria")
        String categoria,

        @NotNull(message = "La fecha es obligatoria")
        LocalDate fecha,

        @NotBlank(message = "El estado es obligatorio")
        String estado

) {

    public Task aEntidad() {

        Task task = new Task();

        task.setTitulo(titulo);
        task.setDescripcion(descripcion);
        task.setCategoria(categoria);
        task.setFecha(fecha);
        task.setEstado(estado);

        return task;
    }
}