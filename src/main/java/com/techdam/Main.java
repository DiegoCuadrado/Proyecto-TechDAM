package com.techdam;

import com.techdam.dao.EmpleadoDAO;
import com.techdam.dao.ProyectoDAO;
import com.techdam.model.Empleado;
import com.techdam.model.Proyecto;
import com.techdam.service.ProcedimientosService;
import com.techdam.service.TransaccionesService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        EmpleadoDAO empleadoDAO = new EmpleadoDAO();
        ProyectoDAO proyectoDAO = new ProyectoDAO();
        ProcedimientosService procService = new ProcedimientosService();
        TransaccionesService transService = new TransaccionesService();

        System.out.println("=== TechDAM: CRUD, Procedimientos y Transacciones ===");

        // 1. Crear empleados y proyectos
        Empleado e1 = new Empleado(0,"Juan","IT",BigDecimal.valueOf(2300),true);
        empleadoDAO.crear(e1);

        Proyecto p1 = new Proyecto(0,"Nuevo Proyecto", BigDecimal.valueOf(5000), LocalDate.now(), LocalDate.now().plusMonths(6));
        proyectoDAO.crear(p1);

        // 2. Invocar procedimiento
        procService.asignarEmpleadoAProyecto(1, 1);
        int actualizados = procService.actualizarSalariosDepartamento("IT", 10);
        System.out.println("Salarios actualizados: " + actualizados);

        // 3. Transacciones
        boolean ok = transService.transferirPresupuesto(1, 2, BigDecimal.valueOf(1000));
        System.out.println("Transferencia de presupuesto: " + (ok ? "Éxito" : "Fallo"));

        // 4. Listar empleados y proyectos
        System.out.println("--- Empleados ---");
        empleadoDAO.obtenerTodos().forEach(System.out::println);

        System.out.println("--- Proyectos ---");
        proyectoDAO.obtenerTodos().forEach(System.out::println);
    }
}

