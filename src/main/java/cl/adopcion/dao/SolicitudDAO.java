package cl.adopcion.dao;

import cl.adopcion.model.SolicitudAdopcion;

import java.sql.SQLException;
import java.util.List;

public interface SolicitudDAO {

    List<SolicitudAdopcion> listar() throws SQLException;

    boolean insertar(SolicitudAdopcion solicitud) throws SQLException;

    boolean actualizar(SolicitudAdopcion solicitud) throws SQLException;

    boolean eliminar(int id) throws SQLException;
}