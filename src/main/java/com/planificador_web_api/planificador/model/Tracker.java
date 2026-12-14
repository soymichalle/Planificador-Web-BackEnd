package com.planificador_web_api.planificador.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Tracker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descripcion;
    private String categoria;

    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    private String frecuencia;
    private Integer intervalo;

    // Días separados por comas: 1,3,5
    private String diasSemana;

    // Puede ser un número o "ultimo"
    private String diaMes;

    private String estado = "activo";

    private LocalDateTime fechaCreacion = LocalDateTime.now();

    public Tracker() {
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public String getCategoria() { return categoria; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public String getFrecuencia() { return frecuencia; }
    public Integer getIntervalo() { return intervalo; }
    public String getDiasSemana() { return diasSemana; }
    public String getDiaMes() { return diaMes; }
    public String getEstado() { return estado; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
    public void setFrecuencia(String frecuencia) { this.frecuencia = frecuencia; }
    public void setIntervalo(Integer intervalo) { this.intervalo = intervalo; }
    public void setDiasSemana(String diasSemana) { this.diasSemana = diasSemana; }
    public void setDiaMes(String diaMes) { this.diaMes = diaMes; }
    public void setEstado(String estado) { this.estado = estado; }
}