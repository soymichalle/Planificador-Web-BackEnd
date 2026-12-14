package com.planificador_web_api.planificador.repository;

import com.planificador_web_api.planificador.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
