package com.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa un cliente dentro del sistema de turnos.
 */
public class Cliente {
    private String id;
    private String nombre;
    private String tipoAtencion; // NORMAL o URGENTE
    private LocalDateTime fechaRegistro;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public Cliente(String id, String nombre, String tipoAtencion) {
        this.id = id;
        this.nombre = nombre;
        this.tipoAtencion = tipoAtencion;
        this.fechaRegistro = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipoAtencion() { return tipoAtencion; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }

    @Override
    public String toString() {
        return String.format("%s - %s (%s, %s)", id, nombre, tipoAtencion, fechaRegistro.format(FORMATTER));
    }
}