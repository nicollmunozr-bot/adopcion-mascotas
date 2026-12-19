package cl.adopcion.model;

public class Gato extends Mascota {

    public Gato(int id, String nombre, int edad) {
        super(id, nombre, edad);
    }

    @Override
    public String getTipo() {
        return "Gato";
    }

    @Override
    public int diasParaSeguimiento() {
        return 14;
    }
}