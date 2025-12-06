package todoapp.todo.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import todoapp.todo.model.Tarea;
import todoapp.todo.services.TareaService;

import java.time.LocalDate;
import java.util.Optional;

public class MainController {

    @FXML private TableView<Tarea> tablaTareas;
    @FXML private TableColumn<Tarea, String> colTitulo;
    @FXML private TableColumn<Tarea, String> colDescripcion;
    @FXML private TableColumn<Tarea, String> colPrioridad;
    @FXML private TableColumn<Tarea, LocalDate> colFechaLimite;
    @FXML private TableColumn<Tarea, String> colEstado;
    @FXML private ComboBox<String> cbFiltroEstado;
    @FXML private ComboBox<String> cbFiltroPrioridad;
    @FXML private TextField txtBuscar;

    private TareaService tareaService;
    private ObservableList<Tarea> listaTareas;

    @FXML
    public void initialize() {
        System.out.println("=== Iniciando MainController ===");

        tareaService = new TareaService();
        listaTareas = FXCollections.observableArrayList();

        configurarTabla();
        configurarFiltros();
        cargarTareas();

        System.out.println("=== MainController iniciado correctamente ===");
    }

    private void configurarTabla() {
        System.out.println("Configurando tabla...");

        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));

        colPrioridad.setCellValueFactory(cellData -> {
            String prioridad = cellData.getValue().getPrioridad().getValor();
            return new SimpleStringProperty(prioridad);
        });

        colFechaLimite.setCellValueFactory(new PropertyValueFactory<>("fechaLimite"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        tablaTareas.setItems(listaTareas);

        System.out.println("Tabla configurada");
    }

    private void configurarFiltros() {
        cbFiltroEstado.setItems(FXCollections.observableArrayList(
                "Todas", "Pendientes", "Completadas"
        ));
        cbFiltroEstado.setValue("Todas");

        cbFiltroPrioridad.setItems(FXCollections.observableArrayList(
                "Todas", "Alta", "Media", "Baja"
        ));
        cbFiltroPrioridad.setValue("Todas");
    }

    private void cargarTareas() {
        System.out.println("Cargando tareas...");
        listaTareas.clear();
        var tareas = tareaService.obtenerTodasLasTareas();
        listaTareas.addAll(tareas);
        System.out.println("Tareas cargadas: " + tareas.size());

        for (Tarea t : tareas) {
            System.out.println("Tarea: " + t.getTitulo() + " | " + t.getDescripcion() + " | " + t.getPrioridad());
        }
    }

    @FXML
    private void handleAgregar() {
        try {
            abrirFormularioTarea(null);
        } catch (Exception e) {
            mostrarError("Error al abrir formulario", e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleEditar() {
        Tarea tareaSeleccionada = tablaTareas.getSelectionModel().getSelectedItem();
        if (tareaSeleccionada == null) {
            mostrarAdvertencia("Seleccione una tarea para editar");
            return;
        }
        try {
            abrirFormularioTarea(tareaSeleccionada);
        } catch (Exception e) {
            mostrarError("Error al editar tarea", e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleEliminar() {
        Tarea tareaSeleccionada = tablaTareas.getSelectionModel().getSelectedItem();
        if (tareaSeleccionada == null) {
            mostrarAdvertencia("Seleccione una tarea para eliminar");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Está seguro de eliminar esta tarea?");
        confirmacion.setContentText(tareaSeleccionada.getTitulo());

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            try {
                tareaService.eliminarTarea(tareaSeleccionada.getId());
                cargarTareas();
                mostrarInformacion("Tarea eliminada exitosamente");
            } catch (Exception e) {
                mostrarError("Error al eliminar tarea", e.getMessage());
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void handleMarcarCompletada() {
        Tarea tareaSeleccionada = tablaTareas.getSelectionModel().getSelectedItem();
        if (tareaSeleccionada == null) {
            mostrarAdvertencia("Seleccione una tarea");
            return;
        }

        try {
            tareaService.marcarComoCompletada(tareaSeleccionada.getId());
            cargarTareas();
            mostrarInformacion("Tarea marcada como completada");
        } catch (Exception e) {
            mostrarError("Error", e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleAplicarFiltros() {
        String filtroEstado = cbFiltroEstado.getValue();
        String filtroPrioridad = cbFiltroPrioridad.getValue();

        listaTareas.clear();
        var tareas = tareaService.obtenerTodasLasTareas();


        if (!filtroEstado.equals("Todas")) {
            boolean completada = filtroEstado.equals("Completadas");
            tareas = tareaService.filtrarPorEstado(completada);
        }


        if (!filtroPrioridad.equals("Todas")) {
            Tarea.Prioridad prioridad = Tarea.Prioridad.valueOf(
                    filtroPrioridad.toUpperCase()
            );
            tareas = tareaService.filtrarPorPrioridad(prioridad);
        }

        listaTareas.addAll(tareas);
    }

    @FXML
    private void handleLimpiarFiltros() {
        cbFiltroEstado.setValue("Todas");
        cbFiltroPrioridad.setValue("Todas");
        txtBuscar.clear();
        cargarTareas();
    }

    private void abrirFormularioTarea(Tarea tarea) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/todoapp/todo/FormularioTarea.fxml")
        );
        Parent root = loader.load();

        FormularioTareaController controller = loader.getController();
        controller.setTareaService(tareaService);
        controller.setMainController(this);

        if (tarea != null) {
            controller.cargarTarea(tarea);
        }

        Stage stage = new Stage();
        stage.setTitle(tarea == null ? "Nueva Tarea" : "Editar Tarea");
        stage.setScene(new Scene(root));
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    public void actualizarTabla() {
        cargarTareas();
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