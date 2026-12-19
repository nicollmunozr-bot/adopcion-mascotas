package cl.adopcion.model;

public abstract class Mascota implements Seguimiento {

    private int id;
    private String nombre;
    private int edad;

    public Mascota(int id, String nombre, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    // Cada subtipo indica su tipo ("Perro" o "Gato")
    public abstract String getTipo();

    @Override
    public String toString() {
        return nombre + " (" + getTipo() + ")";
    }
}