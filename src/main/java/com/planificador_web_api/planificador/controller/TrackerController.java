package com.planificador_web_api.planificador.controller;

import com.planificador_web_api.planificador.dto.TrackerRequest;
import com.planificador_web_api.planificador.dto.TrackerResponse;
import com.planificador_web_api.planificador.model.Tracker;
import com.planificador_web_api.planificador.service.TrackerService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trackers")
public class TrackerController {

    private final TrackerService trackerService;

    public TrackerController(TrackerService trackerService) {
        this.trackerService = trackerService;
    }

    @GetMapping
    public List<TrackerResponse> listar() {
        return trackerService.listar()
                .stream()
                .map(TrackerResponse::desde)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrackerResponse> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                TrackerResponse.desde(trackerService.buscarPorId(id))
        );
    }

    @PostMapping
    public ResponseEntity<TrackerResponse> crear(
            @Valid @RequestBody TrackerRequest request) {

        Tracker creado = trackerService.crear(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(TrackerResponse.desde(creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrackerResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody TrackerRequest request) {

        Tracker actualizado = trackerService.actualizar(id, request);

        return ResponseEntity.ok(TrackerResponse.desde(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        trackerService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/pausar")
    public ResponseEntity<TrackerResponse> pausar(@PathVariable Long id) {
        return ResponseEntity.ok(
                TrackerResponse.desde(trackerService.pausar(id))
        );
    }

    @PatchMapping("/{id}/reactivar")
    public ResponseEntity<TrackerResponse> reactivar(@PathVariable Long id) {
        return ResponseEntity.ok(
                TrackerResponse.desde(trackerService.reactivar(id))
        );
    }

    @PatchMapping("/{id}/archivar")
    public ResponseEntity<TrackerResponse> archivar(@PathVariable Long id) {
        return ResponseEntity.ok(
                TrackerResponse.desde(trackerService.archivar(id))
        );
    }
}