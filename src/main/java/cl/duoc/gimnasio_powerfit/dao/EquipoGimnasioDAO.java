package cl.duoc.gimnasio_powerfit.dao;

import cl.duoc.gimnasio_powerfit.model.*;
import cl.duoc.gimnasio_powerfit.utils.Conexion;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EquipoGimnasioDAO {

    public List<EncargadoMantenimiento> listarEncargados() throws SQLException {
        List<EncargadoMantenimiento> lista = new ArrayList<>();
        String sql = "SELECT rut, nombre_completo, telefono, correo_electronico FROM encargado_mantenimiento ORDER BY nombre_completo";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new EncargadoMantenimiento(
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono"),
                        rs.getString("correo_electronico")
                ));
            }
        }
        return lista;
    }

    public void insertarEncargado(EncargadoMantenimiento enc) throws SQLException {
        String sql = "INSERT INTO encargado_mantenimiento (rut, nombre_completo, telefono, correo_electronico) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, enc.getRut());
            ps.setString(2, enc.getNombreCompleto());
            ps.setString(3, enc.getTelefono());
            ps.setString(4, enc.getCorreoElectronico());
            ps.executeUpdate();
        }
    }

    public List<EquipoGimnasio> listarTodos() throws SQLException {
        List<EquipoGimnasio> lista = new ArrayList<>();
        String sql = "SELECT e.*, enc.nombre_completo, enc.telefono, enc.correo_electronico " +
                "FROM equipo_gimnasio e " +
                "INNER JOIN encargado_mantenimiento enc ON e.rut_encargado = enc.rut " +
                "ORDER BY e.codigo_equipo";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                EncargadoMantenimiento encargado = new EncargadoMantenimiento(
                        rs.getString("rut_encargado"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono"),
                        rs.getString("correo_electronico")
                );

                String codigo = rs.getString("codigo_equipo");
                String categoria = rs.getString("tipo_categoria");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                LocalDate fecha = rs.getDate("fecha_adquisicion").toLocalDate();
                double pesoEquipo = rs.getDouble("peso_equipo");
                String estado = rs.getString("estado");

                if ("Cardiovascular".equalsIgnoreCase(categoria)) {
                    lista.add(new Cardiovascular(
                            codigo, marca, modelo, fecha, pesoEquipo, estado, encargado,
                            rs.getDouble("velocidad_maxima"),
                            rs.getString("tipo_cardio")
                    ));
                } else if ("Musculación".equalsIgnoreCase(categoria)) {
                    lista.add(new Musculacion(
                            codigo, marca, modelo, fecha, pesoEquipo, estado, encargado,
                            rs.getDouble("peso_maximo_soportado"),
                            rs.getString("tipo_resistencia")
                    ));
                } else if ("Pesas libres".equalsIgnoreCase(categoria)) {
                    lista.add(new PesaLibre(
                            codigo, marca, modelo, fecha, pesoEquipo, estado, encargado,
                            rs.getDouble("peso_pesa"),
                            rs.getString("tipo_pesa")
                    ));
                }
            }
        }
        return lista;
    }

    public boolean existeCodigo(String codigoEquipo) throws SQLException {
        String sql = "SELECT COUNT(*) FROM equipo_gimnasio WHERE codigo_equipo = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigoEquipo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public int contarPorCategoria(String tipoCategoria) throws SQLException {
        String sql = "SELECT COUNT(*) FROM equipo_gimnasio WHERE tipo_categoria = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tipoCategoria);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public void insertar(EquipoGimnasio eq) throws SQLException {
        String sql = "INSERT INTO equipo_gimnasio (" +
                "codigo_equipo, tipo_categoria, marca, modelo, fecha_adquisicion, peso_equipo, estado, rut_encargado, " +
                "velocidad_maxima, tipo_cardio, peso_maximo_soportado, tipo_resistencia, peso_pesa, tipo_pesa" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, eq.getCodigoEquipo());
            ps.setString(2, eq.getTipoCategoria());
            ps.setString(3, eq.getMarca());
            ps.setString(4, eq.getModelo());
            ps.setDate(5, Date.valueOf(eq.getFechaAdquisicion()));
            ps.setDouble(6, eq.getPesoEquipo());
            ps.setString(7, eq.getEstado());
            ps.setString(8, eq.getEncargado().getRut());

            if (eq instanceof Cardiovascular) {
                Cardiovascular c = (Cardiovascular) eq;
                ps.setDouble(9, c.getVelocidadMaxima());
                ps.setString(10, c.getTipoCardio());
                ps.setNull(11, Types.DOUBLE);
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.DOUBLE);
                ps.setNull(14, Types.VARCHAR);
            } else if (eq instanceof Musculacion) {
                Musculacion m = (Musculacion) eq;
                ps.setNull(9, Types.DOUBLE);
                ps.setNull(10, Types.VARCHAR);
                ps.setDouble(11, m.getPesoMaximoSoportado());
                ps.setString(12, m.getTipoResistencia());
                ps.setNull(13, Types.DOUBLE);
                ps.setNull(14, Types.VARCHAR);
            } else if (eq instanceof PesaLibre) {
                PesaLibre p = (PesaLibre) eq;
                ps.setNull(9, Types.DOUBLE);
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.DOUBLE);
                ps.setNull(12, Types.VARCHAR);
                ps.setDouble(13, p.getPesoPesa());
                ps.setString(14, p.getTipoPesa());
            }
            ps.executeUpdate();
        }
    }

    public void actualizarEstado(String codigoEquipo, String nuevoEstado) throws SQLException {
        String sql = "UPDATE equipo_gimnasio SET estado = ? WHERE codigo_equipo = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setString(2, codigoEquipo);
            ps.executeUpdate();
        }
    }

    public void actualizarEquipo(EquipoGimnasio eq) throws SQLException {
        String sql = "UPDATE equipo_gimnasio SET " +
                "marca = ?, modelo = ?, fecha_adquisicion = ?, peso_equipo = ?, estado = ?, rut_encargado = ?, " +
                "velocidad_maxima = ?, tipo_cardio = ?, peso_maximo_soportado = ?, tipo_resistencia = ?, peso_pesa = ?, tipo_pesa = ? " +
                "WHERE codigo_equipo = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, eq.getMarca());
            ps.setString(2, eq.getModelo());
            ps.setDate(3, Date.valueOf(eq.getFechaAdquisicion()));
            ps.setDouble(4, eq.getPesoEquipo());
            ps.setString(5, eq.getEstado());
            ps.setString(6, eq.getEncargado().getRut());

            if (eq instanceof Cardiovascular) {
                Cardiovascular c = (Cardiovascular) eq;
                ps.setDouble(7, c.getVelocidadMaxima());
                ps.setString(8, c.getTipoCardio());
                ps.setNull(9, Types.DOUBLE);
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.DOUBLE);
                ps.setNull(12, Types.VARCHAR);
            } else if (eq instanceof Musculacion) {
                Musculacion m = (Musculacion) eq;
                ps.setNull(7, Types.DOUBLE);
                ps.setNull(8, Types.VARCHAR);
                ps.setDouble(9, m.getPesoMaximoSoportado());
                ps.setString(10, m.getTipoResistencia());
                ps.setNull(11, Types.DOUBLE);
                ps.setNull(12, Types.VARCHAR);
            } else if (eq instanceof PesaLibre) {
                PesaLibre p = (PesaLibre) eq;
                ps.setNull(7, Types.DOUBLE);
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.DOUBLE);
                ps.setNull(10, Types.VARCHAR);
                ps.setDouble(11, p.getPesoPesa());
                ps.setString(12, p.getTipoPesa());
            }
            ps.setString(13, eq.getCodigoEquipo());
            ps.executeUpdate();
        }
    }

    public void eliminar(String codigoEquipo) throws SQLException {
        String sql = "DELETE FROM equipo_gimnasio WHERE codigo_equipo = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigoEquipo);
            ps.executeUpdate();
        }
    }
}