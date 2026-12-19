package cl.adopcion.dao;

import cl.adopcion.model.Gato;
import cl.adopcion.model.Mascota;
import cl.adopcion.model.Perro;
import cl.adopcion.model.Postulante;
import cl.adopcion.model.SolicitudAdopcion;
import cl.adopcion.util.ConexionBD;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SolicitudDAOImpl implements SolicitudDAO {

    @Override
    public List<SolicitudAdopcion> listar() throws SQLException {
        String sql = "SELECT s.id, s.fecha_solicitud, s.estado, s.fecha_aprobacion, "
                + "p.id AS p_id, p.nombre AS p_nombre, p.rut, p.telefono, "
                + "m.id AS m_id, m.nombre AS m_nombre, m.edad, m.tipo "
                + "FROM solicitud s "
                + "JOIN postulante p ON s.id_postulante = p.id "
                + "JOIN mascota m ON s.id_mascota = m.id "
                + "ORDER BY s.id";
        List<SolicitudAdopcion> lista = new ArrayList<>();
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Postulante postulante = new Postulante(
                        rs.getInt("p_id"),
                        rs.getString("p_nombre"),
                        rs.getString("rut"),
                        rs.getString("telefono"));

                Mascota mascota;
                if ("PERRO".equals(rs.getString("tipo"))) {
                    mascota = new Perro(rs.getInt("m_id"), rs.getString("m_nombre"), rs.getInt("edad"));
                } else {
                    mascota = new Gato(rs.getInt("m_id"), rs.getString("m_nombre"), rs.getInt("edad"));
                }

                Date fechaAprob = rs.getDate("fecha_aprobacion");
                LocalDate aprobacion = (fechaAprob == null) ? null : fechaAprob.toLocalDate();

                lista.add(new SolicitudAdopcion(
                        rs.getInt("id"),
                        postulante,
                        mascota,
                        rs.getDate("fecha_solicitud").toLocalDate(),
                        rs.getString("estado"),
                        aprobacion));
            }
        }
        return lista;
    }

    @Override
    public boolean insertar(SolicitudAdopcion s) throws SQLException {
        String sql = "INSERT INTO solicitud (id_postulante, id_mascota, fecha_solicitud, estado, fecha_aprobacion) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, s.getPostulante().getId());
            ps.setInt(2, s.getMascota().getId());
            ps.setDate(3, Date.valueOf(s.getFechaSolicitud()));
            ps.setString(4, s.getEstado());
            if (s.getFechaAprobacion() == null) {
                ps.setNull(5, java.sql.Types.DATE);
            } else {
                ps.setDate(5, Date.valueOf(s.getFechaAprobacion()));
            }
            int filas = ps.executeUpdate();
            return filas > 0;
        }
    }

    @Override
    public boolean actualizar(SolicitudAdopcion s) throws SQLException {
        String sql = "UPDATE solicitud SET id_postulante = ?, id_mascota = ?, fecha_solicitud = ?, "
                + "estado = ?, fecha_aprobacion = ? WHERE id = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, s.getPostulante().getId());
            ps.setInt(2, s.getMascota().getId());
            ps.setDate(3, Date.valueOf(s.getFechaSolicitud()));
            ps.setString(4, s.getEstado());
            if (s.getFechaAprobacion() == null) {
                ps.setNull(5, java.sql.Types.DATE);
            } else {
                ps.setDate(5, Date.valueOf(s.getFechaAprobacion()));
            }
            ps.setInt(6, s.getId());
            int filas = ps.executeUpdate();
            return filas > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM solicitud WHERE id = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            return filas > 0;
        }
    }
}