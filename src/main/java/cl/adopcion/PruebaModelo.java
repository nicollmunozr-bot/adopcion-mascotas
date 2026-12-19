package cl.adopcion;

import cl.adopcion.model.Gato;
import cl.adopcion.model.Mascota;
import cl.adopcion.model.Perro;
import cl.adopcion.model.Postulante;
import cl.adopcion.model.SolicitudAdopcion;
import cl.adopcion.model.SolicitudInvalidaException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PruebaModelo {

    public static void main(String[] args) {
        Postulante ana = new Postulante(1, "Ana Pérez", "11.111.111-1", "+56911111111");
        Postulante luis = new Postulante(2, "Luis Soto", "22.222.222-2", "+56922222222");

        Mascota firulais = new Perro(1, "Firulais", 3);
        Mascota michi = new Gato(2, "Michi", 2);

        // Colección tipada de solicitudes
        List<SolicitudAdopcion> solicitudes = new ArrayList<>();
        solicitudes.add(new SolicitudAdopcion(1, ana, firulais,
                LocalDate.of(2026, 12, 1), SolicitudAdopcion.ESTADO_APROBADA,
                LocalDate.of(2026, 12, 5)));
        solicitudes.add(new SolicitudAdopcion(2, luis, michi,
                LocalDate.of(2026, 12, 2), SolicitudAdopcion.ESTADO_APROBADA,
                LocalDate.of(2026, 12, 6)));
        // Solicitud inválida: aprobación anterior a la solicitud
        solicitudes.add(new SolicitudAdopcion(3, ana, michi,
                LocalDate.of(2026, 12, 10), SolicitudAdopcion.ESTADO_APROBADA,
                LocalDate.of(2026, 12, 1)));

        // Recorrido: polimorfismo con ambos subtipos
        for (SolicitudAdopcion s : solicitudes) {
            try {
                s.validar();
                System.out.println(s.getNombrePostulante() + " -> " + s.getMascota()
                        + " | primer seguimiento: " + s.getFechaSeguimiento()
                        + " (" + s.getMascota().diasParaSeguimiento() + " días)");
            } catch (SolicitudInvalidaException e) {
                System.out.println("Solicitud " + s.getId() + " inválida: " + e.getMessage());
            }
        }
    }
}