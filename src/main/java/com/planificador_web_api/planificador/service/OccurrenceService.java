package com.planificador_web_api.planificador.service;

import com.planificador_web_api.planificador.dto.ReprogramarOccurrenceRequest;
import com.planificador_web_api.planificador.exception.RecursoNoEncontradoException;
import com.planificador_web_api.planificador.model.Occurrence;
import com.planificador_web_api.planificador.model.Tracker;
import com.planificador_web_api.planificador.repository.OccurrenceRepository;

import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
public class OccurrenceService {

    private final OccurrenceRepository occurrenceRepository;
    private final TrackerService trackerService;

    public OccurrenceService(
            OccurrenceRepository occurrenceRepository,
            TrackerService trackerService) {
        this.occurrenceRepository = occurrenceRepository;
        this.trackerService = trackerService;
    }

    public List<Occurrence> listar() {
        return occurrenceRepository.findAll();
    }

    public List<Occurrence> listarPorTracker(Long trackerId) {
        trackerService.buscarPorId(trackerId);
        return occurrenceRepository.findByTrackerId(trackerId);
    }

    public List<Occurrence> generar(
            Long trackerId,
            LocalDate desde,
            LocalDate hasta) {

        Tracker tracker = trackerService.buscarPorId(trackerId);

        if (!"activo".equals(tracker.getEstado())) {
            throw new IllegalArgumentException(
                    "Solo se pueden generar ocurrencias de trackers activos"
            );
        }

        if (desde == null || hasta == null || desde.isAfter(hasta)) {
            throw new IllegalArgumentException(
                    "El rango de fechas no es válido"
            );
        }

        if (tracker.getFechaInicio() == null) {
            throw new IllegalArgumentException(
                    "El tracker no tiene fecha de inicio"
            );
        }

        LocalDate inicio = desde.isAfter(tracker.getFechaInicio())
                ? desde
                : tracker.getFechaInicio();

        LocalDate fin = hasta;

        if (tracker.getFechaFin() != null &&
                tracker.getFechaFin().isBefore(fin)) {
            fin = tracker.getFechaFin();
        }

        List<Occurrence> creadas = new ArrayList<>();

        for (LocalDate fecha = inicio;
             !fecha.isAfter(fin);
             fecha = fecha.plusDays(1)) {

            if (!debeGenerar(tracker, fecha)) {
                continue;
            }

            boolean existe =
                    occurrenceRepository
                            .existsByTrackerIdAndFechaProgramada(
                                    trackerId, fecha
                            );

            if (existe) {
                continue;
            }

            Occurrence occurrence = new Occurrence();
            occurrence.setTracker(tracker);
            occurrence.setFechaProgramada(fecha);
            occurrence.setEstado("pendiente");

            creadas.add(occurrenceRepository.save(occurrence));
        }

        return creadas;
    }

    private boolean debeGenerar(Tracker tracker, LocalDate fecha) {

        LocalDate inicio = tracker.getFechaInicio();

        if (fecha.isBefore(inicio)) {
            return false;
        }

        int intervalo = tracker.getIntervalo();

        if (intervalo < 1) {
            return false;
        }

        switch (tracker.getFrecuencia()) {

            case "diaria":

                long dias = ChronoUnit.DAYS.between(inicio, fecha);

                return dias % intervalo == 0;

            case "semanal":

                LocalDate lunesInicio = inicio.with(
                        DayOfWeek.MONDAY
                );

                LocalDate lunesActual = fecha.with(
                        DayOfWeek.MONDAY
                );

                long semanas = ChronoUnit.WEEKS.between(
                        lunesInicio, lunesActual
                );

                if (semanas % intervalo != 0) {
                    return false;
                }

                if (tracker.getDiasSemana() == null ||
                        tracker.getDiasSemana().isBlank()) {
                    return fecha.getDayOfWeek() == inicio.getDayOfWeek();
                }

                int diaSemana = fecha.getDayOfWeek().getValue() % 7;

                for (String dia : tracker.getDiasSemana().split(",")) {
                    if (Integer.parseInt(dia.trim()) == diaSemana) {
                        return true;
                    }
                }

                return false;

            case "mensual":

                long meses = ChronoUnit.MONTHS.between(
                        inicio.withDayOfMonth(1),
                        fecha.withDayOfMonth(1)
                );

                if (meses % intervalo != 0) {
                    return false;
                }

                String diaConfigurado = tracker.getDiaMes();

                if ("ultimo".equals(diaConfigurado)) {
                    return fecha.getDayOfMonth() ==
                            fecha.lengthOfMonth();
                }

                int dia = diaConfigurado == null
                        ? inicio.getDayOfMonth()
                        : Integer.parseInt(diaConfigurado);

                int diaEsperado = Math.min(
                        dia,
                        fecha.lengthOfMonth()
                );

                return fecha.getDayOfMonth() == diaEsperado;

            default:
                return false;
        }
    }

    public Occurrence buscarPorId(Long id) {
        return occurrenceRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la ocurrencia con id " + id
                ));
    }

    public Occurrence completar(Long id) {

        Occurrence occurrence = buscarPorId(id);

        if (!"pendiente".equals(occurrence.getEstado())) {
            throw new IllegalArgumentException(
                    "Solo se pueden completar ocurrencias pendientes"
            );
        }

        occurrence.setEstado("completada");
        occurrence.setFechaCumplimiento(LocalDateTime.now());

        return occurrenceRepository.save(occurrence);
    }

    public Occurrence deshacerCumplimiento(Long id) {

        Occurrence occurrence = buscarPorId(id);

        if (!"completada".equals(occurrence.getEstado())) {
            throw new IllegalArgumentException(
                    "La ocurrencia no está completada"
            );
        }

        occurrence.setEstado("pendiente");
        occurrence.setFechaCumplimiento(null);

        return occurrenceRepository.save(occurrence);
    }

    public Occurrence reprogramar(
            Long id,
            ReprogramarOccurrenceRequest request) {

        Occurrence occurrence = buscarPorId(id);

        if (!"pendiente".equals(occurrence.getEstado())) {
            throw new IllegalArgumentException(
                    "Solo se pueden reprogramar ocurrencias pendientes"
            );
        }

        occurrence.setFechaReprogramada(request.nuevaFecha());

        return occurrenceRepository.save(occurrence);
    }

    public Occurrence suspender(Long id) {

        Occurrence occurrence = buscarPorId(id);

        if (!"pendiente".equals(occurrence.getEstado())) {
            throw new IllegalArgumentException(
                    "Solo se pueden suspender ocurrencias pendientes"
            );
        }

        occurrence.setEstado("suspendida");
        occurrence.setMotivoSuspension("manual");

        return occurrenceRepository.save(occurrence);
    }

    public Occurrence eliminar(Long id) {

        Occurrence occurrence = buscarPorId(id);

        occurrence.setEstado("omitida");
        occurrence.setFechaCumplimiento(null);
        occurrence.setMotivoSuspension("eliminacion_manual");

        return occurrenceRepository.save(occurrence);
    }
}