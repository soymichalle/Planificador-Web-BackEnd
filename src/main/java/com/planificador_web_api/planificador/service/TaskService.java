package com.planificador_web_api.planificador.service;

import com.planificador_web_api.planificador.dto.TaskRequest;
import com.planificador_web_api.planificador.exception.RecursoNoEncontradoException;
import com.planificador_web_api.planificador.model.Task;
import com.planificador_web_api.planificador.repository.TaskRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Listar todas las tareas
    public List<Task> listar() {
        return taskRepository.findAll();
    }

    // Crear una tarea
    public Task crear(TaskRequest request) {

        Task nueva = request.aEntidad();

        return taskRepository.save(nueva);
    }

    // Buscar una tarea por ID
    public Task buscarPorId(Long id) {

        return taskRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la tarea con id " + id
                ));
    }

    // Actualizar una tarea
    public Task actualizar(Long id, TaskRequest request) {

        Task encontrada = buscarPorId(id);

        encontrada.setTitulo(request.titulo());
        encontrada.setDescripcion(request.descripcion());
        encontrada.setCategoria(request.categoria());
        encontrada.setFecha(request.fecha());
        encontrada.setEstado(request.estado());

        return taskRepository.save(encontrada);
    }

    // Eliminar una tarea
    public void eliminar(Long id) {

        Task encontrada = buscarPorId(id);

        taskRepository.delete(encontrada);
    }
}