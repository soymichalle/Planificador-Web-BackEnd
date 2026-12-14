package com.planificador_web_api.planificador.repository;

import com.planificador_web_api.planificador.model.Tracker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrackerRepository extends JpaRepository<Tracker, Long> {
}