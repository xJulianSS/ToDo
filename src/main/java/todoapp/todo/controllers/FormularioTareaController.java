package todoapp.todo.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import todoapp.todo.model.Tarea;
import todoapp.todo.services.TareaService;

import java.time.LocalDate;

public class FormularioTareaController {
    @FXML private TextField txtTitulo;
    @FXML private TextArea txtDescripcion;
    @FXML private ComboBox<String> cbPrioridad;
    @FXML private DatePicker dpFechaLimite;
    @FXML private CheckBox chkCompletada;

    private TareaService tareaService;
    private MainController mainController;
    private Tarea tareaActual;

    @FXML
    public void initialize() {
        cbPrioridad.getItems().addAll("Alta", "Media", "Baja");
        cbPrioridad.setValue("Media");
    }

    public void setTareaService(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }

    public void cargarTarea(Tarea tarea) {
        this.tareaActual = tarea;
        txtTitulo.setText(tarea.getTitulo());
        txtDescripcion.setText(tarea.getDescripcion());
        cbPrioridad.setValue(tarea.getPrioridad().getValor());
        dpFechaLimite.setValue(tarea.getFechaLimite());
        chkCompletada.setSelected(tarea.isCompletada());
    }

    @FXML
    private void handleGuardar() {
        if (!validarCampos()) {
            return;
        }

        try {
            if (tareaActual == null) {
                Tarea nuevaTarea = new Tarea();
                llenarDatosTarea(nuevaTarea);
                tareaService.crearTarea(nuevaTarea);

                mostrarInformacion("Tarea creada exitosamente");
            } else {
                llenarDatosTarea(tareaActual);
                tareaService.actualizarTarea(tareaActual);

                mostrarInformacion("Tarea actualizada exitosamente");
            }

            mainController.actualizarTabla();
            cerrarVentana();

        } catch (Exception e) {
            mostrarError("Error al guardar", e.getMessage());
        }
    }

    private void llenarDatosTarea(Tarea tarea) {
        tarea.setTitulo(txtTitulo.getText().trim());
        tarea.setDescripcion(txtDescripcion.getText().trim());
        tarea.setPrioridad(
                Tarea.Prioridad.valueOf(cbPrioridad.getValue().toUpperCase())
        );
        tarea.setFechaLimite(dpFechaLimite.getValue());
        tarea.setCompletada(chkCompletada.isSelected());
    }

    private boolean validarCampos() {
        if (txtTitulo.getText().trim().isEmpty()) {
            mostrarAdvertencia("El título es obligatorio");
            return false;
        }

        if (dpFechaLimite.getValue() != null &&
                dpFechaLimite.getValue().isBefore(LocalDate.now())) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Advertencia");
            alert.setHeaderText("Fecha anterior a hoy");
            alert.setContentText(
                    "La fecha límite es anterior a la fecha actual. ¿Desea continuar?"
            );

            ButtonType btnContinuar = new ButtonType("Continuar");
            ButtonType btnCancelar = new ButtonType(
                    "Cancelar",
                    ButtonBar.ButtonData.CANCEL_CLOSE
            );
            alert.getButtonTypes().setAll(btnContinuar, btnCancelar);

            return alert.showAndWait().orElse(btnCancelar) == btnContinuar;
        }

        return true;
    }

    @FXML
    private void handleCancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtTitulo.getScene().getWindow();
        stage.close();
    }

    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarAdvertencia(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Advertencia");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarInformacion(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Información");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}