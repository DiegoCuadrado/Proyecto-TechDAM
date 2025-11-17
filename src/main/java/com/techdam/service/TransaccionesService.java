package com.techdam.service;

import com.techdam.config.DataBaseConfig;
import com.techdam.dao.ProyectoDAO;
import com.techdam.dao.AsignacionDAO;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.util.List;

public class TransaccionesService {

    private final ProyectoDAO proyectoDAO = new ProyectoDAO();
    private final AsignacionDAO asignacionDAO = new AsignacionDAO();

    public boolean transferirPresupuesto(int proyectoOrigenId, int proyectoDestinoId, BigDecimal monto) {
        Connection conn = null;
        try {
            conn = DataBaseConfig.getConnection();
            conn.setAutoCommit(false);
            proyectoDAO.restarPresupuesto(conn, proyectoOrigenId, monto);
            proyectoDAO.sumarPresupuesto(conn, proyectoDestinoId, monto);
            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) try { conn.rollback(); } catch (SQLException ex) {}
            return false;
        } finally {
            if (conn != null) try { conn.close(); } catch (SQLException ex) {}
        }
    }

    public void asignarEmpleadosConSavepoint(int proyectoId, List<Integer> empleadoIds) {
        Connection conn = null;
        try {
            conn = DataBaseConfig.getConnection();
            conn.setAutoCommit(false);
            for (int empId : empleadoIds) {
                Savepoint sp = conn.setSavepoint("SP_" + empId);
                try {
                    asignacionDAO.crear(conn, empId, proyectoId);
                } catch (SQLException e) {
                    conn.rollback(sp);
                }
            }
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) try { conn.rollback(); } catch (SQLException ex) {}
        } finally {
            if (conn != null) try { conn.close(); } catch (SQLException ex) {}
        }
    }
}

