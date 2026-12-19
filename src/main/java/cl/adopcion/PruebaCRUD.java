package cl.adopcion;

import cl.adopcion.dao.CatalogoDAOImpl;
import cl.adopcion.dao.SolicitudDAOImpl;
import cl.adopcion.model.Mascota;
import cl.adopcion.model.Postulante;
import cl.adopcion.model.SolicitudAdopcion;
import cl.adopcion.repository.SolicitudRepository;

import java.time.LocalDate;
import java.util.List;

public class PruebaCRUD {

    public static void main(String[] args) {
        try {
            SolicitudRepository repo =
                    new SolicitudRepository(new SolicitudDAOImpl(), new CatalogoDAOImpl());

            List<Postulante> postulantes = repo.listarPostulantes();
            List<Mascota> mascotas = repo.listarMascotas();

            // CREAR
            SolicitudAdopcion nueva = new SolicitudAdopcion(0,
                    postulantes.get(0), mascotas.get(0),
                    LocalDate.now(), SolicitudAdopcion.ESTADO_PENDIENTE, null);
            System.out.println("Guardada: " + repo.guardar(nueva));

            // LEER
            for (SolicitudAdopcion s : repo.listar()) {
                System.out.println(s.getId() + " | " + s.getNombrePostulante()
                        + " | " + s.getNombreMascota() + " | " + s.getEstado());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}