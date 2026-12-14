package com.planificador_web_api.planificador.repository;

import com.planificador_web_api.planificador.model.Occurrence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface OccurrenceRepository
        extends JpaRepository<Occurrence, Long> {

    boolean existsByTrackerIdAndFechaProgramada(
            Long trackerId,
            LocalDate fechaProgramada
    );

    List<Occurrence> findByTrackerId(Long trackerId);

    List<Occurrence> findByFechaProgramadaBetween(
            LocalDate desde,
            LocalDate hasta
    );
}