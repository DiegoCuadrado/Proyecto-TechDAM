package com.techdam.model;

public class Asignacion {
    private int id;
    private int idEmpleado;
    private int idProyecto;

    public Asignacion() {}
    public Asignacion(int id, int idEmpleado, int idProyecto) {
        this.id = id;
        this.idEmpleado = idEmpleado;
        this.idProyecto = idProyecto;
    }

    public int getId() { return id; }
    public int getIdEmpleado() { return idEmpleado; }
    public int getIdProyecto() { return idProyecto; }
}

