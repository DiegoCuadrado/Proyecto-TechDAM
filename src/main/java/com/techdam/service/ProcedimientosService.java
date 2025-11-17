package com.techdam.service;

import com.techdam.config.DataBaseConfig;
import com.techdam.config.DataBaseConfig;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class ProcedimientosService {

    public int actualizarSalariosDepartamento(String departamento, double porcentaje) {
        try (Connection conn = DataBaseConfig.getConnection();
             CallableStatement cstmt = conn.prepareCall("{call actualizar_salario_departamento(?, ?, ?)}")) {
            cstmt.setString(1, departamento);
            cstmt.setBigDecimal(2, BigDecimal.valueOf(porcentaje));
            cstmt.registerOutParameter(3, Types.INTEGER);
            cstmt.execute();
            return cstmt.getInt(3);
        } catch (SQLException e) { e.printStackTrace(); return -1; }
    }

    public void asignarEmpleadoAProyecto(int empleadoId, int proyectoId) {
        try (Connection conn = DataBaseConfig.getConnection();
             CallableStatement cstmt = conn.prepareCall("{call asignar_empleado_a_proyecto(?, ?)}")) {
            cstmt.setInt(1, empleadoId);
            cstmt.setInt(2, proyectoId);
            cstmt.execute();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}

