package todoapp.todo.dao;

import todoapp.todo.model.Tarea;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class TareaDAO {
    private static final String FILE_PATH = "tareas.json";
    private final Gson gson;

    public TareaDAO() {
        this.gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                .setPrettyPrinting()
                .create();
    }


    public List<Tarea> cargarTareas() throws IOException {
        File file = new File(FILE_PATH);


        if (!file.exists()) {
            System.out.println("Archivo de tareas no encontrado. Creando nuevo archivo.");
            return new ArrayList<>();
        }

        try {
            String content = Files.readString(file.toPath());
            if (content.trim().isEmpty()) {
                return new ArrayList<>();
            }

            TypeToken<List<Tarea>> token = new TypeToken<List<Tarea>>() {};
            List<Tarea> tareas = gson.fromJson(content, token.getType());
            return tareas != null ? tareas : new ArrayList<>();

        } catch (JsonSyntaxException e) {
            System.err.println("Error al parsear JSON: " + e.getMessage());
            Files.copy(file.toPath(),
                    Paths.get(FILE_PATH + ".backup"),
                    StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Se creó un backup del archivo corrupto");
            return new ArrayList<>();
        }
    }


    public void guardarTareas(List<Tarea> tareas) throws IOException {
        try {
            String json = gson.toJson(tareas);
            Files.writeString(Paths.get(FILE_PATH), json,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Tareas guardadas exitosamente");
        } catch (IOException e) {
            throw new IOException("Error al guardar las tareas: " + e.getMessage(), e);
        }
    }


    private static class LocalDateAdapter implements JsonSerializer<LocalDate>,
            JsonDeserializer<LocalDate> {
        @Override
        public JsonElement serialize(LocalDate date, java.lang.reflect.Type type,
                                     JsonSerializationContext context) {
            return new JsonPrimitive(date.toString());
        }

        @Override
        public LocalDate deserialize(JsonElement json, java.lang.reflect.Type type,
                                     JsonDeserializationContext context) {
            return LocalDate.parse(json.getAsString());
        }
    }
}