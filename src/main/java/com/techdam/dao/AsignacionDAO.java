package com.techdam.dao;

import com.techdam.config.DataBaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AsignacionDAO {

    public void crear(Connection conn, int idEmpleado, int idProyecto) throws SQLException {
        String sql = "INSERT INTO asignaciones (id_empleado, id_proyecto) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEmpleado);
            ps.setInt(2, idProyecto);
            ps.executeUpdate();
        }
    }
}

