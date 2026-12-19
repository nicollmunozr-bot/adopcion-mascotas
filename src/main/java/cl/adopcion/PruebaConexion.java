package cl.adopcion;

import cl.adopcion.util.ConexionBD;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {
        try (Connection con = ConexionBD.obtenerConexion()) {
            System.out.println("Conexión exitosa a Oracle: " + con.getMetaData().getURL());
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}