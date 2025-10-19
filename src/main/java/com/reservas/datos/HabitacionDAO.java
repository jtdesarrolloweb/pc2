package com.reservas.datos;

import com.reservas.entidades.Habitacion;
import com.reservas.interfaces.CrudSimpleInterface;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de Habitacion con conexión a base de datos MySQL.
 */
public class HabitacionDAO implements CrudSimpleInterface<Habitacion> {

    public HabitacionDAO() {
    }

    @Override
    public List<Habitacion> listar(String texto) {
        List<Habitacion> lista = new ArrayList<>();
        String sql = "SELECT idHabitacion, numero, tipo, precio, estado FROM habitacion";

        // Si hay texto de búsqueda, agregamos WHERE
        if (texto != null && !texto.trim().isEmpty()) {
            sql += " WHERE numero LIKE ? OR tipo LIKE ? OR CAST(precio AS CHAR) LIKE ?";
        }

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = Conexion.getConexion();
            if (conn == null) {
                System.err.println("No se pudo establecer conexión con la base de datos.");
                return lista;
            }

            ps = conn.prepareStatement(sql);

            if (texto != null && !texto.trim().isEmpty()) {
                String like = "%" + texto.trim() + "%";
                ps.setString(1, like);
                ps.setString(2, like);
                ps.setString(3, like);
            }

            rs = ps.executeQuery();

            while (rs.next()) {
                Habitacion h = new Habitacion();
                h.setIdHabitacion(rs.getInt("idHabitacion"));
                h.setNumero(rs.getString("numero"));
                h.setTipo(rs.getString("tipo"));
                h.setPrecio(rs.getDouble("precio"));
                h.setEstado(rs.getBoolean("estado"));
                lista.add(h);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar habitaciones: " + e.getMessage());
        } finally {
            if (rs != null) try { rs.close(); } catch (SQLException e) { /* ignorar */ }
            if (ps != null) try { ps.close(); } catch (SQLException e) { /* ignorar */ }
            Conexion.cerrarConexion(conn);
        }

        return lista;
    }

    /**
     * Verifica si ya existe una habitación con el número dado.
     */
    public boolean existe(String numero) {
        if (numero == null || numero.trim().isEmpty()) return false;

        String sql = "SELECT COUNT(*) FROM habitacion WHERE numero = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = Conexion.getConexion();
            if (conn == null) return false;

            ps = conn.prepareStatement(sql);
            ps.setString(1, numero.trim());
            rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.err.println("Error al verificar existencia de habitación: " + e.getMessage());
        } finally {
            if (rs != null) try { rs.close(); } catch (SQLException e) { /* ignorar */ }
            if (ps != null) try { ps.close(); } catch (SQLException e) { /* ignorar */ }
            Conexion.cerrarConexion(conn);
        }

        return false;
    }

    @Override
    public boolean insertar(Habitacion obj) {
        if (obj == null || obj.getNumero() == null || obj.getNumero().trim().isEmpty()) {
            System.err.println("Error: Número de habitación requerido.");
            return false;
        }

        if (existe(obj.getNumero())) {
            System.err.println("Error: Ya existe una habitación con el número " + obj.getNumero());
            return false;
        }

        String sql = "INSERT INTO habitacion (numero, tipo, precio, estado) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = Conexion.getConexion();
            if (conn == null) {
                System.err.println("Error: No se pudo conectar a la base de datos.");
                return false;
            }

            ps = conn.prepareStatement(sql);
            ps.setString(1, obj.getNumero().trim());
            ps.setString(2, obj.getTipo());
            ps.setDouble(3, obj.getPrecio());
            ps.setBoolean(4, obj.isEstado());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Habitación insertada correctamente.");
                return true;
            } else {
                System.err.println("Error: No se pudo insertar la habitación.");
            }

        } catch (SQLException e) {
            System.err.println("Error al insertar habitación: " + e.getMessage());
        } finally {
            if (ps != null) try { ps.close(); } catch (SQLException e) { /* ignorar */ }
            Conexion.cerrarConexion(conn);
        }

        return false;
    }

    @Override
    public boolean actualizar(Habitacion obj) {
        if (obj == null || obj.getIdHabitacion() <= 0) {
            System.err.println("Error: ID de habitación requerido para actualizar.");
            return false;
        }

        String sql = "UPDATE habitacion SET numero = ?, tipo = ?, precio = ?, estado = ? WHERE idHabitacion = ?";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = Conexion.getConexion();
            if (conn == null) {
                System.err.println("Error: No se pudo conectar a la base de datos.");
                return false;
            }

            ps = conn.prepareStatement(sql);
            ps.setString(1, obj.getNumero());
            ps.setString(2, obj.getTipo());
            ps.setDouble(3, obj.getPrecio());
            ps.setBoolean(4, obj.isEstado());
            ps.setInt(5, obj.getIdHabitacion());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Habitación actualizada correctamente.");
                return true;
            } else {
                System.err.println("Error: No se encontró la habitación con ID " + obj.getIdHabitacion());
            }

        } catch (SQLException e) {
            System.err.println("Error al actualizar habitación: " + e.getMessage());
        } finally {
            if (ps != null) try { ps.close(); } catch (SQLException e) { /* ignorar */ }
            Conexion.cerrarConexion(conn);
        }

        return false;
    }

    @Override
    public boolean eliminar(Habitacion obj) {
        if (obj == null || obj.getIdHabitacion() <= 0) {
            System.err.println("Error: ID de habitación requerido para eliminar.");
            return false;
        }

        String sql = "DELETE FROM habitacion WHERE idHabitacion = ?";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = Conexion.getConexion();
            if (conn == null) {
                System.err.println("Error: No se pudo conectar a la base de datos.");
                return false;
            }

            ps = conn.prepareStatement(sql);
            ps.setInt(1, obj.getIdHabitacion());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Habitación eliminada correctamente.");
                return true;
            } else {
                System.err.println("Error: No se encontró la habitación con ID " + obj.getIdHabitacion());
            }

        } catch (SQLException e) {
            System.err.println("Error al eliminar habitación: " + e.getMessage());
        } finally {
            if (ps != null) try { ps.close(); } catch (SQLException e) { /* ignorar */ }
            Conexion.cerrarConexion(conn);
        }

        return false;
    }
}