package todoapp.todo.services;

import todoapp.todo.dao.TareaDAO;
import todoapp.todo.model.Tarea;

import java.io.IOException;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class TareaService {
    private final TareaDAO tareaDAO;
    private List<Tarea> tareas;

    public TareaService() {
        this.tareaDAO = new TareaDAO();
        this.tareas = new ArrayList<>();
        cargarTareas();
    }

    private void cargarTareas() {
        try {
            this.tareas = tareaDAO.cargarTareas();
            System.out.println("Tareas cargadas: " + tareas.size());
        } catch (IOException e) {
            System.err.println("Error al cargar tareas: " + e.getMessage());
            this.tareas = new ArrayList<>();
        }
    }

    public void crearTarea(Tarea tarea) throws Exception {
        if (tarea.getTitulo() == null || tarea.getTitulo().trim().isEmpty()) {
            throw new Exception("El título de la tarea es obligatorio");
        }

        if (tareas.stream().anyMatch(t -> t.equals(tarea))) {
            throw new Exception("Ya existe una tarea con el mismo título y fecha límite");
        }

        if (tarea.getFechaLimite() != null && tarea.getFechaLimite().isBefore(LocalDate.now())) {
            System.out.println("⚠️ Advertencia: La fecha límite es anterior a la fecha actual");
        }

        tareas.add(tarea);
        guardarTareas();
        System.out.println("✓ Tarea creada: " + tarea.getTitulo());
    }

    public void actualizarTarea(Tarea tareaActualizada) throws Exception {
        if (tareaActualizada.getTitulo() == null ||
                tareaActualizada.getTitulo().trim().isEmpty()) {
            throw new Exception("El título de la tarea es obligatorio");
        }

        Optional<Tarea> tareaExistente = tareas.stream()
                .filter(t -> t.getId().equals(tareaActualizada.getId()))
                .findFirst();

        if (tareaExistente.isPresent()) {
            Tarea tarea = tareaExistente.get();
            tarea.setTitulo(tareaActualizada.getTitulo());
            tarea.setDescripcion(tareaActualizada.getDescripcion());
            tarea.setPrioridad(tareaActualizada.getPrioridad());
            tarea.setFechaLimite(tareaActualizada.getFechaLimite());
            tarea.setCompletada(tareaActualizada.isCompletada());
            guardarTareas();
            System.out.println("✓ Tarea actualizada: " + tarea.getTitulo());
        } else {
            throw new Exception("Tarea no encontrada");
        }
    }


    public void eliminarTarea(String id) throws IOException {
        tareas.removeIf(t -> t.getId().equals(id));
        guardarTareas();
        System.out.println("✓ Tarea eliminada");
    }


    public void marcarComoCompletada(String id) throws IOException {
        tareas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .ifPresent(t -> {
                    t.setCompletada(true);
                    System.out.println("✓ Tarea marcada como completada: " + t.getTitulo());
                });
        guardarTareas();
    }


    public List<Tarea> obtenerTodasLasTareas() {
        return new ArrayList<>(tareas);
    }

    public List<Tarea> filtrarPorPrioridad(Tarea.Prioridad prioridad) {
        return tareas.stream()
                .filter(t -> t.getPrioridad() == prioridad)
                .collect(Collectors.toList());
    }


    public List<Tarea> filtrarPorEstado(boolean completada) {
        return tareas.stream()
                .filter(t -> t.isCompletada() == completada)
                .collect(Collectors.toList());
    }

    private void guardarTareas() throws IOException {
        tareaDAO.guardarTareas(tareas);
    }
}