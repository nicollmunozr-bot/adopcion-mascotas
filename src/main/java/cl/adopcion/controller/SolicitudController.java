package cl.adopcion.controller;

import cl.adopcion.dao.CatalogoDAOImpl;
import cl.adopcion.dao.SolicitudDAOImpl;
import cl.adopcion.model.Mascota;
import cl.adopcion.model.Postulante;
import cl.adopcion.model.SolicitudAdopcion;
import cl.adopcion.model.SolicitudInvalidaException;
import cl.adopcion.repository.SolicitudRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;

public class SolicitudController {

    @FXML private TextField txtBuscar;
    @FXML private TableView<SolicitudAdopcion> tablaSolicitudes;
    @FXML private TableColumn<SolicitudAdopcion, String> colPostulante;
    @FXML private TableColumn<SolicitudAdopcion, String> colMascota;
    @FXML private TableColumn<SolicitudAdopcion, String> colEstado;
    @FXML private TableColumn<SolicitudAdopcion, String> colSeguimiento;
    @FXML private ComboBox<Postulante> cmbPostulante;
    @FXML private ComboBox<Mascota> cmbMascota;
    @FXML private DatePicker dpFechaSolicitud;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private DatePicker dpFechaAprobacion;
    @FXML private Label lblMensaje;

    private final SolicitudRepository repository =
            new SolicitudRepository(new SolicitudDAOImpl(), new CatalogoDAOImpl());

    private final ObservableList<SolicitudAdopcion> datos = FXCollections.observableArrayList();
    private FilteredList<SolicitudAdopcion> datosFiltrados;

    // null = modo "nueva"; con valor = modo "editar"
    private SolicitudAdopcion seleccionada;

    @FXML
    public void initialize() {
        colPostulante.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getNombrePostulante()));
        colMascota.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getNombreMascota()));
        colEstado.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getEstado()));
        colSeguimiento.setCellValueFactory(c -> {
            LocalDate f = c.getValue().getFechaSeguimiento();
            return new SimpleStringProperty(f == null ? "" : f.toString());
        });

        cmbEstado.setItems(FXCollections.observableArrayList(
                SolicitudAdopcion.ESTADO_PENDIENTE,
                SolicitudAdopcion.ESTADO_APROBADA,
                SolicitudAdopcion.ESTADO_RECHAZADA));

        datosFiltrados = new FilteredList<>(datos, s -> true);
        tablaSolicitudes.setItems(datosFiltrados);

        // Filtro en tiempo real por mascota o postulante
        txtBuscar.textProperty().addListener((obs, anterior, nuevo) -> {
            String filtro = nuevo == null ? "" : nuevo.toLowerCase().trim();
            datosFiltrados.setPredicate(s ->
                    filtro.isEmpty()
                            || s.getNombrePostulante().toLowerCase().contains(filtro)
                            || s.getNombreMascota().toLowerCase().contains(filtro));
        });

        // Al seleccionar una fila, se cargan sus datos en el formulario
        tablaSolicitudes.getSelectionModel().selectedItemProperty().addListener(
                (obs, anterior, nueva) -> {
                    if (nueva != null) {
                        cargarFormulario(nueva);
                    }
                });

        cargarCatalogos();
        refrescarTabla();
        limpiarFormulario();
    }

    private void cargarCatalogos() {
        try {
            cmbPostulante.setItems(FXCollections.observableArrayList(repository.listarPostulantes()));
            cmbMascota.setItems(FXCollections.observableArrayList(repository.listarMascotas()));
        } catch (SQLException e) {
            mostrarError("No se pudieron cargar postulantes y mascotas: " + e.getMessage());
        }
    }

    private void refrescarTabla() {
        try {
            datos.setAll(repository.listar());
        } catch (SQLException e) {
            mostrarError("No se pudo leer la base de datos: " + e.getMessage());
        }
    }

    private void cargarFormulario(SolicitudAdopcion s) {
        seleccionada = s;
        seleccionarPostulante(s.getPostulante().getId());
        seleccionarMascota(s.getMascota().getId());
        dpFechaSolicitud.setValue(s.getFechaSolicitud());
        cmbEstado.setValue(s.getEstado());
        dpFechaAprobacion.setValue(s.getFechaAprobacion());
        lblMensaje.setText("");
    }

    // Los objetos del combo y de la tabla son instancias distintas: se comparan por id
    private void seleccionarPostulante(int id) {
        for (Postulante p : cmbPostulante.getItems()) {
            if (p.getId() == id) {
                cmbPostulante.getSelectionModel().select(p);
                return;
            }
        }
    }

    private void seleccionarMascota(int id) {
        for (Mascota m : cmbMascota.getItems()) {
            if (m.getId() == id) {
                cmbMascota.getSelectionModel().select(m);
                return;
            }
        }
    }

    private void limpiarFormulario() {
        seleccionada = null;
        tablaSolicitudes.getSelectionModel().clearSelection();
        cmbPostulante.getSelectionModel().clearSelection();
        cmbMascota.getSelectionModel().clearSelection();
        dpFechaSolicitud.setValue(LocalDate.now());
        cmbEstado.setValue(SolicitudAdopcion.ESTADO_PENDIENTE);
        dpFechaAprobacion.setValue(null);
    }

    @FXML
    private void onNuevo() {
        limpiarFormulario();
        mostrarMensaje("Formulario listo para una nueva solicitud.");
    }

    @FXML
    private void onGuardar() {
        int id = (seleccionada == null) ? 0 : seleccionada.getId();
        SolicitudAdopcion solicitud = new SolicitudAdopcion(
                id,
                cmbPostulante.getValue(),
                cmbMascota.getValue(),
                dpFechaSolicitud.getValue(),
                cmbEstado.getValue(),
                dpFechaAprobacion.getValue());
        try {
            repository.guardar(solicitud);
            refrescarTabla();
            limpiarFormulario();
            mostrarMensaje("Solicitud guardada correctamente.");
        } catch (SolicitudInvalidaException e) {
            mostrarError(e.getMessage());
        } catch (SQLException e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        if (seleccionada != null) {
            cargarFormulario(seleccionada);
        } else {
            limpiarFormulario();
        }
        mostrarMensaje("Cambios descartados.");
    }

    @FXML
    private void onEliminar() {
        if (seleccionada == null) {
            mostrarError("Seleccione una solicitud de la tabla para eliminar.");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar la solicitud seleccionada?", ButtonType.YES, ButtonType.NO);
        confirmacion.setHeaderText(null);
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.YES) {
            try {
                repository.eliminar(seleccionada.getId());
                refrescarTabla();
                limpiarFormulario();
                mostrarMensaje("Solicitud eliminada.");
            } catch (SQLException e) {
                mostrarError("Error de base de datos: " + e.getMessage());
            }
        }
    }

    private void mostrarMensaje(String texto) {
        lblMensaje.setStyle("-fx-text-fill: green;");
        lblMensaje.setText(texto);
    }

    private void mostrarError(String texto) {
        lblMensaje.setStyle("-fx-text-fill: red;");
        lblMensaje.setText(texto);
    }
}