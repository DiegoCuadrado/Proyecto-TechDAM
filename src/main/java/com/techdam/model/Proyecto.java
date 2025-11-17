package com.techdam.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Proyecto {
    private int id;
    private String nombre;
    private BigDecimal presupuesto;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    public Proyecto() {}

    public Proyecto(int id, String nombre, BigDecimal presupuesto, LocalDate fechaInicio, LocalDate fechaFin) {
        this.id = id;
        this.nombre = nombre;
        this.presupuesto = presupuesto;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    // Getters, setters, toString
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public BigDecimal getPresupuesto() { return presupuesto; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }

    @Override
    public String toString() {
        return String.format("Proyecto{id=%d, nombre='%s', presupuesto=%s}", id, nombre, presupuesto);
    }
}

