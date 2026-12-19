package cl.adopcion.repository;

import cl.adopcion.dao.CatalogoDAO;
import cl.adopcion.dao.SolicitudDAO;
import cl.adopcion.model.Mascota;
import cl.adopcion.model.Postulante;
import cl.adopcion.model.SolicitudAdopcion;
import cl.adopcion.model.SolicitudInvalidaException;

import java.sql.SQLException;
import java.util.List;

public class SolicitudRepository {

    private final SolicitudDAO solicitudDAO;
    private final CatalogoDAO catalogoDAO;

    public SolicitudRepository(SolicitudDAO solicitudDAO, CatalogoDAO catalogoDAO) {
        this.solicitudDAO = solicitudDAO;
        this.catalogoDAO = catalogoDAO;
    }

    public List<SolicitudAdopcion> listar() throws SQLException {
        return solicitudDAO.listar();
    }

    public List<Postulante> listarPostulantes() throws SQLException {
        return catalogoDAO.listarPostulantes();
    }

    public List<Mascota> listarMascotas() throws SQLException {
        return catalogoDAO.listarMascotas();
    }

    // Crea la solicitud si es nueva (id = 0) o la actualiza si ya existe
    public boolean guardar(SolicitudAdopcion solicitud)
            throws SQLException, SolicitudInvalidaException {
        solicitud.validar();
        if (solicitud.getId() == 0) {
            return solicitudDAO.insertar(solicitud);
        }
        return solicitudDAO.actualizar(solicitud);
    }

    public boolean eliminar(int id) throws SQLException {
        return solicitudDAO.eliminar(id);
    }
}