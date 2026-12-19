package cl.adopcion.model;

import java.time.LocalDate;

public class SolicitudAdopcion {

    public static final String ESTADO_PENDIENTE = "Pendiente";
    public static final String ESTADO_APROBADA = "Aprobada";
    public static final String ESTADO_RECHAZADA = "Rechazada";

    private int id;
    private Postulante postulante;
    private Mascota mascota;
    private LocalDate fechaSolicitud;
    private String estado;
    private LocalDate fechaAprobacion;

    public SolicitudAdopcion(int id, Postulante postulante, Mascota mascota,
                             LocalDate fechaSolicitud, String estado,
                             LocalDate fechaAprobacion) {
        this.id = id;
        this.postulante = postulante;
        this.mascota = mascota;
        this.fechaSolicitud = fechaSolicitud;
        this.estado = estado;
        this.fechaAprobacion = fechaAprobacion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Postulante getPostulante() {
        return postulante;
    }

    public void setPostulante(Postulante postulante) {
        this.postulante = postulante;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFechaAprobacion() {
        return fechaAprobacion;
    }

    public void setFechaAprobacion(LocalDate fechaAprobacion) {
        this.fechaAprobacion = fechaAprobacion;
    }

    // Regla de negocio: calcula la fecha del primer seguimiento (polimorfismo)
    public LocalDate getFechaSeguimiento() {
        if (fechaAprobacion == null) {
            return null;
        }
        return fechaAprobacion.plusDays(mascota.diasParaSeguimiento());
    }

    // Sobrecarga: misma operación con distinta firma
    public LocalDate getFechaSeguimiento(LocalDate fechaBase) {
        if (fechaBase == null) {
            return null;
        }
        return fechaBase.plusDays(mascota.diasParaSeguimiento());
    }

    public boolean estaAprobada() {
        return ESTADO_APROBADA.equals(estado);
    }

    // Getters de apoyo para las columnas de la tabla
    public String getNombrePostulante() {
        return postulante.getNombre();
    }

    public String getNombreMascota() {
        return mascota.getNombre();
    }

    // Regla de negocio: valida el estado y las fechas
    public void validar() throws SolicitudInvalidaException {
        if (postulante == null || mascota == null) {
            throw new SolicitudInvalidaException("Debe seleccionar postulante y mascota.");
        }
        if (fechaSolicitud == null) {
            throw new SolicitudInvalidaException("Debe indicar la fecha de solicitud.");
        }
        if (estaAprobada()) {
            if (fechaAprobacion == null) {
                throw new SolicitudInvalidaException("Una solicitud aprobada requiere fecha de aprobación.");
            }
            if (fechaAprobacion.isBefore(fechaSolicitud)) {
                throw new SolicitudInvalidaException(
                        "La fecha de aprobación no puede ser anterior a la fecha de solicitud.");
            }
        }
    }
}