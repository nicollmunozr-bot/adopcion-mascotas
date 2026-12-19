package cl.adopcion.dao;

import cl.adopcion.model.Gato;
import cl.adopcion.model.Mascota;
import cl.adopcion.model.Perro;
import cl.adopcion.model.Postulante;
import cl.adopcion.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CatalogoDAOImpl implements CatalogoDAO {

    @Override
    public List<Postulante> listarPostulantes() throws SQLException {
        String sql = "SELECT id, nombre, rut, telefono FROM postulante ORDER BY nombre";
        List<Postulante> lista = new ArrayList<>();
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Postulante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("rut"),
                        rs.getString("telefono")));
            }
        }
        return lista;
    }

    @Override
    public List<Mascota> listarMascotas() throws SQLException {
        String sql = "SELECT id, nombre, edad, tipo FROM mascota ORDER BY nombre";
        List<Mascota> lista = new ArrayList<>();
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                int edad = rs.getInt("edad");
                if ("PERRO".equals(rs.getString("tipo"))) {
                    lista.add(new Perro(id, nombre, edad));
                } else {
                    lista.add(new Gato(id, nombre, edad));
                }
            }
        }
        return lista;
    }
}