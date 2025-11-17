package com.techdam.dao;

import com.techdam.config.DataBaseConfig;
import com.techdam.model.Proyecto;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProyectoDAO {

    public int crear(Proyecto p) {
        String sql = "INSERT INTO proyectos (nombre, presupuesto, fecha_inicio, fecha_fin) VALUES (?, ?, ?, ?)";
        try (Connection conn = DataBaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNombre());
            ps.setBigDecimal(2, p.getPresupuesto());
            ps.setDate(3, Date.valueOf(p.getFechaInicio()));
            ps.setDate(4, Date.valueOf(p.getFechaFin()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return -1;
    }

    public List<Proyecto> obtenerTodos() {
        List<Proyecto> lista = new ArrayList<>();
        String sql = "SELECT * FROM proyectos";
        try (Connection conn = DataBaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Proyecto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getBigDecimal("presupuesto"),
                        rs.getDate("fecha_inicio").toLocalDate(),
                        rs.getDate("fecha_fin").toLocalDate()
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public Optional<Proyecto> obtenerPorId(int id) {
        String sql = "SELECT * FROM proyectos WHERE id=?";
        try (Connection conn = DataBaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Proyecto(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getBigDecimal("presupuesto"),
                            rs.getDate("fecha_inicio").toLocalDate(),
                            rs.getDate("fecha_fin").toLocalDate()
                    ));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }

    public boolean actualizar(Proyecto p) {
        String sql = "UPDATE proyectos SET nombre=?, presupuesto=?, fecha_inicio=?, fecha_fin=? WHERE id=?";
        try (Connection conn = DataBaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setBigDecimal(2, p.getPresupuesto());
            ps.setDate(3, Date.valueOf(p.getFechaInicio()));
            ps.setDate(4, Date.valueOf(p.getFechaFin()));
            ps.setInt(5, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) { ex.printStackTrace(); }
        return false;
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM proyectos WHERE id=?";
        try (Connection conn = DataBaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) { ex.printStackTrace(); }
        return false;
    }

    // Métodos para transacciones
    public void restarPresupuesto(Connection conn, int proyectoId, BigDecimal monto) throws SQLException {
        String sql = "UPDATE proyectos SET presupuesto = presupuesto - ? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBigDecimal(1, monto);
            ps.setInt(2, proyectoId);
            ps.executeUpdate();
        }
    }

    public void sumarPresupuesto(Connection conn, int proyectoId, BigDecimal monto) throws SQLException {
        String sql = "UPDATE proyectos SET presupuesto = presupuesto + ? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBigDecimal(1, monto);
            ps.setInt(2, proyectoId);
            ps.executeUpdate();
        }
    }
}

