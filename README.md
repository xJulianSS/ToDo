# ToDo Fácil: Sistema de Gestión Personal de Tareas  
---
ToDo Fácil es una aplicación de escritorio desarrollada para facilitar la organización de actividades diarias.

## Descripción del Proyecto
 **ToDo Fácil** surge como una solución intuitiva a el manejo de actividades cotidianas y que sea facil y rapido, este programa permite:

- Registrar tareas con detalles como descripción, prioridad y fecha límite.  
- Filtrar y gestionar tareas pendientes o completadas.  
- Aplicar validaciones que garanticen integridad y consistencia de la información.  
- Mantener los datos persistentes mediante almacenamiento local en JSON, sin depender de bases de datos externas.

El sistema funciona como un gestor personal para estudiantes, profesionales o cualquier usuario que necesite una plataforma sencilla pero funcional para administrar su día a día.

---

## Características Principales

### Gestión de Tareas  
- Creación de tareas con título, descripción, prioridad y fecha límite.  
- Edición completa del contenido de la tarea.  
- Eliminación con confirmación de seguridad.  
- Marcado rápido como completada.

### Filtros y Búsqueda  
- Filtro por estado: Pendientes, Completadas o Todas.  
- Filtro por prioridad: Alta, Media, Baja.  
- Barra de búsqueda para localizar tareas por título o descripción.

### Persistencia  
- Sistema de guardado automático basado en archivo `tareas.json`.  
- Serialización personalizada de fechas (LocalDate).  
- Carga del estado de la aplicación al iniciar.

### Interfaz Gráfica  
- Construida completamente con **JavaFX + FXML**.  
- Ventanas modales para creación y edición.  
- Uso de estilos CSS para unavisual mas moderna.

## Arquitectura y Tecnologías

El proyecto está organizado en paquetes separados por responsabilidad, implementando el patrón **MVC** reforzado con capa de servicio y DAO.

### Tecnologías utilizadas:
- **Lenguaje:** Java 21+ (JDK) 
- **UI Framework:** JavaFX (FXML + CSS)  
- **Patrón:** MVC + Service Layer + DAO  
- **Persistencia:** Archivo JSON mediante Gson  
- **Serialización de Fechas:** Adaptador para LocalDate

## Autores

- **Proyecto creado para la entrega final de Tecnicas de Programacion y Laboratorio**

**Desarrolladores:**
- Juan José Arango Figueroa
- Diego Andrés Rincón
- David Arias Restrepo
- Julián Fernando Granda Orrego

**Universidad de Antioquia**
