package com.planificador_web_api.planificador.controller;

import com.planificador_web_api.planificador.dto.TaskRequest;
import com.planificador_web_api.planificador.dto.TaskResponse;
import com.planificador_web_api.planificador.model.Task;
import com.planificador_web_api.planificador.service.TaskService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Listar tareas
    @GetMapping
    public List<TaskResponse> listar() {

        return taskService.listar()
                .stream()
                .map(TaskResponse::desde)
                .toList();
    }

    // Buscar tarea por ID
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> buscarPorId(
            @PathVariable Long id) {

        Task encontrada = taskService.buscarPorId(id);

        return ResponseEntity.ok(TaskResponse.desde(encontrada));
    }

    // Crear tarea
    @PostMapping
    public ResponseEntity<TaskResponse> crear(
            @Valid @RequestBody TaskRequest request) {

        Task creada = taskService.crear(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(TaskResponse.desde(creada));
    }

    // Actualizar tarea
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest request) {

        Task actualizada = taskService.actualizar(id, request);

        return ResponseEntity.ok(TaskResponse.desde(actualizada));
    }

    // Eliminar tarea
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {

        taskService.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}