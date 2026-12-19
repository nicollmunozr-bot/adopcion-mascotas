package cl.adopcion.dao;

import cl.adopcion.model.Mascota;
import cl.adopcion.model.Postulante;

import java.sql.SQLException;
import java.util.List;

public interface CatalogoDAO {

    List<Postulante> listarPostulantes() throws SQLException;

    List<Mascota> listarMascotas() throws SQLException;
}