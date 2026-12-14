package com.planificador_web_api.planificador.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Occurrence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tracker_id", nullable = false)
    private Tracker tracker;

    private LocalDate fechaProgramada;
    private LocalDate fechaReprogramada;

    private String estado = "pendiente";

    private LocalDateTime fechaCumplimiento;
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    private String motivoSuspension;

    public Occurrence() {
    }

    public Long getId() { return id; }
    public Tracker getTracker() { return tracker; }
    public LocalDate getFechaProgramada() { return fechaProgramada; }
    public LocalDate getFechaReprogramada() { return fechaReprogramada; }
    public String getEstado() { return estado; }
    public LocalDateTime getFechaCumplimiento() { return fechaCumplimiento; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public String getMotivoSuspension() { return motivoSuspension; }

    public LocalDate getFechaEfectiva() {
        return fechaReprogramada != null
                ? fechaReprogramada
                : fechaProgramada;
    }

    public void setTracker(Tracker tracker) { this.tracker = tracker; }
    public void setFechaProgramada(LocalDate fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }
    public void setFechaReprogramada(LocalDate fechaReprogramada) {
        this.fechaReprogramada = fechaReprogramada;
    }
    public void setEstado(String estado) { this.estado = estado; }
    public void setFechaCumplimiento(LocalDateTime fechaCumplimiento) {
        this.fechaCumplimiento = fechaCumplimiento;
    }
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    public void setMotivoSuspension(String motivoSuspension) {
        this.motivoSuspension = motivoSuspension;
    }
}