package com.planificador_web_api.planificador.service;

import com.planificador_web_api.planificador.dto.TrackerRequest;
import com.planificador_web_api.planificador.exception.RecursoNoEncontradoException;
import com.planificador_web_api.planificador.model.Tracker;
import com.planificador_web_api.planificador.repository.TrackerRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrackerService {

    private final TrackerRepository trackerRepository;

    public TrackerService(TrackerRepository trackerRepository) {
        this.trackerRepository = trackerRepository;
    }

    public List<Tracker> listar() {
        return trackerRepository.findAll();
    }

    public Tracker crear(TrackerRequest request) {
        validar(request);
        return trackerRepository.save(request.aEntidad());
    }

    public Tracker buscarPorId(Long id) {
        return trackerRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el tracker con id " + id
                ));
    }

    public Tracker actualizar(Long id, TrackerRequest request) {

        validar(request);

        Tracker tracker = buscarPorId(id);
        Tracker datos = request.aEntidad();

        tracker.setTitulo(datos.getTitulo());
        tracker.setDescripcion(datos.getDescripcion());
        tracker.setCategoria(datos.getCategoria());
        tracker.setFechaInicio(datos.getFechaInicio());
        tracker.setFechaFin(datos.getFechaFin());
        tracker.setFrecuencia(datos.getFrecuencia());
        tracker.setIntervalo(datos.getIntervalo());
        tracker.setDiasSemana(datos.getDiasSemana());
        tracker.setDiaMes(datos.getDiaMes());

        return trackerRepository.save(tracker);
    }

    public void eliminar(Long id) {
        Tracker tracker = buscarPorId(id);
        trackerRepository.delete(tracker);
    }

    public Tracker pausar(Long id) {
        Tracker tracker = buscarPorId(id);

        if (!tracker.getEstado().equals("activo")) {
            throw new IllegalArgumentException(
                    "Solo se pueden pausar trackers activos"
            );
        }

        tracker.setEstado("pausado");
        return trackerRepository.save(tracker);
    }

    public Tracker reactivar(Long id) {
        Tracker tracker = buscarPorId(id);

        if (!tracker.getEstado().equals("pausado")) {
            throw new IllegalArgumentException(
                    "Solo se pueden reactivar trackers pausados"
            );
        }

        tracker.setEstado("activo");
        return trackerRepository.save(tracker);
    }

    public Tracker archivar(Long id) {
        Tracker tracker = buscarPorId(id);

        if (tracker.getEstado().equals("archivado")) {
            throw new IllegalArgumentException(
                    "El tracker ya está archivado"
            );
        }

        tracker.setEstado("archivado");
        return trackerRepository.save(tracker);
    }

    private void validar(TrackerRequest request) {

        if (!List.of("diaria", "semanal", "mensual")
                .contains(request.frecuencia())) {
            throw new IllegalArgumentException(
                    "La frecuencia debe ser diaria, semanal o mensual"
            );
        }

        if (request.fechaFin() != null &&
                !request.fechaFin().isAfter(request.fechaInicio())) {
            throw new IllegalArgumentException(
                    "La fecha de finalización debe ser posterior al inicio"
            );
        }

        if ("semanal".equals(request.frecuencia())) {

            List<Integer> dias = request.diasSemana();

            if (dias == null || dias.isEmpty() ||
                    dias.stream().anyMatch(dia -> dia == null || dia < 0 || dia > 6) ||
                    dias.stream().distinct().count() != dias.size()) {
                throw new IllegalArgumentException(
                        "Selecciona días de semana válidos y sin repetir"
                );
            }
        }

        if ("mensual".equals(request.frecuencia())) {

            String dia = request.diaMes();

            boolean valido = "ultimo".equals(dia);

            if (!valido && dia != null) {
                try {
                    int numero = Integer.parseInt(dia);
                    valido = numero >= 1 && numero <= 31;
                } catch (NumberFormatException ignored) {
                    valido = false;
                }
            }

            if (!valido) {
                throw new IllegalArgumentException(
                        "El día del mes debe estar entre 1 y 31 o ser 'ultimo'"
                );
            }
        }
    }
}