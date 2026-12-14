package com.planificador_web_api.planificador.controller;

import com.planificador_web_api.planificador.dto.OccurrenceResponse;
import com.planificador_web_api.planificador.dto.ReprogramarOccurrenceRequest;
import com.planificador_web_api.planificador.service.OccurrenceService;

import jakarta.validation.Valid;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/occurrences")
public class OccurrenceController {

    private final OccurrenceService occurrenceService;

    public OccurrenceController(OccurrenceService occurrenceService) {
        this.occurrenceService = occurrenceService;
    }

    @GetMapping
    public List<OccurrenceResponse> listar() {
        return occurrenceService.listar()
                .stream()
                .map(OccurrenceResponse::desde)
                .toList();
    }

    @GetMapping("/tracker/{trackerId}")
    public List<OccurrenceResponse> listarPorTracker(
            @PathVariable Long trackerId) {

        return occurrenceService.listarPorTracker(trackerId)
                .stream()
                .map(OccurrenceResponse::desde)
                .toList();
    }

    @PostMapping("/tracker/{trackerId}/generar")
    public ResponseEntity<List<OccurrenceResponse>> generar(
            @PathVariable Long trackerId,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate desde,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate hasta) {

        List<OccurrenceResponse> creadas =
                occurrenceService.generar(trackerId, desde, hasta)
                        .stream()
                        .map(OccurrenceResponse::desde)
                        .toList();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(creadas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OccurrenceResponse> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                OccurrenceResponse.desde(
                        occurrenceService.buscarPorId(id)
                )
        );
    }

    @PatchMapping("/{id}/completar")
    public ResponseEntity<OccurrenceResponse> completar(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                OccurrenceResponse.desde(
                        occurrenceService.completar(id)
                )
        );
    }

    @PatchMapping("/{id}/deshacer")
    public ResponseEntity<OccurrenceResponse> deshacer(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                OccurrenceResponse.desde(
                        occurrenceService.deshacerCumplimiento(id)
                )
        );
    }

    @PatchMapping("/{id}/reprogramar")
    public ResponseEntity<OccurrenceResponse> reprogramar(
            @PathVariable Long id,
            @Valid @RequestBody ReprogramarOccurrenceRequest request) {

        return ResponseEntity.ok(
                OccurrenceResponse.desde(
                        occurrenceService.reprogramar(id, request)
                )
        );
    }

    @PatchMapping("/{id}/suspender")
    public ResponseEntity<OccurrenceResponse> suspender(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                OccurrenceResponse.desde(
                        occurrenceService.suspender(id)
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<OccurrenceResponse> eliminar(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                OccurrenceResponse.desde(
                        occurrenceService.eliminar(id)
                )
        );
    }
}