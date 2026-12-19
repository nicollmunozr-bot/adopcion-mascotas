package cl.adopcion.model;

public class Perro extends Mascota {

    public Perro(int id, String nombre, int edad) {
        super(id, nombre, edad);
    }

    @Override
    public String getTipo() {
        return "Perro";
    }

    @Override
    public int diasParaSeguimiento() {
        return 7;
    }
}