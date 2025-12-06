package todoapp.todo.model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class Tarea {
    private String id;
    private String titulo;
    private String descripcion;
    private Prioridad prioridad;
    private LocalDate fechaLimite;
    private boolean completada;
    private LocalDate fechaCreacion;

    public enum Prioridad {
        BAJA("Baja"),
        MEDIA("Media"),
        ALTA("Alta");

        private final String valor;

        Prioridad(String valor) {
            this.valor = valor;
        }

        public String getValor() {
            return valor;
        }
    }

    public Tarea() {
        this.id = UUID.randomUUID().toString();
        this.fechaCreacion = LocalDate.now();
        this.completada = false;
        this.prioridad = Prioridad.MEDIA;
    }


    public Tarea(String titulo, String descripcion, Prioridad prioridad, LocalDate fechaLimite) {
        this();
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.fechaLimite = fechaLimite;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(LocalDate fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstado() {
        return completada ? "Completada" : "Pendiente";
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tarea tarea = (Tarea) o;
        return Objects.equals(titulo, tarea.titulo) &&
                Objects.equals(fechaLimite, tarea.fechaLimite);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, fechaLimite);
    }

    @Override
    public String toString() {
        return "Tarea{" +
                "titulo='" + titulo + '\'' +
                ", prioridad=" + prioridad +
                ", completada=" + completada +
                '}';
    }
}