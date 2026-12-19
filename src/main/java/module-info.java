module cl.adopcion {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    // opens cl.adopcion.controller to javafx.fxml;
    opens cl.adopcion.model to javafx.base;
    exports cl.adopcion;
    exports cl.adopcion.model;
}